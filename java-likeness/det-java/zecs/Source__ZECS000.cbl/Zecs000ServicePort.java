package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Zecs000Service}. */
public interface Zecs000ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Zecs000Dfhcommarea handleTransaction(String transid, Zecs000Dfhcommarea request);

    Zecs000Dfhcommarea handleTransaction(String transid, Zecs000Dfhcommarea request, byte[] area);

}
