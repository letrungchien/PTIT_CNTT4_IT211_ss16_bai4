package org.example.bai4.security;

import org.example.bai4.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Lớp đóng gói thông tin người dùng theo chuẩn của Spring Security.
 * Đây là "cầu nối" giữa Entity User của ứng dụng và hệ thống bảo mật.
 */
public class UserPrincipal implements UserDetails {

    private final User user;
    private final List<GrantedAuthority> authorities;

    public UserPrincipal(User user, List<GrantedAuthority> authorities) {
        this.user = user;
        this.authorities = authorities;
    }

    // ---- Các phương thức bắt buộc của UserDetails ----

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    /**
     * Tài khoản chưa hết hạn - trả về true để luôn hợp lệ.
     * Mở rộng sau nếu cần logic kiểm tra hạn tài khoản.
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Tài khoản không bị khóa - trả về true để luôn hợp lệ.
     * Mở rộng sau nếu cần logic khóa tài khoản.
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * Thông tin xác thực chưa hết hạn - trả về true để luôn hợp lệ.
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Tài khoản đang được kích hoạt - trả về true để luôn hợp lệ.
     * Mở rộng sau nếu cần logic enable/disable tài khoản.
     */
    @Override
    public boolean isEnabled() {
        return true;
    }

    /**
     * Tiện ích: lấy Entity User gốc khi cần truy cập các trường không thuộc UserDetails.
     */
    public User getUser() {
        return user;
    }
}
