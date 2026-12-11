package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link LgsetupService}. */
public interface LgsetupServicePort {

    int runProgram();

    void runTask(CicsTask task);

    LgsetupDfhcommarea handleTransaction(String transid, LgsetupDfhcommarea request);

    LgsetupDfhcommarea handleTransaction(String transid, LgsetupDfhcommarea request, byte[] area);

}
