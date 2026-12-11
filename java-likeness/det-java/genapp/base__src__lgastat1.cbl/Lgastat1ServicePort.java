package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgastat1Service}. */
public interface Lgastat1ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgastat1Dfhcommarea handleTransaction(String transid, Lgastat1Dfhcommarea request);

    Lgastat1Dfhcommarea handleTransaction(String transid, Lgastat1Dfhcommarea request, byte[] area);

    void handleChannel(Lgastat1ChannelIn request);

}
