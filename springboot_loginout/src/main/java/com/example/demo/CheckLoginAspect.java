package com.example.demo;

import jakarta.servlet.http.HttpSession;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//----------------
//AOP
//----------------

@Aspect
@Component
public class CheckLoginAspect {
	@Autowired
	HttpSession session;
	
	// AgeControllerクラスのどのメソッドが呼ばれるときでもその前に、checkLoginメソッドを実行する
	@Before("execution(* *..AgeController.*(..))")
	// 引数JoinPointについては呼び出されたメソッドに関する情報が入る。 今回は何も参照していないが、拡張性の観点からつけておいたほうが良さそう。
	public void checkLogin(JoinPoint jp) {
//		セッションからnameを取り出して変数nameに代入
		String name = (String) session.getAttribute("name");
		// もしセッションに名前がない場合はエラーメッセージを表示
		if (name == null || name.length() == 0) {
			System.err.println("ログインしていません！");
		}
	}
}
