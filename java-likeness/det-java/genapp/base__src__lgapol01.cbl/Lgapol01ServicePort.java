package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgapol01Service}. */
public interface Lgapol01ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgapol01Dfhcommarea handleLink(Lgapol01Dfhcommarea request);

    Lgapol01Dfhcommarea handleLink(Lgapol01Dfhcommarea request, byte[] area);

}
