package CodewithHarry.entitiy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="emptab")
public class Employee {
	@Id //PK
	 @GeneratedValue
	 @Column(name="eid")
	 private Integer id;
	 @Column(name="ename")
	 private String empName;
	 @Column(name="edept")
	 private String empDept;
	 @Column(name="eproj")
	 private String empProj;
	}