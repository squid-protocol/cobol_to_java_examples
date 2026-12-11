package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import java.util.List;

/** Public entry-point contract for {@link Sam2Service}. */
public interface Sam2ServicePort {

    int runProgram();

    int runBatch(List<Dd> dds, String parm);

}
