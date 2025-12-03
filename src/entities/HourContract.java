package entities;

import java.util.Date;

public class HourContract {

	private Date data;

	private double valuePerHour;

	private Integer hours;

	public HourContract(Date data, double valuePerHour, Integer hours) {

		this.data = data;
		this.valuePerHour = valuePerHour;
		this.hours = hours;
	}

	public HourContract() {
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public double getValuePerHour() {
		return valuePerHour;
	}

	public void setValuePerHour(double valuePerHour) {
		this.valuePerHour = valuePerHour;
	}

	public Integer getHours() {
		return hours;
	}

	public void setHours(Integer hours) {
		this.hours = hours;
	}

	public double totalValue() {
		return valuePerHour * hours;
	}

}
