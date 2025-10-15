package com.myAllVideoBrowser.ui.main.player

import com.myAllVideoBrowser.data.repository.PlaybackStateRepository
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock

class VideoPlayerViewModelTest {

    private lateinit var videoPlayerViewModel: VideoPlayerViewModel
    private lateinit var playbackStateRepository: PlaybackStateRepository

    @Before
    fun setup() {
        playbackStateRepository = mock(PlaybackStateRepository::class.java)
        videoPlayerViewModel = VideoPlayerViewModel(playbackStateRepository)
    }

//    @Test
//    fun `test video volume on`() {
//        assertEquals(1.0f, videoPlayerViewModel.getVolume())
//    }
//
//    @Test
//    fun `test video volume off`() {
//        videoPlayerViewModel.isVolumeOn = false
//        assertEquals(0.0f, videoPlayerViewModel.getVolume())
//    }
}
