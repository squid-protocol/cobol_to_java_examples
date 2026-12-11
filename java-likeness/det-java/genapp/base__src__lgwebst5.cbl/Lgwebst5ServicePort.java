package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgwebst5Service}. */
public interface Lgwebst5ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgwebst5Dfhcommarea handleTransaction(String transid, Lgwebst5Dfhcommarea request);

    Lgwebst5Dfhcommarea handleTransaction(String transid, Lgwebst5Dfhcommarea request, byte[] area);

}
