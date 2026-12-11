package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgicvs01Service}. */
public interface Lgicvs01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgicvs01Dfhcommarea handleTransaction(String transid, Lgicvs01Dfhcommarea request);

    Lgicvs01Dfhcommarea handleTransaction(String transid, Lgicvs01Dfhcommarea request, byte[] area);

}
