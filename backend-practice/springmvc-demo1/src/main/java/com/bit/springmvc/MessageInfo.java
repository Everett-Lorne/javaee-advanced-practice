package com.bit.springmvc;

import lombok.*;

//@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessageInfo {
    @Getter
    private String from;
    @Setter
    private String to;
    private String message;
}
