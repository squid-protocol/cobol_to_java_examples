package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Zecs001Service}. */
public interface Zecs001ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Zecs001Dfhcommarea handleTransaction(String transid, Zecs001Dfhcommarea request);

    Zecs001Dfhcommarea handleTransaction(String transid, Zecs001Dfhcommarea request, byte[] area);

}
