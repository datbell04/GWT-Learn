package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.AsyncCallback;
import java.util.List;

public interface ReflectionServiceAsync {
    void getFieldNames(String className, AsyncCallback<List<String>> callback); 
}