package vn.iotstar.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import vn.iotstar.Service.CategoryService_23110345;
import vn.iotstar.Service.FavoriteService_23110345;
import vn.iotstar.Service.ShareService_23110345;
import vn.iotstar.Service.VideoService_23110345;
import vn.iotstar.entity.Category_23110345;
import vn.iotstar.entity.User_23110345;
import vn.iotstar.entity.Video_23110345;
import vn.iotstar.model.VideoModel_23110345;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/admin/videos")
public class VideoController_23110345 {

	@Autowired
	private VideoService_23110345 videoService;
	@Autowired
	private CategoryService_23110345 categoryService;

	@Autowired
	private FavoriteService_23110345 favoriteService;

	@Autowired
	private ShareService_23110345 shareService;

	// Hiển thị danh sách video với phân trang (6 video/trang)
	@GetMapping("")
	public String listVideos(@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "6") int size,
			@RequestParam(value = "sort", defaultValue = "videold") String sort,
			@RequestParam(value = "direction", defaultValue = "asc") String direction,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "active", required = false) Boolean active, HttpSession session, Model model,
			RedirectAttributes redirectAttributes) {

		// Kiểm tra quyền admin
		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		// Tạo Pageable với sắp xếp
		Sort.Direction sortDirection = direction.equals("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));

		Page<Video_23110345> videoPage;

		// Tìm kiếm theo điều kiện
		if (search != null && !search.trim().isEmpty() && active != null) {
			videoPage = videoService.findByTitleContainingAndActive(search.trim(), active, pageable);
		} else if (search != null && !search.trim().isEmpty()) {
			videoPage = videoService.findByTitleContaining(search.trim(), pageable);
		} else if (active != null) {
			videoPage = videoService.findByActive(active, pageable);
		} else {
			videoPage = videoService.findAll(pageable);
		}

		// Thêm attributes cho view
		model.addAttribute("videoPage", videoPage);
		model.addAttribute("videos", videoPage.getContent());
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", videoPage.getTotalPages());
		model.addAttribute("totalElements", videoPage.getTotalElements());
		model.addAttribute("search", search);
		model.addAttribute("active", active);
		model.addAttribute("sort", sort);
		model.addAttribute("direction", direction);

		return "admin/videos/list";
	}

	// Hiển thị form thêm video
	@GetMapping("/add")
	public String showAddForm(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		model.addAttribute("video", new VideoModel_23110345());
		model.addAttribute("isEdit", false);
		return "admin/videos/form";
	}

	// Xử lý thêm video
	@PostMapping("/add")
	public String addVideo(@ModelAttribute VideoModel_23110345 videoModel, HttpSession session,
			RedirectAttributes redirectAttributes) {

		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		try {
			// Kiểm tra videold đã tồn tại
			if (videoService.existsById(videoModel.getVideold())) {
				redirectAttributes.addFlashAttribute("error", "Video ID đã tồn tại!");
				return "redirect:/admin/videos/add";
			}

			// Chuyển đổi từ Model sang Entity
			Video_23110345 video = new Video_23110345();
			video.setVideold(videoModel.getVideold());
			video.setTitle(videoModel.getTitle());
			video.setPoster(videoModel.getPoster());
			video.setViews(videoModel.getViews() != null ? videoModel.getViews() : 0);
			video.setDescription(videoModel.getDescription());
			video.setActive(videoModel.getActive() != null ? videoModel.getActive() : true);
			video.setCategoryId(videoModel.getCategoryId());

			videoService.save(video);
			redirectAttributes.addFlashAttribute("success", "Thêm video thành công!");

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
		}

		return "redirect:/admin/videos";
	}

	// Hiển thị form sửa video
	@GetMapping("/edit/{videold}")
	public String showEditForm(@PathVariable String videold, HttpSession session, Model model,
			RedirectAttributes redirectAttributes) {

		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		Optional<Video_23110345> videoOpt = videoService.findById(videold);
		if (videoOpt.isEmpty()) {
			redirectAttributes.addFlashAttribute("error", "Không tìm thấy video!");
			return "redirect:/admin/videos";
		}

		// Chuyển đổi từ Entity sang Model
		Video_23110345 video = videoOpt.get();
		VideoModel_23110345 videoModel = new VideoModel_23110345();
		videoModel.setVideold(video.getVideold());
		videoModel.setTitle(video.getTitle());
		videoModel.setPoster(video.getPoster());
		videoModel.setViews(video.getViews());
		videoModel.setDescription(video.getDescription());
		videoModel.setActive(video.getActive());
		videoModel.setCategoryId(video.getCategoryId());

		model.addAttribute("video", videoModel);
		model.addAttribute("isEdit", true);
		return "admin/videos/form";
	}

	// Xử lý cập nhật video
	@PostMapping("/edit/{videold}")
	public String updateVideo(@PathVariable String videold, @ModelAttribute VideoModel_23110345 videoModel,
			HttpSession session, RedirectAttributes redirectAttributes) {

		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		try {
			Optional<Video_23110345> videoOpt = videoService.findById(videold);
			if (videoOpt.isEmpty()) {
				redirectAttributes.addFlashAttribute("error", "Không tìm thấy video!");
				return "redirect:/admin/videos";
			}

			// Cập nhật thông tin
			Video_23110345 video = videoOpt.get();
			video.setTitle(videoModel.getTitle());
			video.setPoster(videoModel.getPoster());
			video.setDescription(videoModel.getDescription());
			video.setActive(videoModel.getActive());
			video.setCategoryId(videoModel.getCategoryId());
			// Không cập nhật videold và views

			videoService.save(video);
			redirectAttributes.addFlashAttribute("success", "Cập nhật video thành công!");

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
		}

		return "redirect:/admin/videos";
	}

	// Xóa video
	@GetMapping("/delete/{videold}")
	public String deleteVideo(@PathVariable String videold, HttpSession session,
			RedirectAttributes redirectAttributes) {

		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		try {
			if (!videoService.existsById(videold)) {
				redirectAttributes.addFlashAttribute("error", "Không tìm thấy video!");
				return "redirect:/admin/videos";
			}

			videoService.deleteById(videold);
			redirectAttributes.addFlashAttribute("success", "Xóa video thành công!");

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Không thể xóa video: " + e.getMessage());
		}

		return "redirect:/admin/videos";
	}

	// Toggle trạng thái active
	@GetMapping("/toggle/{videold}")
	public String toggleActive(@PathVariable String videold, HttpSession session,
			RedirectAttributes redirectAttributes) {

		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		try {
			Video_23110345 video = videoService.toggleActive(videold);
			if (video != null) {
				String status = video.getActive() ? "kích hoạt" : "vô hiệu hóa";
				redirectAttributes.addFlashAttribute("success", "Đã " + status + " video thành công!");
			} else {
				redirectAttributes.addFlashAttribute("error", "Không tìm thấy video!");
			}
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
		}

		return "redirect:/admin/videos";
	}

	// Xem chi tiết video
	@GetMapping("/view/{videold}")
	public String viewVideo(@PathVariable String videold, HttpSession session, Model model,
			RedirectAttributes redirectAttributes) {

		if (!isAdmin(session, redirectAttributes)) {
			return "redirect:/login";
		}

		Optional<Video_23110345> videoOpt = videoService.findById(videold);
		if (videoOpt.isEmpty()) {
			redirectAttributes.addFlashAttribute("error", "Không tìm thấy video!");
			return "redirect:/admin/videos";
		}

		model.addAttribute("video", videoOpt.get());
		return "admin/videos/view";
	}

	// Phương thức kiểm tra quyền admin
	private boolean isAdmin(HttpSession session, RedirectAttributes redirectAttributes) {
		if (session == null || session.getAttribute("user") == null) {
			redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập!");
			return false;
		}

		User_23110345 user = (User_23110345) session.getAttribute("user");
		if (!user.getAdmin()) {
			redirectAttributes.addFlashAttribute("error", "Bạn không có quyền truy cập!");
			return false;
		}

		return true;
	}

	@GetMapping("/detail/{videold}")
	public String videoDetail(@PathVariable String videold, HttpSession session, Model model,
			RedirectAttributes redirectAttributes) {

// Kiểm tra đăng nhập
		if (session == null || session.getAttribute("user") == null) {
			redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để xem video!");
			return "redirect:/login";
		}

		Optional<Video_23110345> videoOpt = videoService.findById(videold);
		if (videoOpt.isEmpty()) {
			redirectAttributes.addFlashAttribute("error", "Không tìm thấy video!");
			return "redirect:/home";
		}

		Video_23110345 video = videoOpt.get();

		videoService.incrementViews(videold);

		String categoryName = "Chưa phân loại";
		try {
			Optional<Category_23110345> categoryOpt = categoryService.findById(video.getCategoryId());
			if (categoryOpt.isPresent()) {
				categoryName = categoryOpt.get().getCategoryname(); // Sửa thành getCategoryname()
			}
		} catch (Exception e) {
			System.out.println("Lỗi khi lấy category: " + e.getMessage());
		}

		long likeCount = favoriteService.countByVideoId(videold);
		long shareCount = shareService.countByVideoId(videold);

		model.addAttribute("video", video);
		model.addAttribute("categoryName", categoryName);
		model.addAttribute("likeCount", likeCount);
		model.addAttribute("shareCount", shareCount);

		return "web/video-detail";
	}
}