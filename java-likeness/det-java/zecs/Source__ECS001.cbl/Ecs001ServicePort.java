package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Ecs001Service}. */
public interface Ecs001ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    void handleLink();

}
