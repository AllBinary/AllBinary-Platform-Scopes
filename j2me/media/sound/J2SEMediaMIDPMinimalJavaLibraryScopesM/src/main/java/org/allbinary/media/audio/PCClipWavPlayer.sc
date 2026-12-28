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
# jclass PCClipWavPlayer extends BasicPlayer implements LineListener RateControl
# jfield PCClipWavPlayer logUtil clip sourceFormat samples rate nextStartMicros request
global PCClipWavPlayer__sinit = 0:i64
global PCClipWavPlayer__sv_NORMAL_RATE = 0:i64
# jsig PCClipWavPlayer__sget_NORMAL_RATE -> i64
fn PCClipWavPlayer__sget_NORMAL_RATE ()
    returning i64
    (PCClipWavPlayer__clinit)
    return (deref PCClipWavPlayer__sv_NORMAL_RATE)
# jsig PCClipWavPlayer__sset_NORMAL_RATE i64 -> i64
fn PCClipWavPlayer__sset_NORMAL_RATE (v)
    returning i64
    let v = (jI v)
    (PCClipWavPlayer__clinit)
    PCClipWavPlayer__sv_NORMAL_RATE = v
    return v
# jsig PCClipWavPlayer__clinit -> i64
fn PCClipWavPlayer__clinit ()
    returning i64
    if ((deref PCClipWavPlayer__sinit) != 0:i64)
        return 0:i64
    PCClipWavPlayer__sinit = 1:i64
    (BasicPlayer__clinit)
    PCClipWavPlayer__sv_NORMAL_RATE = 100000:i64
    return 0:i64
