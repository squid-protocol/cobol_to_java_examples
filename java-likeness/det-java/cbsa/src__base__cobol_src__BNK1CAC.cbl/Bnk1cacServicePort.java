package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Bnk1cacService}. */
public interface Bnk1cacServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Bnk1cacWsCommArea handleTransaction(String transid, Bnk1cacWsCommArea request);

    Bnk1cacWsCommArea handleTransaction(String transid, Bnk1cacWsCommArea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
