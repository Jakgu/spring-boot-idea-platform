package com.jakgu.shareidea.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IdeaDto {

    private String originatorNick;
    private LocalDateTime publication;
    private String answer;
}
