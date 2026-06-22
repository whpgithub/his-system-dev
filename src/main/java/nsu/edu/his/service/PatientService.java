package nsu.edu.his.service;

import com.mybatisflex.core.service.IService;
import nsu.edu.his.entity.Patient;

import java.util.List;

/**
 * @Classname PatientService
 * @Description 挂号管理service层接口
 */
public interface PatientService extends IService<Patient> {
    List<Patient> selectConsumeCheckoutPatientList();

    List<Patient> selectConsumeMedicineList();
}
