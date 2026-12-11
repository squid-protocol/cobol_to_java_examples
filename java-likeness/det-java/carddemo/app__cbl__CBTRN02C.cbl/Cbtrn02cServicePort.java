package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.entity.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Cbtrn02cService}. */
public interface Cbtrn02cServicePort {

    int runProgram();

    int runBatch(List<Dd> dds, String parm);

}
