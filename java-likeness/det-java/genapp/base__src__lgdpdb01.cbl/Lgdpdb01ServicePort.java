package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgdpdb01Service}. */
public interface Lgdpdb01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgdpdb01Dfhcommarea handleLink(Lgdpdb01Dfhcommarea request);

    Lgdpdb01Dfhcommarea handleLink(Lgdpdb01Dfhcommarea request, byte[] area);

}
