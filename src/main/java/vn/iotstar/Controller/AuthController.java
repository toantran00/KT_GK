package vn.iotstar.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import vn.iotstar.Service.UserService_23110345;
import vn.iotstar.entity.User_23110345;
import vn.iotstar.model.UserModel_23110345;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@SessionAttributes("user")
public class AuthController {

	@Autowired
	private UserService_23110345 userService;

	@GetMapping("/login")
	public String loginPage(HttpServletRequest request, Model model) {
		HttpSession session = request.getSession(false);
		if (session != null && session.getAttribute("user") != null) {
			return "redirect:/home";
		}

		model.addAttribute("userModel", new User_23110345());

		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if ("rememberedUser".equals(cookie.getName())) {
					String username = cookie.getValue();
					model.addAttribute("rememberedUsername", username);
					model.addAttribute("rememberMe", true);
					break;
				}
			}
		}

		return "web/login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password,
			@RequestParam(defaultValue = "false") boolean rememberMe, HttpServletRequest request,
			HttpServletResponse response, RedirectAttributes redirectAttributes) {

		try {
			Optional<User_23110345> userOpt = userService.findByUsername(username);

			if (userOpt.isPresent() && userOpt.get().getPassword().equals(password) && userOpt.get().getActive()) {
				User_23110345 user = userOpt.get();

				HttpSession session = request.getSession(true);
				session.setAttribute("user", user);
				session.setAttribute("userId", user.getUsername());
				session.setAttribute("userName", user.getUsername());
				session.setAttribute("userEmail", user.getEmail());
				session.setAttribute("userFullname", user.getFullname());
				session.setAttribute("isAdmin", user.getAdmin());
				session.setMaxInactiveInterval(30 * 60); // 30 phút

				if (rememberMe) {
					Cookie rememberCookie = new Cookie("rememberedUser", username);
					rememberCookie.setMaxAge(7 * 24 * 60 * 60); // 7 ngày
					rememberCookie.setPath("/");
					rememberCookie.setHttpOnly(true);
					response.addCookie(rememberCookie);
				} else {
					// Xóa cookie nếu không chọn remember me
					Cookie rememberCookie = new Cookie("rememberedUser", "");
					rememberCookie.setMaxAge(0);
					rememberCookie.setPath("/");
					response.addCookie(rememberCookie);
				}

				if (user.getAdmin()) {
					return "redirect:/admin/dashboard";
				}
				return "redirect:/home";
			} else {
				redirectAttributes.addFlashAttribute("error", "Tên đăng nhập hoặc mật khẩu không chính xác!");
				return "redirect:/login";
			}

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Đã xảy ra lỗi trong quá trình đăng nhập!");
			return "redirect:/login";
		}
	}

	@GetMapping("/register")
	public String registerPage(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session != null && session.getAttribute("user") != null) {
			return "redirect:/home";
		}
		return "web/register";
	}

	@PostMapping("/register")
	public String register(@RequestParam String email, @RequestParam String fullname, @RequestParam String phone,
			@RequestParam String password, @RequestParam String confirmPassword,
			RedirectAttributes redirectAttributes) {

		try {
			if (!password.equals(confirmPassword)) {
				redirectAttributes.addFlashAttribute("error", "Mật khẩu xác nhận không khớp!");
				return "redirect:/register";
			}

			if (email == null || email.trim().isEmpty()) {
				redirectAttributes.addFlashAttribute("error", "Email không được để trống!");
				return "redirect:/register";
			}

			if (password == null || password.length() < 6) {
				redirectAttributes.addFlashAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự!");
				return "redirect:/register";
			}

			User_23110345 newUser = new User_23110345();
			newUser.setEmail(email.trim());
			newUser.setFullname(fullname != null ? fullname.trim() : "");
			newUser.setPhone(phone != null ? phone.trim() : "");
			newUser.setPassword(password);
			newUser.setActive(true);
			newUser.setAdmin(false);

			Boolean success = userService.register(newUser);

			if (success) {
				redirectAttributes.addFlashAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
				return "redirect:/login";
			} else {
				redirectAttributes.addFlashAttribute("error", "Email đã tồn tại! Vui lòng chọn email khác.");
				return "redirect:/register";
			}

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Đã xảy ra lỗi trong quá trình đăng ký!");
			return "redirect:/register";
		}
	}

	@GetMapping("/logout")
	public String logout(HttpServletRequest request, HttpServletResponse response, SessionStatus sessionStatus) {
		try {
			HttpSession session = request.getSession(false);
			if (session != null) {
				session.removeAttribute("user");
				session.removeAttribute("userId");
				session.removeAttribute("userName");
				session.removeAttribute("userEmail");
				session.removeAttribute("userFullname");
				session.removeAttribute("isAdmin");
				session.invalidate();
			}

			sessionStatus.setComplete();

			Cookie rememberCookie = new Cookie("rememberedUser", "");
			rememberCookie.setMaxAge(0);
			rememberCookie.setPath("/");
			rememberCookie.setHttpOnly(true);
			response.addCookie(rememberCookie);

			Cookie sessionCookie = new Cookie("JSESSIONID", "");
			sessionCookie.setMaxAge(0);
			sessionCookie.setPath("/");
			response.addCookie(sessionCookie);

		} catch (Exception e) {
			System.out.println("Lỗi đăng xuất: " + e.getMessage());
		}

		return "redirect:/login?logout=true";
	}

	@GetMapping("/signout")
	public String signout(HttpServletRequest request, HttpServletResponse response, SessionStatus sessionStatus) {
		return logout(request, response, sessionStatus);
	}

	@GetMapping("/profile")
	public String profile(HttpServletRequest request, RedirectAttributes redirectAttributes, Model model) {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("user") == null) {
			redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để xem thông tin cá nhân!");
			return "redirect:/login";
		}

		model.addAttribute("user", session.getAttribute("user"));
		return "web/profile";
	}
}