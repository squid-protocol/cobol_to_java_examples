package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import java.util.List;

/** Public entry-point contract for {@link Cbpaup0cService}. */
public interface Cbpaup0cServicePort {

    int runProgram();

    int runBatch(List<Dd> dds, String parm);

}
