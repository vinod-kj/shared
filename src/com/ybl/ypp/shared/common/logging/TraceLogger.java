package com.ybl.ypp.shared.common.logging;

import java.util.Optional;
import java.util.UUID;
import org.springframework.util.Assert;

public interface TraceLogger extends LoggerSupport {

 /* default void trace(LogMessage message) {
    Assert.notNull(message, "Message must not be empty!");
    if(null==message.getError()) {
      this.doLogTrace(message.getMessage(), message.getJobId(), message.getOperation(), message.getItemId(), message.getItemType());
    } else {
      this.doLogTrace(message.getMessage(), message.getJobId(), message.getOperation(), message.getItemId(), message.getItemType(), message.getError());
    }
    removeJobMDC();
  }

  default void trace(String message, UUID jobId, String operation) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogTrace(message, strJobId, operation, null, null);
    removeJobMDC();
  }
  
  default void trace(String message, UUID jobId, String operation, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogTrace(message, strJobId, operation, null, null, t);
    removeJobMDC();
  }

  default void trace(String message, UUID jobId, String operation, String itemId) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogTrace(message, strJobId, operation, itemId, null);
    removeJobMDC();
  }

  default void trace(String message, UUID jobId, String operation, String itemId, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogTrace(message, strJobId, operation, itemId, null, t);
    removeJobMDC();
  }

  default void trace(String message, UUID jobId, String operation, String itemId, String itemType) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogTrace(message, strJobId, operation, itemId, itemType);
    removeJobMDC();
  }

  default void trace(String message, UUID jobId, String operation, String itemId, String itemType, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogTrace(message, strJobId, operation, itemId, itemType, t);
    removeJobMDC();
  }

  private void doLogTrace(String message, String jobId, String operation, String itemId, String itemType) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().info(message);
  }

  private void doLogTrace(String message, String jobId, String operation, String itemId, String itemType, Throwable t) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().info(message, t);
  }*/
}
