package com.ybl.ypp.shared.config;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.URL;
import java.util.List;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.quartzdesk.service.client.connection.v10_0.ConnectionServiceClient;
import com.quartzdesk.service.connection.v10_0.AddConnectionRequest;
import com.quartzdesk.service.connection.v10_0.DeleteConnectionRequest;
import com.quartzdesk.service.connection.v10_0.GetConnectionsRequest;
import com.quartzdesk.service.types.v10.connection.Connection;
import com.quartzdesk.service.types.v10.connection.SchedulerConnection;
import com.quartzdesk.service.types.v10.jmx.JmxProtocol;
import com.quartzdesk.service.types.v10.jmx.RemoteJmxService;
import com.quartzdesk.service.types.v10.scheduler.SchedulerType;

@Profile({"prod","uat","dev"})
@Component
@ConditionalOnExpression("${quartzdesk.enabled:false}")
public class QuartzDeskConnector implements ApplicationRunner, DisposableBean {
    private static final Logger log = LoggerFactory.getLogger(QuartzDeskConnector.class);

    @Value("${quartzdesk.api.endpoint}")
    private String quartzDeskApiEndpoint;
    @Value("${quartzdesk.api.username}")
    private String quartzDeskApiUsername;
    @Value("${quartzdesk.api.password}")
    private String quartzDeskApiPassword;

    @Value("${spring.quartz.properties.org.quartz.scheduler.instanceName}")
    private String quartzInstanceName;

    @Value("${spring.quartz.properties.org.quartz.scheduler.jmx.objectName}")
    private String schedulerObjectName;

    private Long connectionId;
    private ConnectionServiceClient client;

    @PostConstruct
    public void initializeConnection(){
        //add environment uat and prod
        try {
            client = new ConnectionServiceClient(quartzDeskApiEndpoint,
                    quartzDeskApiUsername, quartzDeskApiPassword );
        } catch (Exception ex) {
            log.error("Error connecting to Quartz Desk - {}", ex.getMessage(), ex);
        }
    }
    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(client == null){
            log.warn("run(ApplicationRunner) method connectionServiceClient is null.");
            return;
        }
        try {
            // Delete connections with the specified name
            deleteConnectionsByName(quartzInstanceName);
            // Add a new connection
            String ip =  getHostIp();
            log.info("host ip address: {}",ip);
            AddConnectionRequest request = new AddConnectionRequest()
                    .withConnection(new SchedulerConnection()
                            .withName(quartzInstanceName)
                            .withRemoteJmxService(new RemoteJmxService()
                                    .withHost(getHostIp())
                                    .withPort(11099)
                                    .withProtocol(JmxProtocol.JMXMP)
                                    .withSecure(false))
                            .withSchedulerObjectName(schedulerObjectName)
                            .withSchedulerType(SchedulerType.QUARTZ))
                    .withParentFolderId(1L);
            connectionId = client.addConnection(request).getConnectionId();
        } catch (Exception e) {
            log.error("Error connecting to Quartz Desk - {}", e.getMessage(), e);
        }
    }

    @Override
    public void destroy() throws Exception {
        if(client == null){
            log.warn("destroy method connectionServiceClient is null.");
            return;
        }
        DeleteConnectionRequest request = new DeleteConnectionRequest()
                .withConnectionId( connectionId );
        client.deleteConnection( request );
    }
    private String getHostIp() throws Exception {
        URL url = new URL(quartzDeskApiEndpoint);
        DatagramSocket socket = new DatagramSocket();
        socket.connect(InetAddress.getByName(url.getHost()), url.getPort());
        return socket.getLocalAddress().getHostAddress();
    }

    private void deleteConnectionsByName(String name) {
        if(client == null){
            log.warn("deleteConnectionsByName method connectionServiceClient is null.");
            return;
        }
        try {
            GetConnectionsRequest req = new GetConnectionsRequest();
            req.setParentFolderId(1L);
            List<Connection> connections = client.getConnections(req).getConnection();

            // Delete connections with the specified name
            for (Connection connection : connections) {
                if (name.equalsIgnoreCase(connection.getName())) {
                    log.info("Deleting connection: id {}, name {}", connection.getId(), connection.getName());
                    DeleteConnectionRequest deleteConnection = new DeleteConnectionRequest();
                    deleteConnection.setConnectionId(connection.getId());
                    client.deleteConnection(deleteConnection);
                }
            }
        } catch (Exception e) {
            log.error("Error deleting connections by name - {}", e.getMessage(), e);
        }
    }

}