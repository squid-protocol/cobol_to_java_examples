package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgicus01Service}. */
public interface Lgicus01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgicus01Dfhcommarea handleLink(Lgicus01Dfhcommarea request);

    Lgicus01Dfhcommarea handleLink(Lgicus01Dfhcommarea request, byte[] area);

}
