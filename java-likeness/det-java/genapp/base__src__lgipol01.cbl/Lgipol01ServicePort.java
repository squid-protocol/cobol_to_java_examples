package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgipol01Service}. */
public interface Lgipol01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgipol01Dfhcommarea handleLink(Lgipol01Dfhcommarea request);

    Lgipol01Dfhcommarea handleLink(Lgipol01Dfhcommarea request, byte[] area);

}
