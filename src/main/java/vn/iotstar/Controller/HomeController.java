package vn.iotstar.Controller;

import java.awt.print.Pageable;

import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import vn.iotstar.Service.VideoService_23110345;
import vn.iotstar.entity.User_23110345;
import vn.iotstar.entity.Video_23110345;

@Controller
public class HomeController {

	@GetMapping("/")
	public String index(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
		// Kiểm tra session
		if (session == null || session.getAttribute("user") == null) {
			redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để truy cập!");
			return "redirect:/login";
		}

		User_23110345 user = (User_23110345) session.getAttribute("user");
		model.addAttribute("user", user);
		return "index";
	}

	@GetMapping("/home")
	public String home(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
		if (session == null || session.getAttribute("user") == null) {
			redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để truy cập!");
			return "redirect:/login";
		}

		User_23110345 user = (User_23110345) session.getAttribute("user");
		model.addAttribute("user", user);

		org.springframework.data.domain.Pageable pageable = PageRequest.of(0, 12); // 12 video đầu tiên
		org.springframework.data.domain.Page<Video_23110345> activeVideos = videoService.findByActive(true, pageable);
		model.addAttribute("videos", activeVideos.getContent());

		return "index";
	}

	@GetMapping("/admin")
	public String admin(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
		if (session == null || session.getAttribute("user") == null) {
			redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để truy cập!");
			return "redirect:/login";
		}

		User_23110345 user = (User_23110345) session.getAttribute("user");

		if (!user.getAdmin()) {
			redirectAttributes.addFlashAttribute("error", "Bạn không có quyền truy cập trang này!");
			return "redirect:/home";
		}

		model.addAttribute("user", user);
		return "admin";
	}

	@GetMapping("/admin/dashboard")
	public String adminDashboard(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
		return admin(session, model, redirectAttributes); // Dùng chung với /admin
	}

	@Autowired
	private VideoService_23110345 videoService;

}