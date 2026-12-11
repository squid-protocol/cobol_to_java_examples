package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgacdb02Service}. */
public interface Lgacdb02ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgacdb02Dfhcommarea handleLink(Lgacdb02Dfhcommarea request);

    Lgacdb02Dfhcommarea handleLink(Lgacdb02Dfhcommarea request, byte[] area);

}
