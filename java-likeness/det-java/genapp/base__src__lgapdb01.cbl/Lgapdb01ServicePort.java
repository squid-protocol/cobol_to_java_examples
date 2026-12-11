package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgapdb01Service}. */
public interface Lgapdb01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgapdb01Dfhcommarea handleLink(Lgapdb01Dfhcommarea request);

    Lgapdb01Dfhcommarea handleLink(Lgapdb01Dfhcommarea request, byte[] area);

}
