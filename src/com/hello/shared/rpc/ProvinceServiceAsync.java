package com.hello.shared.rpc;

import com.hello.shared.model.Province;
import com.google.gwt.user.client.rpc.AsyncCallback;
import java.util.List;

public interface ProvinceServiceAsync {
    void getProvinceById(String idProvince, AsyncCallback<Province> callback);
    void getAllProvinces(AsyncCallback<List<Province>> callback);
}