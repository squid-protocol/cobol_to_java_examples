package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.dto.contract.*;
import java.util.List;

/** Public entry-point contract for {@link Cbstm03aService}. */
public interface Cbstm03aServicePort {

    int runProgram();

    int runBatch(List<Dd> dds, String parm);

}
