package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Zecs003Service}. */
public interface Zecs003ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Zecs003Dfhcommarea handleLink(Zecs003Dfhcommarea request);

    Zecs003Dfhcommarea handleLink(Zecs003Dfhcommarea request, byte[] area);

}
