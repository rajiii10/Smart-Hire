package com.Project.Smart.Hire.entity;

import jakarta.persistence.*;

@Entity
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int RoleId;

    private String RoleName;

    public int getRoleId() {
        return RoleId;
    }

    public String getRoleName() {
        return RoleName;
    }

    public void setRoleName(String roleName) {
        RoleName = roleName;
    }

    public void setRoleId(int roleId) {
        RoleId = roleId;
    }
}