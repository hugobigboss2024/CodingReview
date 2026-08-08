<html><head>
        <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
        <title>1000212843.mp4</title>
        <link rel="prefetch" href="https://vid30s.com/embed.php?bucket=vidoycdn&amp;id=f2ejfk8ojqqq">
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.5.1/jquery.min.js" integrity="sha512-bLT0Qm9VnAYZDflyKcBaQ2gg0hSYNQrJ8RilYldYQ1FxQYoCLtUjuuRuZo+fjqhx/qtq/1itJ0C2ejDxltZVFg==" crossorigin="anonymous"></script>

        <style>
            html, body {
                margin: 0;
                padding: 0;
                width: 100%;
                height: 100%;
                background: #000;
                overflow: hidden;
            }

            .video-content,
            #player {
                width: 100%;
                height: 100%;
            }

            .vv-player {
                width: 100%;
                height: 100%;
                border: 0;
                display: block;
            }

            .video-link {
                display: block;
                width: 100%;
                height: 100%;
                overflow: hidden;
                position: relative;
                background-color: #000;
                cursor: pointer;
            }

            .video-link .thumbnail {
                width: 100vw;
                height: 100vh;
                object-fit: contain;
                object-position: center;
                display: block;
            }

            .video-link::after {
                content: "";
                position: absolute;
                top: 50%;
                left: 50%;
                border-radius: 50%;
                transform: translate(-50%, -50%);
                background: #fe6081;
                width: 48px;
                height: 48px;
                background-image: url(data:image/svg+xml;base64,PHN2ZyAgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiAgd2lkdGg9IjI0IiAgaGVpZ2h0PSIyNCIgIHZpZXdCb3g9IjAgMCAyNCAyNCIgIGZpbGw9IiNmZmYiICBjbGFzcz0iaWNvbiBpY29uLXRhYmxlciBpY29ucy10YWJsZXItZmlsbGVkIGljb24tdGFibGVyLXBsYXllci1wbGF5Ij48cGF0aCBzdHJva2U9Im5vbmUiIGQ9Ik0wIDBoMjR2MjRIMHoiIGZpbGw9Im5vbmUiLz48cGF0aCBkPSJNNiA0djE2YTEgMSAwIDAgMCAxLjUyNCAuODUybDEzIC04YTEgMSAwIDAgMCAwIC0xLjcwNGwtMTMgLThhMSAxIDAgMCAwIC0xLjUyNCAuODUyeiIgLz48L3N2Zz4=);
                background-position: center;
                background-repeat: no-repeat;
                background-size: 24px;
                filter: drop-shadow(0 0 10px rgba(0, 0, 0, .4));
            }
        </style>

        <link rel="icon" type="image/png" sizes="32x32" href="/assets/favicon-32x32.webp">
    </head>

    <body id="videq">
        <script type="text/javascript">
            var _0x4fca91=function(a,b){return "placeholder_anti_debug"}; 
        </script>

        <div class="video-content" id="vv-player">
            <div id="player">
                <div class="video-link">
                    <img class="thumbnail" src="https://i.vid30s.com/image/52dtlG8qHb.jpg" alt="Video thumbnail">
                </div>
            </div>
        </div>

        <script>
        (function () {
            const videoId    = "f2ejfk8ojqqq";
            const viewToken  = "eyJpZCI6ImYyZWpmazhvanFxcSIsImlhdCI6MTc4MjE5OTU1MywibiI6IjUwOWE5NjcyYzUzMWY4YmJjNDRiMGU3ZmM4ZmFmNjY5In0.ccac95c2333a9784c8d37be902c98850fa61eadda4c103f766123f961a2170e2";
            const playerPath = "https://vid30s.com/embed.php?bucket=vidoycdn\u0026id=f2ejfk8ojqqq";
            const timer      = 22e3;

            let trackingStarted = false;

            const fpPromise = import("https://openfpcdn.io/fingerprintjs/v3")
                .then(function (mod) {
                    return mod.load();
                })
                .catch(function () {
                    return null;
                });

            async function detectAdBlock() {
                try {
                    await fetch("https://pagead2.googlesyndication.com/pagead/js/adsbygoogle.js", {
                        method: "HEAD",
                        mode: "no-cors",
                        cache: "no-store"
                    });

                    return false;
                } catch (e) {
                    return true;
                }
            }

            async function sendAclck() {
                let fp = "";
                let bot = "0";

                try {
                    const fpAgent = await fpPromise;

                    if (fpAgent) {
                        const result = await fpAgent.get();
                        fp = result.visitorId || "";
                        bot = result.bot ? "1" : "0";
                    }
                } catch (e) {}

                const params = new URLSearchParams();

                params.set("id", videoId);
                params.set("vt", viewToken);
                params.set("fp", fp);
                params.set("bot", bot);
                params.set("mobile", /Android|iPhone|iPad|iPod/i.test(navigator.userAgent) ? "1" : "0");
                params.set("touch", ("ontouchstart" in window) ? "1" : "0");
                params.set("screen", window.screen ? (screen.width + "x" + screen.height) : "");
                params.set("tz", Intl.DateTimeFormat().resolvedOptions().timeZone || "");
                params.set("lang", navigator.language || "");

                try {
                    await fetch("/aclck", {
                        method: "POST",
                        credentials: "same-origin",
                        keepalive: true,
                        headers: {
                            "Content-Type": "application/x-www-form-urlencoded;charset=UTF-8",
                            "X-Requested-With": "XMLHttpRequest"
                        },
                        body: params.toString()
                    });
                } catch (e) {
                    console.warn("ACLCK failed", e);
                }
            }

            async function initPlayerClick() {
                const adBlocked = await detectAdBlock();

                $(".video-link").one("click", function () {
                    const player = $("#player");

                    if (adBlocked) {
                        player.html(
                            '<iframe class="vv-player" src="' + playerPath + '" frameborder="0" allowfullscreen="no"></iframe>'
                        );
                    } else {
                        player.html(
                            '<iframe class="vv-player" src="' + playerPath + '" frameborder="0" allowfullscreen></iframe>'
                        );
                    }

                    if (trackingStarted) {
                        return;
                    }

                    trackingStarted = true;

                    if (videoId && videoId !== "0" && videoId !== "null") {
                        setTimeout(sendAclck, 22000);
                    }
                });
            }

            initPlayerClick();
        })();
        </script>
    <script defer="" src="https://static.cloudflareinsights.com/beacon.min.js/v833ccba57c9e4d2798f2e76cebdd09a11778172276447" integrity="sha512-57MDmcccJXYtNnH+ZiBwzC4jb2rvgVCEokYN+L/nLlmO8rfYT/gIpW2A569iJ/3b+0UEasghjuZH/ma3wIs/EQ==" data-cf-beacon="{&quot;version&quot;:&quot;2024.11.0&quot;,&quot;token&quot;:&quot;61a62ba7262b4771b52c33f2255ef9c2&quot;,&quot;r&quot;:1,&quot;server_timing&quot;:{&quot;name&quot;:{&quot;cfCacheStatus&quot;:true,&quot;cfEdge&quot;:true,&quot;cfExtPri&quot;:true,&quot;cfL4&quot;:true,&quot;cfOrigin&quot;:true,&quot;cfSpeedBrain&quot;:true},&quot;location_startswith&quot;:null}}" crossorigin="anonymous"></script>

