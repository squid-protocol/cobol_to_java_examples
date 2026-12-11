package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link LgstsqService}. */
public interface LgstsqServicePort {

    int runProgram();

    void runTask(CicsTask task);

    LgstsqDfhcommarea handleLink(LgstsqDfhcommarea request);

    LgstsqDfhcommarea handleLink(LgstsqDfhcommarea request, byte[] area);

}
