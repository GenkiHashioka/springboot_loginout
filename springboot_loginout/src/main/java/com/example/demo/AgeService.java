package com.example.demo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AgeService {
// 誕生日と今日の日付を格納するためのフィールド
	private LocalDate birthday;
	private LocalDate today;
//	コンストラクタ year month day を引数として受取、最初にLocalDate型に変換。
	public AgeService(int year, int month, int day) {
		this.birthday = LocalDate.of(year, month, month);
		this.today = LocalDate.now();
	}
	
	// ChronoUnitライブラリを使用して、誕生日から今日までの年数を計算。
	public long calcAge() {
		long duration = ChronoUnit.YEARS.between(birthday, today);
		return duration;
	}
	
	// ChronoUnitライブラリを使用して、単女王日から今日までの日にちを計算。
	public long calcDayCount() {
		long duration = ChronoUnit.DAYS.between(birthday, today);
		return duration;
	}
	
	// 入力された年月日を文字列に変換して返す。
	public String getBirthday() {
		return birthday.getYear() + "年" + birthday.getMonthValue() + "月" + birthday.getDayOfMonth() + "日";
	}
}
