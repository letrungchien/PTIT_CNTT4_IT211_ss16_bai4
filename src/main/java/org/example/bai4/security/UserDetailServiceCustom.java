package org.example.bai4.security;

import org.example.bai4.entity.User;
import org.example.bai4.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * "Trạm kiểm soát" – triển khai UserDetailsService để Spring Security
 * biết cách truy xuất thông tin người dùng từ Database khi xác thực.
 */
@Service
public class UserDetailServiceCustom implements UserDetailsService {

    private final UserRepository userRepository;

    // Bước 2: Tiêm UserRepository qua Constructor Injection
    public UserDetailServiceCustom(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Bước 3: Tìm kiếm người dùng theo username, xử lý ngoại lệ,
     * chuyển đổi quyền hạn, rồi đóng gói vào UserPrincipal trả về.
     *
     * @param username tên đăng nhập do người dùng cung cấp
     * @return UserDetails chứa thông tin xác thực và phân quyền
     * @throws UsernameNotFoundException nếu không tìm thấy tài khoản
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 3a. Gọi Repository để tìm User trong Database
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Không tìm thấy tài khoản: " + username)
                );

        // 3b. Chuyển đổi quyền hạn: cộng tiền tố "ROLE_" vì Spring Security
        //     yêu cầu tiền tố này khi dùng hasRole() / @PreAuthorize("hasRole(...)")
        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getRole())
        );

        // 3c. Đóng gói Entity User và danh sách quyền vào UserPrincipal rồi trả về
        return new UserPrincipal(user, authorities);
    }
}
