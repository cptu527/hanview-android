# 모아 / Moa Planner 1.1
Standalone app in the moa-planner branch, with an interactive Android home widget and optional token-authenticated Google Sheets synchronization.
- The app preserves local data and exports JSON backups. A separate package id from Hanview.
- Sync: open the private Sheets data file, Extensions > Apps Script; copy sync/Code.gs, run setupMoa once and authorize, then deploy as a Web app (execute as owner, access anyone). The endpoint rejects requests without the long random secret from the execution log; the sheet must remain private. Enter the deployment /exec URL and secret in Moa settings. Never share the key. Rotate it using rotateMoaKey if exposed.
- The app syncs on foreground/resume, after edits and every 20 seconds while active. Widget changes save locally immediately and upload on next app opening.
- The debug signing key is cached for subsequent builds but not guaranteed long term; back up before updating from 1.0.0.
