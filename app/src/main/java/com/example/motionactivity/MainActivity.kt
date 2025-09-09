package com.example.motionactivity

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.nuwarobotics.service.IClientId
import com.nuwarobotics.service.agent.NuwaRobotAPI
import com.nuwarobotics.service.agent.RobotEventCallback

class MainActivity : AppCompatActivity() {

    private lateinit var robotApi: NuwaRobotAPI
    private lateinit var clientId: IClientId

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Step 1: 初始化 Nuwa API
        clientId = IClientId(packageName)
        robotApi = NuwaRobotAPI(this, clientId)
        robotApi.registerRobotEventListener(robotEventCallback)

        // Step 2: 在 XML 放一顆按鈕，這裡綁定觸發
        findViewById<Button>(R.id.btn_play).setOnClickListener {
            robotApi.motionPlay("666_PE_Hug", true) // 播放 Hug 動作
        }
    }

    private val robotEventCallback = object : RobotEventCallback() {
        override fun onStartOfMotionPlay(s: String?) {
            println("動作開始: $s")
        }

        override fun onStopOfMotionPlay(s: String?) {
            println("動作停止: $s")
        }

        override fun onCompleteOfMotionPlay(s: String?) {
            println("動作完成: $s")
            robotApi.hideWindow(true)
        }

        override fun onPlayBackOfMotionPlay(s: String?) {
            println("播放中: $s")
        }

        override fun onErrorOfMotionPlay(i: Int) {
            println("播放錯誤，代碼: $i")
            robotApi.hideWindow(true)
        }
    }

    override fun onStop() {
        super.onStop()
        robotApi.release()
    }
}
