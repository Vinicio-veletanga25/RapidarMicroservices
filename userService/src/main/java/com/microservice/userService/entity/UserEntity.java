package com.microservice.userService.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(value="user")
@Getter
@Setter
@NoArgsConstructor
public class UserEntity {
    @Id
    private String user_id;
    private String user_name;
    private String user_rol;

}
