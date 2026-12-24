package com.rpcclass.impl;

import com.rpcclass.HelloRPC;

public class HelloRpcImpl implements HelloRPC {
    public String sayHi(String msg) {
        return "hi consumer:" + msg;
    }
}
