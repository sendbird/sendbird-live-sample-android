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

For security, signing in without a token is turned off by default in new Sendbird applications. To sign in without an access token, go to **Settings > Application > Security** of your **test application** in the [Sendbird Dashboard](https://dashboard.sendbird.com) and set **Access token permission** to **Read & Write**. Use this setting for testing only. Before you launch your app, set it to **Deny login** and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).

You can also change this setting with the [Sendbird CLI](https://tools.docs.sendbird.com/readme/quickstart) 0.7.0 or later, which requires Node.js 22.23.4+ (22.x) or 24.22.1+ (24.x). `sendbird setup` signs you in and lets you select an organization and an application. Select your **test application** and save it as the default, because the next command changes the selected application:

```bash
npm install -g @sendbird/cli@latest
sendbird setup
sendbird app auth-policy set --guest-user-policy 0 --yes
```

To turn this setting off again, run the last command with `--guest-user-policy 2`.

--- 

To learn more about Sendbird Live, please visit our [docs page](https://sendbird.com/docs/live/sdk/v1/android/getting-started/start-your-first-live). 
