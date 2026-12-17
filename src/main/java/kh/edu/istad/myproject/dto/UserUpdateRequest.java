
package kh.edu.istad.myproject.dto;

import lombok.Data;

@Data
public class UserUpdateRequest {

    private String name;

    private Boolean isActive;
}
