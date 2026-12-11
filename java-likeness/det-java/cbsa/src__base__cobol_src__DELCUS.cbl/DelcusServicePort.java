package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link DelcusService}. */
public interface DelcusServicePort {

    int runProgram();

    void runTask(CicsTask task);

    DelcusDfhcommarea handleLink(DelcusDfhcommarea request);

    DelcusDfhcommarea handleLink(DelcusDfhcommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
