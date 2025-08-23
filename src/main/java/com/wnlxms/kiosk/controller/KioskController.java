package com.wnlxms.kiosk.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wnlxms.kiosk.aop.AccessLoggAble;
import com.wnlxms.kiosk.aop.BlockBot;
import com.wnlxms.kiosk.service.AccessLogService;
import com.wnlxms.kiosk.service.CategoryService;
import com.wnlxms.kiosk.service.ReceiptService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class KioskController {
	private final CategoryService categoryService;
	private final AccessLogService accessLogService;
	private final ReceiptService receiptService;	

	@BlockBot
	@AccessLoggAble(action = "루트 접속")
    @GetMapping("/")
    public String root() {
        return "redirect:/home";
    }
	
	@BlockBot
	@AccessLoggAble(action = "홈 화면 접속")
	@GetMapping("/home")
	public String home(HttpServletRequest request, Model model) {
		var categoryList = categoryService.getAllCategoryList();
		model.addAttribute("categoryList", categoryList);
		return "home";
	}
	
	@BlockBot
	@AccessLoggAble(action = "영수증 페이지 접속")
	@GetMapping("/receipt/{id}")
	public String receipt(@PathVariable int id, Model model) {
		var receiptDto = receiptService.getReceipt(id);
		var receiptProductList = receiptService.getReceiptProductList(id);
		model.addAttribute("receiptDto", receiptDto);
		model.addAttribute("receiptProductList", receiptProductList);
		return "receipt";
	}

	@BlockBot
	@GetMapping("/accesslog")
	public String accesslog(HttpServletRequest request, Model model) {
		var logs = accessLogService.getAllLogs(true);
		model.addAttribute("logs", logs);
		return "accesslog";
	}

}
