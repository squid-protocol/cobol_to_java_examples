package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgipdb01Service}. */
public interface Lgipdb01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgipdb01Dfhcommarea handleLink(Lgipdb01Dfhcommarea request);

    Lgipdb01Dfhcommarea handleLink(Lgipdb01Dfhcommarea request, byte[] area);

}
