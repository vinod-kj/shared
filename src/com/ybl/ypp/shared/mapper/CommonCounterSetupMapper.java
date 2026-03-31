package com.ybl.ypp.shared.mapper;

import com.ybl.ypp.shared.domain.CommonCounterConfiguration;
import com.ybl.ypp.shared.dto.CommonCounterConfigurationDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity {@link CommonCounterConfiguration} and its DTO {@link CommonCounterConfigurationDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface CommonCounterSetupMapper extends EntityMapper<CommonCounterConfigurationDTO, CommonCounterConfiguration> {



    default CommonCounterConfiguration fromId(Long id) {
        if (id == null) {
            return null;
        }
        CommonCounterConfiguration commonCounterSetup = new CommonCounterConfiguration();
        commonCounterSetup.setId(id);
        return commonCounterSetup;
    }
}
