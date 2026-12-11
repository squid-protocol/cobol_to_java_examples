package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link CocrdslcService}. */
public interface CocrdslcServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Object handleTransaction(String transid, CocrdslcCommarea request);

    Object handleTransaction(String transid, CocrdslcCommarea request, byte[] area);

    CocrdslcCommarea handleLink(CocrdslcCommarea request);

    CocrdslcCommarea handleLink(CocrdslcCommarea request, byte[] area);

    int runBatch(List<Dd> dds, String parm);

}
