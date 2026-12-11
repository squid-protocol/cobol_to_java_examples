package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.entity.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Cbtrn01cService}. */
public interface Cbtrn01cServicePort {

    int runProgram();

    int runBatch(List<Dd> dds, String parm);

}
