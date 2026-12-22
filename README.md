# [Sendbird Live](https://sendbird.com/docs/live) Sample for Android

[![Platform](https://img.shields.io/badge/platform-android-orange.svg)](https://github.com/sendbird/sendbird-live-sample-audio-android)
[![Language](https://img.shields.io/badge/language-kotlin-orange.svg)](https://github.com/sendbird/sendbird-live-sample-audio-android)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

This repository provides a working sample of Live Event Streaming using Sendbird Live SDK.

In this repository, you can find implementation guide for `VIDEO` and `AUDIO_ONLY` live event types.

### Video Live
To see the video live event sample, open the `live-video-sample` project. 

### Audio Live
To see the audio-only live event sample, open the `live-audio-sample` project. 

### Run with your own Sendbird application

Enter your application ID and a user ID on the sign-in screen. If the user has an access token, enter it too.

**This setting is off by default. Turn it on only to run this sample without an access token.** If you enter an access token on the sign-in screen, you don't need to change it.

| Setting | Default | For this sample |
|---|---|---|
| Sign in without a token | Off (**Deny login**) | On (**Read & Write**) |

Use a test application only. Never turn this on in a production application.

- **With the dashboard**: go to **Settings > Application > Security** of your test application in the [Sendbird Dashboard](https://dashboard.sendbird.com), set **Access token permission** to **Read & Write**, and save.
- **With the [Sendbird CLI](https://tools.docs.sendbird.com/readme/quickstart)** 0.7.0 or later: sign in, and then find the ID of your organization and of your test application. The email address of your Sendbird account must be verified. The CLI requires Node.js 22.23.4+ (22.x) or 24.22.1+ (24.x).

```bash
npm install -g @sendbird/cli@latest

sendbird login
sendbird org list
sendbird app list
```

Replace `YOUR_ORG_ID` and `YOUR_APP_ID` in the next commands. Make sure that `YOUR_APP_ID` is the ID of a test application, not a production application:

```bash
# Allow sign-in without a token (0: allow, 1: read only, 2: deny, the default)
sendbird app auth-policy set --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --guest-user-policy 0 --yes
```

When you finish testing, turn it off again on the same dashboard page or with the CLI:

```bash
sendbird app auth-policy set --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --guest-user-policy 2 --yes
```

Before you launch your app, set **Access token permission** to **Deny login** and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).

--- 

To learn more about Sendbird Live, please visit our [docs page](https://sendbird.com/docs/live/sdk/v1/android/getting-started/start-your-first-live). 
