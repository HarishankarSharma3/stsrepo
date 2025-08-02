package CodewithHarry.master;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="mst_state")
public class StateDto {
	@Id
	@Column(name="state_code")
int stCode;
	@Column(name="state_name")

String stName;
	@Column(name="state_short_name")

String stShortName;
	public Integer getStCode() {
		return stCode;
	}
	public void setStCode(Integer stCode) {
		this.stCode = stCode;
	}
	public String getStName() {
		return stName;
	}
	public void setStName(String stName) {
		this.stName = stName;
	}
	public String getStShortName() {
		return stShortName;
	}
	public void setStShortName(String stShortName) {
		this.stShortName = stShortName;
	}
	
	
	
	
}
