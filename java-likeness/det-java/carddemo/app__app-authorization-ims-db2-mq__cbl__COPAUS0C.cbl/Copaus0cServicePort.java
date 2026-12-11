package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Copaus0cService}. */
public interface Copaus0cServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Object handleTransaction(String transid, Copaus0cCarddemoCommarea request);

    Object handleTransaction(String transid, Copaus0cCarddemoCommarea request, byte[] area);

    Copaus0cCarddemoCommarea handleLink(Copaus0cCarddemoCommarea request);

    Copaus0cCarddemoCommarea handleLink(Copaus0cCarddemoCommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
