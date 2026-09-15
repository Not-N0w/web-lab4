package com.github.not.n0w.lab4.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

// hit.Info threadId threadStart ThreadEnd
@AllArgsConstructor
@Data
public class HitThreadInfo {
    String hitCoords;
    long threadId;
    String threadStart;
    String threadEnd;
}
