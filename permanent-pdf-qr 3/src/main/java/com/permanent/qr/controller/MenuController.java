package com.permanent.qr.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuController {
    @GetMapping("/menu.pdf")
    public org.springframework.web.servlet.view.RedirectView menu() {
        return new org.springframework.web.servlet.view.RedirectView(
                "https://drive.google.com/file/d/1xGM8rlSC3tY7l1GmsnkvJKdW3vGUlH6C/preview");
    }

    @GetMapping(value = "/welcome", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> welcome() {
        String page = """
                <!doctype html><html lang="fr"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><meta name="theme-color" content="#d99122"><title>Bienvenue chez Le Curry Royal</title>
                <style>
                :root{--gold:#e69a25;--gold-light:#f6c25e;--wine:#741e17;--ink:#24130d;--cream:#fff7e7}*{box-sizing:border-box}html,body{margin:0;min-height:100%;font-family:Georgia,'Times New Roman',serif}body{min-height:100svh;color:var(--ink);background:radial-gradient(ellipse at 50% 4%,#ffd779 0,#ec9f27 48%,#ce7618 100%);display:grid;place-items:center;overflow:hidden;padding:22px}.glow{position:fixed;width:70vmax;height:70vmax;border:1px solid #fff3;border-radius:50%;animation:rotate 30s linear infinite;pointer-events:none}.glow:before,.glow:after{content:'';position:absolute;inset:6%;border:1px solid #7a20131c;border-radius:50%}.glow:after{inset:14%}.card{position:relative;z-index:1;width:min(760px,100%);padding:clamp(28px,7vw,66px) clamp(22px,6vw,58px);text-align:center;background:#fff8e8d9;border:1px solid #fff9;border-radius:4px;box-shadow:0 24px 90px #57240d45;animation:arrive 1.1s cubic-bezier(.16,1,.3,1) both}.ornament{display:flex;align-items:center;justify-content:center;gap:12px;color:var(--wine);margin:0 auto 18px;max-width:480px}.ornament i{height:1px;background:linear-gradient(90deg,transparent,var(--wine));flex:1}.ornament i:last-child{transform:scaleX(-1)}.ornament b{width:13px;height:13px;background:var(--wine);transform:rotate(45deg);animation:twinkle 2.8s ease-in-out infinite}.eyebrow{font:600 11px/1.4 Arial,sans-serif;letter-spacing:.3em;text-transform:uppercase;color:#81341e;animation:fade 1s .25s both}.brand{font-size:clamp(52px,12vw,102px);line-height:.9;letter-spacing:-.06em;margin:14px 0 0;color:#291209;text-shadow:0 2px #fff6;animation:fade 1s .38s both}.brand small{display:block;font:600 .24em/1.5 Arial,sans-serif;letter-spacing:.28em;text-transform:uppercase;margin-top:15px;color:#67261a}.divider{display:flex;align-items:center;gap:12px;margin:26px auto 20px;max-width:410px;color:var(--wine)}.divider:before,.divider:after{content:'';height:1px;background:linear-gradient(90deg,transparent,#7a2013);flex:1}.divider:after{transform:scaleX(-1)}.divider span{width:18px;height:18px;background:#8d201a;transform:rotate(45deg);box-shadow:0 0 25px #ad35296b}.welcome{font-size:clamp(23px,5vw,34px);margin:0;color:#522015;animation:fade 1s .52s both}.sub{font:14px/1.7 Arial,sans-serif;color:#644538;margin:12px auto 0;animation:fade 1s .65s both}.loader{width:min(210px,70%);height:3px;background:#8a321c2a;border-radius:10px;margin:27px auto 0;overflow:hidden}.loader span{height:100%;display:block;width:40%;background:linear-gradient(90deg,#8b2819,#e65c29);border-radius:inherit;animation:loading 1.65s ease-in-out forwards}.foot{font:10px Arial,sans-serif;letter-spacing:.15em;text-transform:uppercase;color:#83563a;margin-top:13px;animation:fade 1s .75s both}@keyframes slideUp{to{transform:translateY(-110%);opacity:0}}@keyframes arrive{from{opacity:0;transform:translateY(24px) scale(.98);filter:blur(5px)}to{opacity:1;transform:translateY(0) scale(1);filter:blur(0)}}@keyframes fade{from{opacity:0;transform:translateY(8px)}to{opacity:1;transform:none}}@keyframes loading{from{transform:translateX(-110%)}to{transform:translateX(260%)}}@keyframes rotate{to{transform:rotate(360deg)}}@keyframes twinkle{50%{transform:rotate(135deg) scale(.78);opacity:.55}}@media(prefers-reduced-motion:reduce){*,*:before,*:after{animation-duration:.01ms!important;animation-iteration-count:1!important;scroll-behavior:auto!important}}
                </style></head><body><iframe id="menu" title="Menu PDF" style="position:fixed;inset:0;width:100%;height:100%;border:0;background:#fff" src="about:blank"></iframe><div class="glow"></div><main class="card"><div class="ornament"><i></i><b></b><i></i></div><div class="eyebrow">Une expérience royale aux saveurs de l’Inde</div><h1 class="brand">Le Curry Royal<small>Restaurant Indian</small></h1><div class="divider"><span></span></div><p class="welcome">Bienvenue sur notre menu</p><p class="sub">Des saveurs généreuses, préparées avec soin et une touche royale.</p><div class="loader"><span></span></div><div class="foot">Ouverture du menu</div></main><script>setTimeout(()=>{document.getElementById('menu').src='/menu.pdf';document.querySelector('.card').style.animation='slideUp .65s ease-in forwards';document.querySelector('.glow').style.opacity='0';document.body.style.overflow='auto';},1000);</script></body></html>
                """;
        return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(page);
    }
}
