package com.ybl.ypp.shared.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * A CommonYppCaptcha.
 */
@Entity
@Table(name = "ypp_captcha")

public class CommonYppCaptcha implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "user_type", nullable = false)
    private String userType;

    @NotNull
    @Column(name = "user_name", nullable = false)
    private String userName;

    @NotNull
    @Column(name = "captcha", nullable = false)
    private String captcha;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserType() {
        return userType;
    }

    public CommonYppCaptcha userType(String userType) {
        this.userType = userType;
        return this;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUserName() {
        return userName;
    }

    public CommonYppCaptcha userName(String userName) {
        this.userName = userName;
        return this;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getCaptcha() {
        return captcha;
    }

    public CommonYppCaptcha captcha(String captcha) {
        this.captcha = captcha;
        return this;
    }

    public void setCaptcha(String captcha) {
        this.captcha = captcha;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonYppCaptcha)) {
            return false;
        }
        return id != null && id.equals(((CommonYppCaptcha) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "CommonYppCaptcha{" +
            "id=" + getId() +
            ", userType='" + getUserType() + "'" +
            ", userName='" + getUserName() + "'" +
            ", captcha='" + getCaptcha() + "'" +
            "}";
    }
}
