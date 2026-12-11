package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgtestc1Service}. */
public interface Lgtestc1ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgtestc1CommArea handleTransaction(String transid, Lgtestc1CommArea request);

    Lgtestc1CommArea handleTransaction(String transid, Lgtestc1CommArea request, byte[] area);

}
