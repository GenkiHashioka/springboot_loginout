package com.example.demo;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;


//初期画面表示とログイン操作をするためのコントローラー
@Controller
public class AccountController {
	@Autowired
	HttpSession session;
	
	// 初期画面表示
	@RequestMapping("/")
	public String login() {
		// セッションの初期化
		session.invalidate();
		return "index";
	}
	
	// ログインコントローラー
	@RequestMapping(value = "/login")
	// リクエストパラメーターで引数に値を受取、次の処理を実行。
	public ModelAndView doLogin(@RequestParam("name") String name, ModelAndView mv) {
		// 名無しの場合、エラーメッセージを表示させて、index.htmlを再度表示。
		if (name == null || name.length() == 0) {
			mv.addObject("message", "名前を入力してください");
			mv.setViewName("index");
			return mv;
		}
		
		
		// セッションスコープに名前を格納
		session.setAttribute("name", name);
		// inputDate.htmlのnameに値を代入して表示させる。
		mv.addObject("name", name);
		mv.setViewName("inputDate");
		return mv;
	}
}
