package com.ybl.ypp.shared.mapper;

import com.ybl.ypp.shared.mapper.EntityMapper;
import com.ybl.ypp.shared.domain.ErrorCodeMessageMaster;
import com.ybl.ypp.shared.dto.ErrorCodeMessageMasterDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity {@link ErrorCodeMessageMaster} and its DTO {@link ErrorCodeMessageMasterDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface ErrorCodeMessageMasterMapper extends EntityMapper<ErrorCodeMessageMasterDTO, ErrorCodeMessageMaster> {



    default ErrorCodeMessageMaster fromId(Long id) {
        if (id == null) {
            return null;
        }
        ErrorCodeMessageMaster errorCodeMessageMaster = new ErrorCodeMessageMaster();
        errorCodeMessageMaster.setId(id);
        return errorCodeMessageMaster;
    }
}
