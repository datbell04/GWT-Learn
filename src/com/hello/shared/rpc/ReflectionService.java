package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import java.util.List;

@RemoteServiceRelativePath("reflection")
public interface ReflectionService extends RemoteService {
    List<String> getFieldNames(String className); 
}