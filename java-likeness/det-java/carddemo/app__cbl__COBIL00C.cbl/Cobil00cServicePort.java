package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Cobil00cService}. */
public interface Cobil00cServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Object handleTransaction(String transid, Cobil00cCarddemoCommarea request);

    Object handleTransaction(String transid, Cobil00cCarddemoCommarea request, byte[] area);

    Cobil00cCarddemoCommarea handleLink(Cobil00cCarddemoCommarea request);

    Cobil00cCarddemoCommarea handleLink(Cobil00cCarddemoCommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
