package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgtestp1Service}. */
public interface Lgtestp1ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgtestp1CommArea handleTransaction(String transid, Lgtestp1CommArea request);

    Lgtestp1CommArea handleTransaction(String transid, Lgtestp1CommArea request, byte[] area);

}
