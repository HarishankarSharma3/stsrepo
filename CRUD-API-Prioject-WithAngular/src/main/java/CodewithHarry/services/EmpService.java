package CodewithHarry.services;

import java.util.List;
import CodewithHarry.entity.Emp;

public interface EmpService {
	Emp createEmp(Emp emp);

	Emp updateEmp(Emp emp, Integer empId);

	Emp getEmpById(Integer empId);

	List<Emp> getAllEmps();

	void deleteEmp(Integer empId);

}
