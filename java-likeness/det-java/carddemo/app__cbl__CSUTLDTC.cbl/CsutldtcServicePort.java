package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.batch.Dd;
import com.gitgalaxy.modernized.cobolrt.Cobol;
import com.gitgalaxy.modernized.call.CobolRef;
import java.util.List;

/** Public entry-point contract for {@link CsutldtcService}. */
public interface CsutldtcServicePort {

    int runProgram();

    void withCallAreas(byte[]... areas);

    int handleCall(CobolRef<String> arg1, CobolRef<String> arg2, CobolRef<String> arg3);

    int runBatch(List<Dd> dds, String parm);

}
