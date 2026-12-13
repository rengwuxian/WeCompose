# WeCompose（Workshop 版）

在线课程 [【扔物线】Jetpack Compose：从上手到进阶再到高手](https://rengwuxian.com/jc/) 中第一章《三小时用 Compose 写个聊天界面》的配套代码。

你现在看的是 `workshop` 分支：DevFest 26 深圳 Workshop「一句话让 App 适配折叠屏和平板」用的起点。它只适配了手机，到了折叠屏和平板上就是把手机界面拉宽。

![](./images/WeCompose.gif)

## 会前在家做完

到了现场只改代码、不下载东西。下面几步请在家里做完：

1. 装好 Android Studio（版本要求见报名群通知）和 git。
2. 拉代码，**一定要带上 `-b workshop`**（不带的话拉到的是 `main`，那是已经适配完的版本）：

   ```bash
   git clone -b workshop https://github.com/rengwuxian/WeCompose.git
   ```

   GitHub 连不上、或者没装 git 的话，下载压缩包也行：<https://rengwuxian.com/devfest26>，解压后用 Android Studio 打开。

3. 用 Android Studio 打开，**完整编译、运行一次**。第一次会下载不少依赖，要等一会儿。
4. 建一个折叠屏模拟器（比如 Pixel 9 Pro Fold）。电脑内存只有 8G 的话可以不建，到时候用 Compose 预览看不同尺寸。
5. 确认你平时用的 AI 工具在这台电脑上能正常用。

## AI 用的 skill 已经放在仓库里了

Google 官方的 adaptive skill 已经装在仓库里，不用另外装：

- `.claude/skills/adaptive/`：给 Claude Code
- `.agents/skills/adaptive/`：给 agy（Antigravity CLI）等认这个目录的工具

两份内容一样，都是 `android/skills` 仓库 2026-12-08 的版本。

⚠️ 如果你以前用 `android skills add adaptive` 在电脑上全局装过这个 skill，AI 工具可能会优先用全局那份（可能是旧版）。会前先更新一下：

```bash
android skills update adaptive
```

如果你的 AI 工具看不到这个 skill，就在第一句话里直接告诉它去读：

```
先读 .agents/skills/adaptive/SKILL.md，然后照着它把这个 App 适配折叠屏和平板。
```

## 分支

- `workshop`：Workshop 的起点，就是你现在看的这个。
- `main`：照着课程一节一节手动适配完的版本。Workshop 结束后，可以拿它跟 AI 改出来的版本对比一下。
