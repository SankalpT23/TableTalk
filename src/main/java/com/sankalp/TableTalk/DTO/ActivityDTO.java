package com.sankalp.TableTalk.DTO;

import com.sankalp.TableTalk.Model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ActivityDTO {
    private String id;
    private ActivityType type;
    private String content;
}
