package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Zecs002Service}. */
public interface Zecs002ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Object handleTransaction(String transid, Object request);

}
