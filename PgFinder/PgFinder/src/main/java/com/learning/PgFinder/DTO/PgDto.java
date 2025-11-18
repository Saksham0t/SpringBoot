package com.learning.PgFinder.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PgDto {

    private String name;
    private String location;
    private List<RoomDto> room;
}