<div id="aix-action-loading-host"><template shadowrootmode="closed"><style>
        .action-loading-overlay {
            position: fixed;
            top: 20px;
            left: 50%;
            transform: translateX(-50%);
            z-index: 2147483647;
            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
        }

        .loading-container {
            background: #487c54;
            color: white;
            padding: 12px 24px;
            border-radius: 50px;
            box-shadow: 0 4px 20px rgba(144, 169, 148, 0.4);
            font-size: 14px;
            min-width: 100px;
        }

        .loading-content {
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 10px;
        }

        .loading-spinner {
            width: 16px;
            height: 16px;
            border: 2px solid rgba(255, 255, 255, 0.3);
            border-top: 2px solid #ffffff;
            border-radius: 50%;
            animation: spin 0.8s linear infinite;
            flex-shrink: 0;
        }

        .loading-text {
            white-space: nowrap;
            font-weight: 500;
            letter-spacing: 0.5px;
        }

        @keyframes spin {
            0% { transform: rotate(0deg); }
            100% { transform: rotate(360deg); }
        }

        /* Transition 动画：从顶部往下滑出 */
        .loading-enter-active,
        .loading-leave-active {
            transition: all 0.35s cubic-bezier(0.4, 0, 0.2, 1);
        }

        .loading-enter-from {
            opacity: 0;
            transform: translateX(-50%) translateY(-30px);
        }

        .loading-leave-to {
            opacity: 0;
            transform: translateX(-50%) translateY(-30px);
        }

        .loading-enter-to,
        .loading-leave-from {
            opacity: 1;
            transform: translateX(-50%) translateY(0);
        }
    </style><div data-v-app=""><!----></div></template></div><script src="chrome-extension://ibdfeimkglcmdejppabkaidpippniiob/content/windowDataMessage.js"></script><div id="aix-drop-panel">
    <a id="aix-drop-panel-close-btn">×</a>
        <div id="aix-drop-panel-inner">
            <div class="aix-content">
                <svg class="aix-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="5892"><path d="M494.933333 782.933333c2.133333 2.133333 4.266667 4.266667 8.533334 6.4h8.533333c6.4 0 10.666667-2.133333 14.933333-6.4l2.133334-2.133333 275.2-275.2c8.533333-8.533333 8.533333-21.333333 0-29.866667-8.533333-8.533333-21.333333-8.533333-29.866667 0L533.333333 716.8V128c0-12.8-8.533333-21.333333-21.333333-21.333333s-21.333333 8.533333-21.333333 21.333333v588.8L249.6 475.733333c-8.533333-8.533333-21.333333-8.533333-29.866667 0-8.533333 8.533333-8.533333 21.333333 0 29.866667l275.2 277.333333zM853.333333 874.666667H172.8c-12.8 0-21.333333 8.533333-21.333333 21.333333s8.533333 21.333333 21.333333 21.333333H853.333333c12.8 0 21.333333-8.533333 21.333334-21.333333s-10.666667-21.333333-21.333334-21.333333z" p-id="5893"></path></svg>
                <div class="aix-title">拖拽到此處完成下載</div>
                <div class="aix-desc">圖片將完成下載</div>
            </div>
            <div id="aix-supported-by">AIX智能下載器</div>
        </div>
    </div></body></html>