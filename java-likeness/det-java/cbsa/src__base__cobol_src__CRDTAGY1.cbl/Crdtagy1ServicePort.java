package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Crdtagy1Service}. */
public interface Crdtagy1ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Crdtagy1ChannelOut handleTransaction(String transid, Crdtagy1ChannelIn request);

    int runBatch(List<Dd> dds, String parm);

}
