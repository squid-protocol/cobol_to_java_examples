package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgupol01Service}. */
public interface Lgupol01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgupol01Dfhcommarea handleLink(Lgupol01Dfhcommarea request);

    Lgupol01Dfhcommarea handleLink(Lgupol01Dfhcommarea request, byte[] area);

}
