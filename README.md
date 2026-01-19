# RemoteComposeGenerator

A sample to generate remote-compose based ui in jvm

## How it works

- Add remote-compose dependencies
  - Copy `remote-*.jar` to `./libs`
    - Jars are downloaded from maven originally
    - Downloaded aar files have to be converted to jars
  - Add these dependencies to the build.gradle.kts
- Check `Main.kt` to find out how to generate remote-compose based ui
  - RcSimple: a blue rectangle with clickable text
  ![](demo/simple.png)
  - RcClock: an analog clock
  ![](demo/clock.png)
  - RcCounter: a counter with buttons for increment and decrement
  ![](demo/counter.png)
  - RcAnimation: gravity-based animation of balls
  ![](demo/ball.png)

## Verify on device

- Install the `demo/demo.apk` to your Android device
- Open the application after installation
- Push the generated binary to your device
  - The generated binaries are located in `./out`
  - Enable USB debugging on your Android device
  - Push one of the binaries to your device, e.g. `clock.bin` for `RcClock`
    - `adb push out/clock.bin /sdcard/Android/data/io.github.ole.cdui/files/test.bin`
- Click the `Present` button to show the demo
  - Click `Clear` to remove the content