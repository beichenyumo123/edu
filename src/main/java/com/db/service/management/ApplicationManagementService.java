package com.db.service.management;

import com.db.pojo.main.Application;
import com.db.pojo.main.ApplicationView;


import java.util.List;

public interface ApplicationManagementService {
    List<ApplicationView> getAllApplication();

    List<ApplicationView> getApplicationByPosition(Boolean isHandled);

    Integer handleApplication(Application application);
}
