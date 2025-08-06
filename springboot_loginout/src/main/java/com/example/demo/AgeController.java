package com.example.demo;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

// 年齢入力用コントローラー
@Controller
public class AgeController {
	@Autowired
	HttpSession session;
//	リクエストパラメーターを使用してyear month dayの引数を取得。
	@RequestMapping(value = "/calcAge")
	public ModelAndView calcAge(@RequestParam(name = "year", defaultValue = "2000") int year,
	@RequestParam(name = "month", defaultValue = "1") int month,
	@RequestParam(name = "day", defaultValue = "1") int day, ModelAndView mv) {
//		AgeServiceクラスの変数を作成し引数を渡す
		AgeService srv = new AgeService(year, month, day);
		// AgeServiceクラスのメソッドを使用して、年齢、生まれてからの日数を取得。
		mv.addObject("age", srv.calcAge());
		mv.addObject("dayCount", srv.calcDayCount());
		// 誕生日を文字列として取得
		mv.addObject("birthday", srv.getBirthday());
		// sessionからnameを取得
		mv.addObject("name", session.getAttribute("name"));
		// result.htmlに値をセット。
		mv.setViewName("result");
		return mv;
	}
}
