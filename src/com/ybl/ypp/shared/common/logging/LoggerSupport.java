package com.ybl.ypp.shared.common.logging;

import org.springframework.util.StringUtils;

//import com.ybl.ypp.DataMaskingUsingFunction;
import com.ybl.ypp.shared.service.DataMaskingUsingFunctionShared;

public interface LoggerSupport {
  abstract org.slf4j.Logger getLogger();

  //abstract DataMaskingUsingFunction getMaskingUtil() ;
  abstract DataMaskingUsingFunctionShared getMaskingUtil() ;

  
}
