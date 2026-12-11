package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgacdb01Service}. */
public interface Lgacdb01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgacdb01Dfhcommarea handleLink(Lgacdb01Dfhcommarea request);

    Lgacdb01Dfhcommarea handleLink(Lgacdb01Dfhcommarea request, byte[] area);

}
