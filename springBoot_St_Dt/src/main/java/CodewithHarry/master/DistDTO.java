package CodewithHarry.master;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="mst_district")
public class DistDTO  {
	@Id
	@Column(name="district_code")
String distcode;
	@Column(name="district_name")

String distName;
	@Column(name="state_code")

String stCode;
public String getDistcode() {
	return distcode;
}
public void setDistcode(String distcode) {
	this.distcode = distcode;
}
public String getDistName() {
	return distName;
}
public void setDistName(String distName) {
	this.distName = distName;
}
public String getStCode() {
	return stCode;
}
public void setStCode(String stCode) {
	this.stCode = stCode;
}


}
