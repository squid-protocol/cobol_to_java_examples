package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgupdb01Service}. */
public interface Lgupdb01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgupdb01Dfhcommarea handleLink(Lgupdb01Dfhcommarea request);

    Lgupdb01Dfhcommarea handleLink(Lgupdb01Dfhcommarea request, byte[] area);

}
