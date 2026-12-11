package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgucdb01Service}. */
public interface Lgucdb01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgucdb01Dfhcommarea handleLink(Lgucdb01Dfhcommarea request);

    Lgucdb01Dfhcommarea handleLink(Lgucdb01Dfhcommarea request, byte[] area);

}
