package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgupvs01Service}. */
public interface Lgupvs01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgupvs01Dfhcommarea handleLink(Lgupvs01Dfhcommarea request);

    Lgupvs01Dfhcommarea handleLink(Lgupvs01Dfhcommarea request, byte[] area);

}
