package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Bnk1ccsService}. */
public interface Bnk1ccsServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Bnk1ccsWsCommArea handleTransaction(String transid, Bnk1ccsWsCommArea request);

    Bnk1ccsWsCommArea handleTransaction(String transid, Bnk1ccsWsCommArea request, byte[] area);

    boolean wideSame(byte[] ebcdic, Object dto);

    int runBatch(List<Dd> dds, String parm);

}
