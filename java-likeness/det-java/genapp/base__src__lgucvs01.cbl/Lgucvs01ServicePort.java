package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgucvs01Service}. */
public interface Lgucvs01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgucvs01Dfhcommarea handleLink(Lgucvs01Dfhcommarea request);

    Lgucvs01Dfhcommarea handleLink(Lgucvs01Dfhcommarea request, byte[] area);

}
