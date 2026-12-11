package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link ZecspltService}. */
public interface ZecspltServicePort {

    int runProgram();

    void runTask(CicsTask task);

    ZecspltDfhcommarea handleTransaction(String transid, ZecspltDfhcommarea request);

    ZecspltDfhcommarea handleTransaction(String transid, ZecspltDfhcommarea request, byte[] area);

}
