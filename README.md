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

Enter your application ID, a user ID, and the access token of the user on the sign-in screen.

**Keep sign-in without a token off.** This is the default (**Settings > Application > Security > Access token permission > Deny login**). The sample signs in with a user ID and an access token. Choose one method to create two users, `live-host` and `live-viewer`, in the same test application.

- **With the dashboard**: open your test application in the [Sendbird Dashboard](https://dashboard.sendbird.com), go to **Users**, create both users, and issue a separate access token for each.
- **With the [Sendbird CLI](https://tools.docs.sendbird.com/readme/quickstart)** 0.7.0 or later: sign in, and then find the ID of your organization and of your test application. The email address of your Sendbird account must be verified. The CLI requires Node.js 22.23.4+ (22.x) or 24.22.1+ (24.x).

```bash
npm install -g @sendbird/cli@latest

sendbird login
sendbird org list
sendbird app list
```

Replace `YOUR_ORG_ID` and `YOUR_APP_ID` with the IDs of your organization and test application. Run one command per missing user. Each `--secret-output` path must point to a new file. Copy the `access_token` from each private file to the matching device and delete the files after testing.

```bash
sendbird chat user create --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --user-id live-host --nickname live-host --issue-access-token true --secret-output ~/sendbird-live-host.json --yes
sendbird chat user create --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --user-id live-viewer --nickname live-viewer --issue-access-token true --secret-output ~/sendbird-live-viewer.json --yes
```

Sign in as `live-host` on one device and `live-viewer` on another using each user’s own token. The sample saves the token on the device and signs in automatically after the app restarts. Signing out deletes it.

**In production, your app must get the token of the signed-in user from your own server**, which issues it with the Platform API, and get a new one when it expires. Never put a Platform API token in your app.

### Try a live event

1. In the video sample, tap **Create**, enter a title, and tap **Create** again. Open the event and choose **Host**. Tap **Enter** on the setup screen, then **Start**. In the audio sample, tap **Go live**, then **Start**. If prompted for permissions, grant them and reopen the event from the list if needed.
2. On the second device, open the same sample, pull down to refresh the list, and tap the event. Check that you can hear the host. For a video event, check the video too.
3. End the event on the host device. Reopen the sample and check that the event list loads without another sign-in.

Before you launch your app, make sure that **Access token permission** is **Deny login**, and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).

--- 

To learn more about Sendbird Live, please visit our [docs page](https://sendbird.com/docs/live/sdk/v1/android/getting-started/start-your-first-live). 
