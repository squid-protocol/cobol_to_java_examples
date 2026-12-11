package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import java.util.List;

/** Public entry-point contract for {@link Sam1Service}. */
public interface Sam1ServicePort {

    int runProgram();

    int runBatch(List<Dd> dds, String parm);

}
