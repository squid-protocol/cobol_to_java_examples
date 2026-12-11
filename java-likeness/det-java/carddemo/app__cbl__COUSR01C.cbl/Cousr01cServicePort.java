package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Cousr01cService}. */
public interface Cousr01cServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Object handleTransaction(String transid, CarddemoCommarea request);

    Object handleTransaction(String transid, CarddemoCommarea request, byte[] area);

    CarddemoCommarea handleLink(CarddemoCommarea request);

    CarddemoCommarea handleLink(CarddemoCommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
