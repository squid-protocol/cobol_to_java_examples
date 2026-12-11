package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import java.util.List;

/** Public entry-point contract for {@link Cbstm03bService}. */
public interface Cbstm03bServicePort {

    int runProgram();

    void withCallAreas(byte[]... areas);

    int handleCall(Cbstm03bLkM03bArea arg1);

    int runBatch(List<Dd> dds, String parm);

}
