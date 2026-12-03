package com.permanent.qr.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.util.HtmlUtils;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

@Controller
public class HomeController {
    @Value("${app.admin.email:}")
    private String adminEmail;

    @GetMapping("/")
    @ResponseBody
    public String home(@AuthenticationPrincipal OidcUser user) {
        if (user == null) return adminSignIn();
        if (adminEmail == null || !adminEmail.equalsIgnoreCase(user.getEmail())) {
            return "<!doctype html><html><body><h1>Access not permitted</h1><p>This Google account is not configured as the administrator.</p><a href='/logout'>Sign out</a></body></html>";
        }
        return """
                <!doctype html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Le Curry Royal | Menu QR</title>
                <style>body{font-family:Arial,sans-serif;background:#f7f5ef;margin:0;color:#382014}.card{max-width:620px;margin:6vh auto;background:#fff;padding:36px;border-radius:18px;box-shadow:0 8px 35px #0001}a{display:inline-block;background:#772215;color:white;padding:13px 22px;border-radius:8px;text-decoration:none}.note{color:#66564e;line-height:1.6}</style></head>
                <body><div class="card"><h1>Le Curry Royal</h1><h2>Menu QR is ready</h2><p>Signed in as %s</p><p>The current menu opens directly at <a href="/menu.pdf">Open menu PDF</a>.</p>
                <p><a href="/api/qr/menu.png?download">Download the customer QR code</a></p><p class="note">To change the menu, replace <code>src/main/resources/static/menu/le-curry-royal-menu.pdf</code> and rebuild/redeploy this app. The QR destination stays the same.</p>
                <p><a href="/logout">Sign out</a></p></div></body></html>
                """.formatted(HtmlUtils.htmlEscape(user.getEmail()));
    }

    private String adminSignIn() {
        return """
                <!doctype html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Le Curry Royal | Menu Admin</title>
                <style>body{font-family:Arial,sans-serif;background:#f7f5ef;margin:0;color:#382014}.card{max-width:560px;margin:12vh auto;background:white;padding:38px;border-radius:20px;box-shadow:0 8px 35px #0001;text-align:center}a{display:inline-block;background:#772215;color:white;padding:13px 22px;border-radius:9px;text-decoration:none}</style></head>
                <body><div class="card"><h1>Le Curry Royal</h1><h2>Menu QR administration</h2><p>Sign in as the restaurant administrator to download the customer QR code.</p><a href="/oauth2/authorization/google">Sign in with Google</a></div></body></html>
                """;
    }
}
