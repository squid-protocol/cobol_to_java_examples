package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link CreaccService}. */
public interface CreaccServicePort {

    int runProgram();

    void runTask(CicsTask task);

    CreaccDfhcommarea handleLink(CreaccDfhcommarea request);

    CreaccDfhcommarea handleLink(CreaccDfhcommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
