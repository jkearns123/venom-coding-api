package com.venomcoding.venom_coding_api.user.mapper;

import com.venomcoding.venom_coding_api.user.application.dto.ReadUserDTO;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserManagementDTO;
import com.venomcoding.venom_coding_api.user.domain.Authority;
import com.venomcoding.venom_coding_api.user.domain.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    ReadUserDTO readUserDTOToUser(User user);

    ReadUserManagementDTO readUserManagementDTOToUser(User user);
    default String mapAuthoritiesToString(Authority authority) {
        return authority.getName();
    }
}
