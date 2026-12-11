package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import java.util.List;

/** Public entry-point contract for {@link PaudblodService}. */
public interface PaudblodServicePort {

    int runProgram();

    int runBatch(List<Dd> dds, String parm);

}
