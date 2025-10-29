package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import com.hello.shared.model.Province;
import java.util.List;

@RemoteServiceRelativePath("province")
public interface ProvinceService extends RemoteService {
    Province getProvinceById(String idProvince);
    List<Province> getAllProvinces();
}