# jsig PCClipWavPlayer__initFields i64 -> i64
fn PCClipWavPlayer__initFields (this)
    returning i64
    let this = (jI this)
    (PCClipWavPlayer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__uset_clip this (NullClip__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__uset_sourceFormat this (NullAudioFormat__sget_NULL_AUDIO_FORMAT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__uset_samples this (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__uset_rate this (PCClipWavPlayer__sget_NORMAL_RATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_getMediaTime_0 i64 -> i64
fn PCClipWavPlayer__m_getMediaTime_0 (this)
    returning i64
    let this = (jI this)
    local l_position : i64 = (jm_getMicrosecondPosition_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_duration : i64 = (jm_getMicrosecondLength_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_offset : i64 = (do (if (jt (jb ((jt (jb ((jm_getLoopCount_0 this) < 0:i64))) and (jt (jb ((deref l_duration) > 0:i64)))))) (jlrem (deref l_position) (deref l_duration))) (else (deref l_position)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Math__s_round_1 (jd ((jf (jd ((jf (jl2d (deref l_offset))) * (jf (jl2d (PCClipWavPlayer__uget_rate this)))))) / (jf (jl2d (PCClipWavPlayer__sget_NORMAL_RATE))))))
# jsig PCClipWavPlayer__m_setMediaTime_1__pL i64 i64 -> i64
fn PCClipWavPlayer__m_setMediaTime_1__pL (this p_micros)
    returning i64
    let this = (jI this)
    let p_micros = (jI p_micros)
    local l_micros : i64 = p_micros
    local l_position : i64 = (jr_lmax 0:i64 (jr_lmin (Math__s_round_1 (jd ((jf (jd ((jf (jl2d (deref l_micros))) * (jf (jl2d (PCClipWavPlayer__sget_NORMAL_RATE)))))) / (jf (jl2d (PCClipWavPlayer__uget_rate this)))))) (jm_getMicrosecondLength_0 (PCClipWavPlayer__uget_clip this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMicrosecondPosition_1__hL (PCClipWavPlayer__uget_clip this) (deref l_position))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isRunning_0 (PCClipWavPlayer__uget_clip this))))
        (PCClipWavPlayer__uset_nextStartMicros this (deref l_position))
        _;
    return (jm_getMediaTime_0 this)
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
    local l_audio : i64 = 0:i64
    loop ()
        l_audio = (AudioSystem__s_getAudioInputStream_1__hO__xInputStream (deref l_inputStream))
        if ((deref jexc) != 0:i64)
            break;
        (PCClipWavPlayer__uset_sourceFormat this (jm_getFormat_0 (deref l_audio)))
        if ((deref jexc) != 0:i64)
            break;
        local l_bytes : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_buffer : i64 = (jr_newArray 8192:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_count : i64 = 0:i64
        loop ()
            if (jt (jb ((do (l_count = (jm_read_1__hA__xbyteA (deref l_audio) (deref l_buffer))) (deref l_count)) != -1:i64)))
                (jm_write_3__hAII__xbyteA_int_int (deref l_bytes) (deref l_buffer) 0:i64 (deref l_count))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (PCClipWavPlayer__uset_samples this (jm_toByteArray_0 (deref l_bytes)))
        if ((deref jexc) != 0:i64)
            break;
        (PCClipWavPlayer__uset_clip this (jm_open_1__hI this (PCClipWavPlayer__sget_NORMAL_RATE)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if ((deref l_audio) != 0:i64)
        local jrsave_N81646 : i64 = (deref jexc)
        jexc = 0:i64
        (jm_close_0 (deref l_audio))
        if ((deref jrsave_N81646) != 0:i64)
            jexc = (deref jrsave_N81646)
            _;
        _;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_failure : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PCClipWavPlayer__uget_logUtil this) (jgetf_EXCEPTION (PCClipWavPlayer__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (PCClipWavPlayer__uget_commonStrings this)) (deref l_failure))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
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
# jsig PCClipWavPlayer__m_open_1__pI i64 i64 -> i64
fn PCClipWavPlayer__m_open_1__pI (this p_newRate)
    returning i64
    let this = (jI this)
    let p_newRate = (jI p_newRate)
    local l_newRate : i64 = p_newRate
    local l_frequency : i64 = (jidiv (ji ((jm_getSampleRate_0 (PCClipWavPlayer__uget_sourceFormat this)) * (deref l_newRate))) (PCClipWavPlayer__sget_NORMAL_RATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_playback : i64 = (AudioFormat__new_7 (jm_getEncoding_0 (PCClipWavPlayer__uget_sourceFormat this)) (deref l_frequency) (jm_getSampleSizeInBits_0 (PCClipWavPlayer__uget_sourceFormat this)) (jm_getChannels_0 (PCClipWavPlayer__uget_sourceFormat this)) (jm_getFrameSize_0 (PCClipWavPlayer__uget_sourceFormat this)) (deref l_frequency) (jm_isBigEndian_0 (PCClipWavPlayer__uget_sourceFormat this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raw : i64 = (AudioInputStream__new_3 (ByteArrayInputStream__new_1 (PCClipWavPlayer__uget_samples this)) (deref l_playback) (jidiv (jr_alen (PCClipWavPlayer__uget_samples this)) (jm_getFrameSize_0 (deref l_playback))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_output : i64 = (do (if (jt (jb ((jt (jb ((jm_getChannels_0 (PCClipWavPlayer__uget_sourceFormat this)) == 1:i64))) and (jt (jb ((jm_getSampleSizeInBits_0 (PCClipWavPlayer__uget_sourceFormat this)) == 16:i64)))))) (AudioFormat__new_7 (jm_getEncoding_0 (PCClipWavPlayer__uget_sourceFormat this)) (jm_getSampleRate_0 (PCClipWavPlayer__uget_sourceFormat this)) 16:i64 2:i64 4:i64 (jm_getFrameRate_0 (PCClipWavPlayer__uget_sourceFormat this)) (jm_isBigEndian_0 (PCClipWavPlayer__uget_sourceFormat this)))) (else (PCClipWavPlayer__uget_sourceFormat this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_opened : i64 = (AudioSystem__s_getClip_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stream : i64 = 0:i64
    loop ()
        l_stream = (do (if (jt (jb ((jt (jb ((deref l_newRate) == (PCClipWavPlayer__sget_NORMAL_RATE)))) and (jt (jb ((deref l_output) == (PCClipWavPlayer__uget_sourceFormat this))))))) (deref l_raw)) (else (AudioSystem__s_getAudioInputStream_2__hOO__xAudioFormat_AudioInputStream (deref l_output) (deref l_raw))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_open_1__hO__xAudioInputStream (deref l_opened) (deref l_stream))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (Boolean__s_getBoolean_1__hS (jr_str "allbinary.test.mute")))
            if (jt (jnot (jm_isControlSupported_1__hU (deref l_opened) (jgetf_MUTE (BooleanControl__sget_Type)))))
                (jthrow (IllegalStateException__new_1 (jr_str "The test requires a mute-capable mixer")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_setValue_1__hZ (jm_getControl_1__hU (deref l_opened) (jgetf_MUTE (BooleanControl__sget_Type))) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_addLineListener_1__hO (deref l_opened) this)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_opened)
    if ((deref l_stream) != 0:i64)
        local jrsave_N82736 : i64 = (deref jexc)
        jexc = 0:i64
        (jm_close_0 (deref l_stream))
        if ((deref jrsave_N82736) != 0:i64)
            jexc = (deref jrsave_N82736)
            _;
        _;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_failure : i64 = (deref jexc)
        jexc = 0:i64
        (jm_close_0 (deref l_opened))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_failure))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_getRate_0 i64 -> i64
fn PCClipWavPlayer__m_getRate_0 (this)
    returning i64
    let this = (jI this)
    return (PCClipWavPlayer__uget_rate this)
# jsig PCClipWavPlayer__m_getMinRate_0 i64 -> i64
fn PCClipWavPlayer__m_getMinRate_0 (this)
    returning i64
    let this = (jI this)
    return (jidiv (PCClipWavPlayer__sget_NORMAL_RATE) 2:i64)
# jsig PCClipWavPlayer__m_getMaxRate_0 i64 -> i64
fn PCClipWavPlayer__m_getMaxRate_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((PCClipWavPlayer__sget_NORMAL_RATE) * 4:i64))
# jsig PCClipWavPlayer__m_setRate_1__pI i64 i64 -> i64
fn PCClipWavPlayer__m_setRate_1__pI (this p_requested)
    returning i64
    let this = (jI this)
    let p_requested = (jI p_requested)
    local l_requested : i64 = p_requested
    local l_next : i64 = (jr_lmin (jm_getMaxRate_0 this) (jr_lmax (jm_getMinRate_0 this) (deref l_requested)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_next) == (PCClipWavPlayer__uget_rate this)))) or (jt (jnot (jm_isOpen_0 (PCClipWavPlayer__uget_clip this)))))))
        return (PCClipWavPlayer__uget_rate this)
    loop ()
        local l_replacement : i64 = (jm_open_1__hI this (deref l_next))
        if ((deref jexc) != 0:i64)
            break;
        local l_previous : i64 = (PCClipWavPlayer__uget_clip this)
        local l_volume : i64 = (jm_getVolume_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_active : i64 = (jm_isRunning_0 (deref l_previous))
        if ((deref jexc) != 0:i64)
            break;
        local l_position : i64 = (jm_getMediaTime_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeLineListener_1__hO (deref l_previous) this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_stop_0 (deref l_previous))
        if ((deref jexc) != 0:i64)
            break;
        (PCClipWavPlayer__uset_clip this (deref l_replacement))
        (PCClipWavPlayer__uset_rate this (deref l_next))
        (jm_close_0 (deref l_previous))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVolumeF_1__hU this (jr_dmin (jd 1.0:f64) (deref l_volume)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setMediaTime_1__hL this (deref l_position))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (deref l_active))
            (PCClipWavPlayer__uset_nextStartMicros this 0:i64)
            (jm_loop_1__hI (deref l_replacement) (jm_clipRepeatCount_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_start_0 (deref l_replacement))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_failure : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PCClipWavPlayer__uget_logUtil this) (jgetf_EXCEPTION (PCClipWavPlayer__uget_commonStrings this)) this (jgetf_PROCESS (PCClipWavPlayer__uget_commonStrings this)) (deref l_failure))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PCClipWavPlayer__uget_rate this)
# jsig PCClipWavPlayer__m_close_0 i64 -> i64
fn PCClipWavPlayer__m_close_0 (this)
    returning i64
    let this = (jI this)
    (PCClipWavPlayer__uset_request this (jladd (PCClipWavPlayer__uget_request this) 1:i64))
    (jm_removeLineListener_1__hO (PCClipWavPlayer__uget_clip this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_stop_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__uset_samples this (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setState_1__hU this (Player__sget_CLOSED))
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
    (jm_setState_1__hU this (Player__sget_STARTED))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_token : i64 = (PCClipWavPlayer__uset_request this (jladd (PCClipWavPlayer__uget_request this) 1:i64))
    (jm_runTask_1__hO__xARunnable (MusicThreadPool__s_getInstance_0) (PCClipWavPlayer_1__new_2 this (deref l_token)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_clipRepeatCount_0 i64 -> i64
fn PCClipWavPlayer__m_clipRepeatCount_0 (this)
    returning i64
    let this = (jI this)
    local l_count : i64 = (jm_getLoopCount_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (do (if (jt (jb ((deref l_count) < 0:i64))) (Clip__sget_LOOP_CONTINUOUSLY)) (else (jr_lmax 0:i64 (ji ((deref l_count) - 1:i64)))))
# jsig PCClipWavPlayer__m_start2_1__pL i64 i64 -> i64
fn PCClipWavPlayer__m_start2_1__pL (this p_token)
    returning i64
    let this = (jI this)
    let p_token = (jI p_token)
    local l_token : i64 = p_token
    if (jt (jb ((jt (jb ((deref l_token) != (PCClipWavPlayer__uget_request this)))) or (jt (jb ((jm_getState_0 this) == (Player__sget_CLOSED)))))))
        return 0:i64
    (jm_setMicrosecondPosition_1__hL (PCClipWavPlayer__uget_clip this) (PCClipWavPlayer__uget_nextStartMicros this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCClipWavPlayer__uset_nextStartMicros this 0:i64)
    (jm_loop_1__hI (PCClipWavPlayer__uget_clip this) (jm_clipRepeatCount_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_0 (PCClipWavPlayer__uget_clip this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlayer__m_start_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PCClipWavPlayer__m_stop_0 i64 -> i64
fn PCClipWavPlayer__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (PCClipWavPlayer__uset_request this (jladd (PCClipWavPlayer__uget_request this) 1:i64))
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
    if (jt (jb ((jt (jm_equals_1__hS (jr_str "RateControl") (deref l_controlType))) or (jt (jm_equals_1__hS (jr_str "javax.microedition.media.control.RateControl") (deref l_controlType))))))
        return this
    return (NullControl__new_0)
# jsig PCClipWavPlayer__m_getControls_0 i64 -> i64
fn PCClipWavPlayer__m_getControls_0 (this)
    returning i64
    let this = (jI this)
    return (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 this) ja1)
# jsig PCClipWavPlayer__m_setVolume_2__pII i64 i64 i64 -> i64
fn PCClipWavPlayer__m_setVolume_2__pII (this p_leftVolume p_rightVolume)
    returning i64
    let this = (jI this)
    let p_leftVolume = (jI p_leftVolume)
    let p_rightVolume = (jI p_rightVolume)
    local l_leftVolume : i64 = p_leftVolume
    local l_rightVolume : i64 = p_rightVolume
    local l_louder : i64 = (jr_lmax (deref l_leftVolume) (deref l_rightVolume))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVolumeF_1__hD this (jd2f (jd ((jf (jd2f (jl2d (deref l_louder)))) / (jf (jd 100.0:f64))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isControlSupported_1__hU (PCClipWavPlayer__uget_clip this) (jgetf_BALANCE (FloatControl__sget_Type))))
        local l_balance : i64 = (jm_getControl_1__hU (PCClipWavPlayer__uget_clip this) (jgetf_BALANCE (FloatControl__sget_Type)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setValue_1__hU (deref l_balance) (do (if (jt (jb ((deref l_louder) == 0:i64))) 0:i64) (else (jd2f (jd ((jf (jd2f (jl2d (ji ((deref l_rightVolume) - (deref l_leftVolume)))))) / (jf (jd2f (jl2d (deref l_louder))))))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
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
    local l_gain : i64 = (do (if (jt (jb ((jf (deref l_volume)) == (jf (jd 0.0:f64))))) (jm_getMinimum_0 (deref l_masterGainFloatControl))) (else (jd2f (jd ((jf (jd 20.0:f64)) * (jf (jd2f (Math__s_log10_1 (deref l_volume)))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hU (deref l_masterGainFloatControl) (jr_lmax (jm_getMinimum_0 (deref l_masterGainFloatControl)) (jr_dmin (deref l_gain) (jl2d (jm_getMaximum_0 (deref l_masterGainFloatControl))))))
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
    if (jt (jb ((jt (jb ((jm_getLine_0 (deref l_event)) != (PCClipWavPlayer__uget_clip this)))) or (jt (jb ((jm_getState_0 this) == (Player__sget_CLOSED)))))))
        return 0:i64
    if (jt (jm_equals_1__hU (jm_getType_0 (deref l_event)) (jgetf_STOP (LineEvent__sget_Type))))
        if (jt (jb ((jt (jm_isRunning_0 (PCClipWavPlayer__uget_clip this))) or (jt (jb ((jm_getFramePosition_0 (PCClipWavPlayer__uget_clip this)) < (jm_getFrameLength_0 (PCClipWavPlayer__uget_clip this))))))))
            return 0:i64
        (jm_setState_1__hI this (Player__sget_PREFETCHED))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jm_size_0 (PCClipWavPlayer__uget_listenersList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N86965 : bool = true
        loop ()
            if (not (deref jfirst_N86965))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N86965 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_listener : i64 = (jm_get_1__hI (PCClipWavPlayer__uget_listenersList this) (deref l_index))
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
# jfield PCClipWavPlayer_1 jouter c_token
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
# jsig PCClipWavPlayer_1__new_2 i64 i64 -> i64
fn PCClipWavPlayer_1__new_2 (p_jouter p_c_token)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_token = (jI p_c_token)
    local this : i64 = (jnew (deref jcid_PCClipWavPlayer_1) (deref jsize_PCClipWavPlayer_1))
    (PCClipWavPlayer_1__uset_jouter (deref this) p_jouter)
    (PCClipWavPlayer_1__uset_c_token (deref this) p_c_token)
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
        (jm_start2_1__hL (PCClipWavPlayer_1__uget_jouter this) (PCClipWavPlayer_1__uget_c_token this))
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

