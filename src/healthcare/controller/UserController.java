/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.User;

/*
 * Author: Benoydas Omanadas
 */

public class UserController {

    private User currentUser;

    public boolean login(User user, String password) {
        if (user.login(password)) {
            currentUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        if (currentUser != null) {
            currentUser.logout();
            currentUser = null;
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
