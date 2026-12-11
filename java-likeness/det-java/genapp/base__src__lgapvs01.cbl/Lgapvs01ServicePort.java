package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgapvs01Service}. */
public interface Lgapvs01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgapvs01Dfhcommarea handleLink(Lgapvs01Dfhcommarea request);

    Lgapvs01Dfhcommarea handleLink(Lgapvs01Dfhcommarea request, byte[] area);

}
