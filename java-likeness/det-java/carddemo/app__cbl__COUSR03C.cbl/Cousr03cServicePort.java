package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Cousr03cService}. */
public interface Cousr03cServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Object handleTransaction(String transid, Cousr03cCarddemoCommarea request);

    Object handleTransaction(String transid, Cousr03cCarddemoCommarea request, byte[] area);

    Cousr03cCarddemoCommarea handleLink(Cousr03cCarddemoCommarea request);

    Cousr03cCarddemoCommarea handleLink(Cousr03cCarddemoCommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
