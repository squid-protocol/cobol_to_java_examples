package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgacus01Service}. */
public interface Lgacus01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgacus01Dfhcommarea handleLink(Lgacus01Dfhcommarea request);

    Lgacus01Dfhcommarea handleLink(Lgacus01Dfhcommarea request, byte[] area);

}
