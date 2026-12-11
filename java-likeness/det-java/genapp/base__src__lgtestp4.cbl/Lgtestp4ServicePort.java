package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cics.CicsTask;
import com.gitgalaxy.modernized.dto.screen.*;
import com.gitgalaxy.modernized.dto.contract.*;
import com.gitgalaxy.modernized.entity.vsam.*;
import com.gitgalaxy.modernized.repository.vsam.*;

/** Public entry-point contract for {@link Lgtestp4Service}. */
public interface Lgtestp4ServicePort {

    int runProgram();

    void runTask(CicsTask task);

    Lgtestp4CommArea handleTransaction(String transid, Lgtestp4CommArea request);

    Lgtestp4CommArea handleTransaction(String transid, Lgtestp4CommArea request, byte[] area);

}
