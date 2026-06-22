package nsu.edu.his.service;

import com.mybatisflex.core.service.IService;
import nsu.edu.his.entity.Consume;
import nsu.edu.his.entity.dto.CheckOutDTO;

import java.util.List;

/**
 * @Classname ConsumeService
 * @Description 医技/药房订单service
 */
public interface ConsumeService extends IService<Consume> {

    List<Consume> selectCheckoutListByRecordId(int recordId);

    List<Consume> selectMedicineByRecordId(int recordId);

    boolean updateResultById(CheckOutDTO result);

    boolean checkPayment(int id);

    boolean checkTakeMed(int id);

    boolean updateExecute(int id,int execute);

    boolean updatePayment(int id);

    boolean updateTakeMed(int id);
}