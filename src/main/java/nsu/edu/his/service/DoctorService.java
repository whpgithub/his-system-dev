package nsu.edu.his.service;

import com.mybatisflex.core.service.IService;
import nsu.edu.his.entity.Doctor;
import nsu.edu.his.entity.dto.DoctorDTO;

import java.util.List;

/**
 * @Classname DoctorService
 * @Description 用户管理service层接口
 */
public interface DoctorService extends IService<Doctor> {
    List<DoctorDTO> selectDoctorList();

    DoctorDTO selectDoctorById(int docId);
}
