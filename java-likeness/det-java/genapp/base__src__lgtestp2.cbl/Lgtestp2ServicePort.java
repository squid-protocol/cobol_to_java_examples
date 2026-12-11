package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgtestp2Service}. */
public interface Lgtestp2ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgtestp2CommArea handleTransaction(String transid, Lgtestp2CommArea request);

    Lgtestp2CommArea handleTransaction(String transid, Lgtestp2CommArea request, byte[] area);

}
