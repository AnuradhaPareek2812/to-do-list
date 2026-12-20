
package com.example.to_do_list.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ToDo {

    private Long id;
    private String title;
    private boolean completed;

}
