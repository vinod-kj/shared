package com.ybl.ypp.shared.common.logging;

import java.util.Optional;
import java.util.UUID;
import org.springframework.util.Assert;
import com.ybl.ypp.shared.common.logging.LoggerSupport;
import com.ybl.ypp.shared.service.DataMaskingUsingFunctionShared;
import org.springframework.beans.factory.annotation.Autowired;


public interface WarnLogger extends LoggerSupport {

 /* default void warn(LogMessage message) {
    Assert.notNull(message, "Message must not be empty!");
    if(null==message.getError()) {
      this.doLogWarn(message.getMessage(), message.getJobId(), message.getOperation(), message.getItemId(), message.getItemType());
    } else {
      this.doLogWarn(message.getMessage(), message.getJobId(), message.getOperation(), message.getItemId(), message.getItemType(), message.getError());
    }
    removeJobMDC();
  }

  default void warn(String message, UUID jobId, String operation) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogWarn(message, strJobId, operation, null, null);
    removeJobMDC();
  }
  
  default void warn(String message, UUID jobId, String operation, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogWarn(message, strJobId, operation, null, null, t);
    removeJobMDC();
  }

  default void warn(String message, UUID jobId, String operation, String itemId) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogWarn(message, strJobId, operation, itemId, null);
    removeJobMDC();
  }

  default void warn(String message, UUID jobId, String operation, String itemId, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogWarn(message, strJobId, operation, itemId, null, t);
    removeJobMDC();
  }

  default void warn(String message, UUID jobId, String operation, String itemId, String itemType) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogWarn(message, strJobId, operation, itemId, itemType);
    removeJobMDC();
  }

  default void warn(String message, UUID jobId, String operation, String itemId, String itemType, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogWarn(message, strJobId, operation, itemId, itemType, t);
    removeJobMDC();
  }

  private void doLogWarn(String message, String jobId, String operation, String itemId, String itemType) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().warn(message);
  }

  private void doLogWarn(String message, String jobId, String operation, String itemId, String itemType, Throwable t) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().warn(message, t);
  }*/
}
