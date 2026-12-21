#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.media.audio
# jclass PCClipWavPlayer extends BasicPlayer implements LineListener
# jfield PCClipWavPlayer logUtil audioInputStream clip
global PCClipWavPlayer__sinit = 0:i64
# jsig PCClipWavPlayer__clinit -> i64
fn PCClipWavPlayer__clinit ()
    returning i64
    if ((deref PCClipWavPlayer__sinit) != 0:i64)
        return 0:i64
    PCClipWavPlayer__sinit = 1:i64
    (BasicPlayer__clinit)
    return 0:i64
# jsig PCClipWavPlayer__initFields i64 -> i64
fn PCClipWavPlayer__initFields (this)
    returning i64
    let this = (jI this)
    (PCClipWavPlayer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__init_1 i64 i64 -> i64
fn PCClipWavPlayer__init_1 (this p_inputStream)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    local l_inputStream : i64 = p_inputStream
    (BasicPlayer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__initFields this)
    local l_audioInputStream : i64 = (AudioInputStream__new_3 (ByteArrayInputStream__new_1 (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0))) (NullAudioFormat__sget_NULL_AUDIO_FORMAT) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_clip : i64 = (NullClip__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        l_audioInputStream = (AudioSystem__s_getAudioInputStream_1__hO__xInputStream (deref l_inputStream))
        if ((deref jexc) != 0:i64)
            break;
        l_clip = (jm_create_1__hO__xAudioInputStream this (deref l_audioInputStream))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_clip) == 0:i64)))
            (jm_put_4__hSOSO (PCClipWavPlayer__uget_logUtil this) (jr_str "Clip was null") this (jgetf_CONSTRUCTOR (PCClipWavPlayer__uget_commonStrings this)) (Exception__new_0))
            if ((deref jexc) != 0:i64)
                break;
            (jthrow (RuntimeException__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PCClipWavPlayer__uget_logUtil this) (jgetf_EXCEPTION (PCClipWavPlayer__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (PCClipWavPlayer__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__uset_audioInputStream this (deref l_audioInputStream))
    (PCClipWavPlayer__uset_clip this (deref l_clip))
    return 0:i64
# jsig PCClipWavPlayer__new_1 i64 -> i64
fn PCClipWavPlayer__new_1 (p_inputStream)
    returning i64
    let p_inputStream = (jI p_inputStream)
    (PCClipWavPlayer__clinit)
    local this : i64 = (jnew (deref jcid_PCClipWavPlayer) (deref jsize_PCClipWavPlayer))
    (PCClipWavPlayer__init_1 (deref this) p_inputStream)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PCClipWavPlayer__m_close_0 i64 -> i64
fn PCClipWavPlayer__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_runTask_1__hO__xARunnable (MusicThreadPool__s_getInstance_0) (PCClipWavPlayer_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_close2_0 i64 -> i64
fn PCClipWavPlayer__m_close2_0 (this)
    returning i64
    let this = (jI this)
    (jm_drain_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_flush_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_getContentType_0 i64 -> i64
fn PCClipWavPlayer__m_getContentType_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig PCClipWavPlayer__m_start_0 i64 -> i64
fn PCClipWavPlayer__m_start_0 (this)
    returning i64
    let this = (jI this)
    (jm_runTask_1__hO__xARunnable (MusicThreadPool__s_getInstance_0) (PCClipWavPlayer_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_start2_0 i64 -> i64
fn PCClipWavPlayer__m_start2_0 (this)
    returning i64
    let this = (jI this)
    (jm_setFramePosition_1__hI (PCClipWavPlayer__uget_clip this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_loop_1__hI (PCClipWavPlayer__uget_clip this) (jm_getLoopCount_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlayer__m_start_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_create_1__pO__xAudioInputStream i64 i64 -> i64
fn PCClipWavPlayer__m_create_1__pO__xAudioInputStream (this p_audioInputStream)
    returning i64
    let this = (jI this)
    let p_audioInputStream = (jI p_audioInputStream)
    local l_audioInputStream : i64 = p_audioInputStream
    local l_clip : i64 = (AudioSystem__s_getClip_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addLineListener_1__hO (deref l_clip) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_open_1__hO__xAudioInputStream (deref l_clip) (deref l_audioInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_clip)
# jsig PCClipWavPlayer__m_stop_0 i64 -> i64
fn PCClipWavPlayer__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (jm_runTask_1__hO__xARunnable (MusicThreadPool__s_getInstance_0) (PCClipWavPlayer_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_stop2_0 i64 -> i64
fn PCClipWavPlayer__m_stop2_0 (this)
    returning i64
    let this = (jI this)
    (jm_stop_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlayer__m_stop_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_getControl_1__pS i64 i64 -> i64
fn PCClipWavPlayer__m_getControl_1__pS (this p_controlType)
    returning i64
    let this = (jI this)
    let p_controlType = (jI p_controlType)
    local l_controlType : i64 = p_controlType
    return (NullControl__new_0)
# jsig PCClipWavPlayer__m_getControls_0 i64 -> i64
fn PCClipWavPlayer__m_getControls_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newArray 0:i64)
# jsig PCClipWavPlayer__m_setVolume_2__pII i64 i64 i64 -> i64
fn PCClipWavPlayer__m_setVolume_2__pII (this p_leftVolume p_rightVolume)
    returning i64
    let this = (jI this)
    let p_leftVolume = (jI p_leftVolume)
    let p_rightVolume = (jI p_rightVolume)
    local l_leftVolume : i64 = p_leftVolume
    local l_rightVolume : i64 = p_rightVolume
    (jm_setVolumeF_1__hD this (jd2f (jd ((jf (jd2f (jl2d (deref l_leftVolume)))) / (jf (jd 100.0:f64))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_getVolume_0 i64 -> i64
fn PCClipWavPlayer__m_getVolume_0 (this)
    returning i64
    let this = (jI this)
    local l_masterGainFloatControl : i64 = (jm_getControl_1__hU (PCClipWavPlayer__uget_clip this) (jgetf_MASTER_GAIN (FloatControl__sget_Type)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jd2f (Math__s_pow_2 (jd 10.0:f64) (jl2d (jd2f (jd ((jf (jm_getValue_0 (deref l_masterGainFloatControl))) / (jf (jd 20.0:f64))))))))
# jsig PCClipWavPlayer__m_setVolumeF_1__pD i64 i64 -> i64
fn PCClipWavPlayer__m_setVolumeF_1__pD (this p_volume)
    returning i64
    let this = (jI this)
    let p_volume = (jI p_volume)
    local l_volume : i64 = p_volume
    if (jt (jb ((jt (jb ((jf (deref l_volume)) < (jf (jd 0.0:f64))))) or (jt (jb ((jf (deref l_volume)) > (jf (jd 1.0:f64))))))))
        (jthrow (IllegalArgumentException__new_1 (jr_concat (jr_str "Volume: ") (jr_strOfFloat (deref l_volume)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_masterGainFloatControl : i64 = (jm_getControl_1__hU (PCClipWavPlayer__uget_clip this) (jgetf_MASTER_GAIN (FloatControl__sget_Type)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hD (deref l_masterGainFloatControl) (jd2f (jd ((jf (jd 20.0:f64)) * (jf (jd2f (Math__s_log10_1 (deref l_volume))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_getDuration_0 i64 -> i64
fn PCClipWavPlayer__m_getDuration_0 (this)
    returning i64
    let this = (jI this)
    return (jldiv (jm_getMicrosecondLength_0 (PCClipWavPlayer__uget_clip this)) 1000:i64)
# jsig PCClipWavPlayer__m_update_1__pO__xLineEvent i64 i64 -> i64
fn PCClipWavPlayer__m_update_1__pO__xLineEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    if (jt (jm_equals_1__hU (jm_getType_0 (deref l_event)) (jgetf_STOP (LineEvent__sget_Type))))
        local l_size : i64 = (jm_size_0 (PCClipWavPlayer__uget_listenersList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N85747 : bool = true
        loop ()
            if (not (deref jfirst_N85747))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N85747 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_listener : i64 = (jm_get_1__hI (PCClipWavPlayer__uget_listenersList this) (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
            (jm_playerUpdate_3__hOSN (deref l_listener) this (PlayerListener__sget_END_OF_MEDIA) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass PCClipWavPlayer_1 extends ARunnable
# jfield PCClipWavPlayer_1 jouter
# jouter PCClipWavPlayer_1 PCClipWavPlayer
# jsig PCClipWavPlayer_1__clinit -> i64
fn PCClipWavPlayer_1__clinit ()
    returning i64
    return 0:i64
# jsig PCClipWavPlayer_1__initFields i64 -> i64
fn PCClipWavPlayer_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PCClipWavPlayer_1__new_1 i64 -> i64
fn PCClipWavPlayer_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_PCClipWavPlayer_1) (deref jsize_PCClipWavPlayer_1))
    (PCClipWavPlayer_1__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PCClipWavPlayer_1__m_run_0 i64 -> i64
fn PCClipWavPlayer_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (PCClipWavPlayer_1__u_close2_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (PCClipWavPlayer_1__uget_commonStrings this)) this (jgetf_PROCESS (PCClipWavPlayer_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass PCClipWavPlayer_2 extends ARunnable
# jfield PCClipWavPlayer_2 jouter
# jouter PCClipWavPlayer_2 PCClipWavPlayer
# jsig PCClipWavPlayer_2__clinit -> i64
fn PCClipWavPlayer_2__clinit ()
    returning i64
    return 0:i64
# jsig PCClipWavPlayer_2__initFields i64 -> i64
fn PCClipWavPlayer_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PCClipWavPlayer_2__new_1 i64 -> i64
fn PCClipWavPlayer_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_PCClipWavPlayer_2) (deref jsize_PCClipWavPlayer_2))
    (PCClipWavPlayer_2__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PCClipWavPlayer_2__m_run_0 i64 -> i64
fn PCClipWavPlayer_2__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (PCClipWavPlayer_2__u_start2_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (PCClipWavPlayer_2__uget_commonStrings this)) this (jgetf_PROCESS (PCClipWavPlayer_2__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass PCClipWavPlayer_3 extends ARunnable
# jfield PCClipWavPlayer_3 jouter
# jouter PCClipWavPlayer_3 PCClipWavPlayer
# jsig PCClipWavPlayer_3__clinit -> i64
fn PCClipWavPlayer_3__clinit ()
    returning i64
    return 0:i64
# jsig PCClipWavPlayer_3__initFields i64 -> i64
fn PCClipWavPlayer_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PCClipWavPlayer_3__new_1 i64 -> i64
fn PCClipWavPlayer_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_PCClipWavPlayer_3) (deref jsize_PCClipWavPlayer_3))
    (PCClipWavPlayer_3__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PCClipWavPlayer_3__m_run_0 i64 -> i64
fn PCClipWavPlayer_3__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (PCClipWavPlayer_3__u_stop2_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (PCClipWavPlayer_3__uget_commonStrings this)) this (jgetf_PROCESS (PCClipWavPlayer_3__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

