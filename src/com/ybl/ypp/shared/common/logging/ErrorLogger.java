package com.ybl.ypp.shared.common.logging;

import java.util.Optional;
import java.util.UUID;
import org.springframework.util.Assert;

public interface ErrorLogger extends LoggerSupport {

 /* default void error(LogMessage message) {
    Assert.notNull(message, "Message must not be empty!");
    if(null==message.getError()) {
      this.doLogError(message.getMessage(), message.getJobId(), message.getOperation(), message.getItemId(), message.getItemType());
    } else {
      this.doLogError(message.getMessage(), message.getJobId(), message.getOperation(), message.getItemId(), message.getItemType(), message.getError());
    }
    removeJobMDC();
  }

  default void error(String message, UUID jobId, String operation) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogError(message, strJobId, operation, null, null);
    removeJobMDC();
  }
  
  default void error(String message, UUID jobId, String operation, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogError(message, strJobId, operation, null, null, t);
    removeJobMDC();
  }

  default void error(String message, UUID jobId, String operation, String itemId) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogError(message, strJobId, operation, itemId, null);
    removeJobMDC();
  }

  default void error(String message, UUID jobId, String operation, String itemId, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogError(message, strJobId, operation, itemId, null, t);
    removeJobMDC();
  }

  default void error(String message, UUID jobId, String operation, String itemId, String itemType) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogError(message, strJobId, operation, itemId, itemType);
    removeJobMDC();
  }

  default void error(String message, UUID jobId, String operation, String itemId, String itemType, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogError(message, strJobId, operation, itemId, itemType, t);
    removeJobMDC();
  }

  private void doLogError(String message, String jobId, String operation, String itemId, String itemType) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().error(message);
  }

  private void doLogError(String message, String jobId, String operation, String itemId, String itemType, Throwable t) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().error(message, t);
  }*/
}
