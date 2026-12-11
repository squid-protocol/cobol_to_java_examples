package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgdpol01Service}. */
public interface Lgdpol01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgdpol01Dfhcommarea handleLink(Lgdpol01Dfhcommarea request);

    Lgdpol01Dfhcommarea handleLink(Lgdpol01Dfhcommarea request, byte[] area);

}
