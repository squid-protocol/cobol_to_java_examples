package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgtestp3Service}. */
public interface Lgtestp3ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgtestp3CommArea handleTransaction(String transid, Lgtestp3CommArea request);

    Lgtestp3CommArea handleTransaction(String transid, Lgtestp3CommArea request, byte[] area);

}
