package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgacvs01Service}. */
public interface Lgacvs01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgacvs01Dfhcommarea handleLink(Lgacvs01Dfhcommarea request);

    Lgacvs01Dfhcommarea handleLink(Lgacvs01Dfhcommarea request, byte[] area);

}
