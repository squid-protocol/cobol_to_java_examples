package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgipvs01Service}. */
public interface Lgipvs01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgipvs01Dfhcommarea handleTransaction(String transid, Lgipvs01Dfhcommarea request);

    Lgipvs01Dfhcommarea handleTransaction(String transid, Lgipvs01Dfhcommarea request, byte[] area);

}
