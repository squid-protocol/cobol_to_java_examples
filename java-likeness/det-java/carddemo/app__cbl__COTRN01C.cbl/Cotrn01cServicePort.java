package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Cotrn01cService}. */
public interface Cotrn01cServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Object handleTransaction(String transid, Cotrn01cCarddemoCommarea request);

    Object handleTransaction(String transid, Cotrn01cCarddemoCommarea request, byte[] area);

    Cotrn01cCarddemoCommarea handleLink(Cotrn01cCarddemoCommarea request);

    Cotrn01cCarddemoCommarea handleLink(Cotrn01cCarddemoCommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
