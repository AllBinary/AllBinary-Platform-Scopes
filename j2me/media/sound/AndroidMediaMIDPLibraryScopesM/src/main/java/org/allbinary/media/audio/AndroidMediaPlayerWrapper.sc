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
# jclass AndroidMediaPlayerWrapper extends BasicPlayer
# jfield AndroidMediaPlayerWrapper logUtil mediaPlayer
global AndroidMediaPlayerWrapper__sinit = 0:i64
global AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER = 0:i64
# jsig AndroidMediaPlayerWrapper__sget_NULL_ANDROID_MEDIA_PLAYER_WRAPPER -> i64
fn AndroidMediaPlayerWrapper__sget_NULL_ANDROID_MEDIA_PLAYER_WRAPPER ()
    returning i64
    (AndroidMediaPlayerWrapper__clinit)
    return (deref AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER)
# jsig AndroidMediaPlayerWrapper__sset_NULL_ANDROID_MEDIA_PLAYER_WRAPPER i64 -> i64
fn AndroidMediaPlayerWrapper__sset_NULL_ANDROID_MEDIA_PLAYER_WRAPPER (v)
    returning i64
    let v = (jI v)
    (AndroidMediaPlayerWrapper__clinit)
    AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER = v
    return v
# jsig AndroidMediaPlayerWrapper__clinit -> i64
fn AndroidMediaPlayerWrapper__clinit ()
    returning i64
    if ((deref AndroidMediaPlayerWrapper__sinit) != 0:i64)
        return 0:i64
    AndroidMediaPlayerWrapper__sinit = 1:i64
    (BasicPlayer__clinit)
    AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER = (AndroidMediaPlayerWrapper__s_createPlayerWrapper_0)
    return 0:i64
# jsig AndroidMediaPlayerWrapper__initFields i64 -> i64
fn AndroidMediaPlayerWrapper__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidMediaPlayerWrapper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapper__uset_mediaPlayer this (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__s_createPlayerWrapper_0 -> i64
fn AndroidMediaPlayerWrapper__s_createPlayerWrapper_0 ()
    returning i64
    (AndroidMediaPlayerWrapper__clinit)
    loop ()
        return (AndroidMediaPlayerWrapper__new_1 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig AndroidMediaPlayerWrapper__init_1 i64 i64 -> i64
fn AndroidMediaPlayerWrapper__init_1 (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    (BasicPlayer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapper__initFields this)
    loop ()
        if (jt (jb ((deref l_resource) == (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))))
            _;
        else
            local l_resourceUtil : i64 = (ResourceUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_mediaPlayer : i64 = (MediaPlayer__s_create_2__hUI (jm_getContext_0 (deref l_resourceUtil)) (jm_intValue_0 (jm_getResourceId_1__hS (deref l_resourceUtil) (deref l_resource))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_mediaPlayer) == 0:i64)))
                (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Failed to create media player for: ")) (deref l_resource)) (jr_str " with id: ")) (jm_toString_0 (jm_getResourceId_1__hS (deref l_resourceUtil) (deref l_resource)))))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_setMediaPlayer_1__hO__xMediaPlayer this (deref l_mediaPlayer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setLooping_1__hZ (AndroidMediaPlayerWrapper__uget_mediaPlayer this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidMediaPlayerWrapper__uget_logUtil this) (jr_concat (jgetf_EXCEPTION_LABEL (AndroidMediaPlayerWrapper__uget_commonStrings this)) (deref l_resource)) this (jgetf_CONSTRUCTOR (AndroidMediaPlayerWrapper__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__new_1 i64 -> i64
fn AndroidMediaPlayerWrapper__new_1 (p_resource)
    returning i64
    let p_resource = (jI p_resource)
    (AndroidMediaPlayerWrapper__clinit)
    local this : i64 = (jnew (deref jcid_AndroidMediaPlayerWrapper) (deref jsize_AndroidMediaPlayerWrapper))
    (AndroidMediaPlayerWrapper__init_1 (deref this) p_resource)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidMediaPlayerWrapper__m_setLoopCount_1__pI i64 i64 -> i64
fn AndroidMediaPlayerWrapper__m_setLoopCount_1__pI (this p_count)
    returning i64
    let this = (jI this)
    let p_count = (jI p_count)
    local l_count : i64 = p_count
    (BasicPlayer__m_setLoopCount_1__hI this (deref l_count))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((AndroidMediaPlayerWrapper__uget_mediaPlayer this) != (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER)))) and (jt (jb ((AndroidMediaPlayerWrapper__uget_mediaPlayer this) != 0:i64))))))
        if (jt (jb ((deref l_count) == 0:i64)))
            (jm_setLooping_1__hZ (AndroidMediaPlayerWrapper__uget_mediaPlayer this) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            _;
        _;
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_addPlayerListener_1__pO__xPlayerListener i64 i64 -> i64
fn AndroidMediaPlayerWrapper__m_addPlayerListener_1__pO__xPlayerListener (this p_playerListener)
    returning i64
    let this = (jI this)
    let p_playerListener = (jI p_playerListener)
    local l_playerListener : i64 = p_playerListener
    (BasicPlayer__m_addPlayerListener_1__hO__xPlayerListener this (deref l_playerListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_removePlayerListener_1__pO__xPlayerListener i64 i64 -> i64
fn AndroidMediaPlayerWrapper__m_removePlayerListener_1__pO__xPlayerListener (this p_playerListener)
    returning i64
    let this = (jI this)
    let p_playerListener = (jI p_playerListener)
    local l_playerListener : i64 = p_playerListener
    (BasicPlayer__m_removePlayerListener_1__hO__xPlayerListener this (deref l_playerListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_getState_0 i64 -> i64
fn AndroidMediaPlayerWrapper__m_getState_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isPlaying_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this)))
        return (Player__sget_STARTED)
    else
        return (Player__sget_PREFETCHED)
# jsig AndroidMediaPlayerWrapper__m_close_0 i64 -> i64
fn AndroidMediaPlayerWrapper__m_close_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_release_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this))
        if ((deref jexc) != 0:i64)
            break;
        (AndroidMediaPlayerWrapper__uset_mediaPlayer this (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidMediaPlayerWrapper__uget_logUtil this) (jgetf_EXCEPTION (AndroidMediaPlayerWrapper__uget_commonStrings this)) this (jgetf_CLOSE (AndroidMediaPlayerWrapper__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_start_0 i64 -> i64
fn AndroidMediaPlayerWrapper__m_start_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isPlaying_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this)))
            (jm_pause_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_seekTo_1__hI (AndroidMediaPlayerWrapper__uget_mediaPlayer this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_start_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this))
        if ((deref jexc) != 0:i64)
            break;
        (BasicPlayer__m_start_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidMediaPlayerWrapper__uget_logUtil this) (jgetf_EXCEPTION (AndroidMediaPlayerWrapper__uget_commonStrings this)) this (jgetf_START_METHOD_NAME (AndroidMediaPlayerWrapper__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_stop_0 i64 -> i64
fn AndroidMediaPlayerWrapper__m_stop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_stop_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_prepare_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this))
        if ((deref jexc) != 0:i64)
            break;
        (BasicPlayer__m_stop_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidMediaPlayerWrapper__uget_logUtil this) (jgetf_EXCEPTION (AndroidMediaPlayerWrapper__uget_commonStrings this)) this (jr_str "stop") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_update_1__pS i64 i64 -> i64
fn AndroidMediaPlayerWrapper__m_update_1__pS (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    (jm_putF_3__hSOS (AndroidMediaPlayerWrapper__uget_logUtil this) (jr_concat (jr_str "LineEvent: ") (deref l_event)) this (jgetf_UPDATE (AndroidMediaPlayerWrapper__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (AndroidMediaPlayerWrapper__uget_listenersList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75557 : bool = true
    loop ()
        if (not (deref jfirst_N75557))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75557 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_listener : i64 = (jr_aget (jgetf_objectArray (AndroidMediaPlayerWrapper__uget_listenersList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_playerUpdate_3__hOSU (deref l_listener) this (deref l_event) (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_setVolume_2__pII i64 i64 i64 -> i64
fn AndroidMediaPlayerWrapper__m_setVolume_2__pII (this p_leftVolume p_rightVolume)
    returning i64
    let this = (jI this)
    let p_leftVolume = (jI p_leftVolume)
    let p_rightVolume = (jI p_rightVolume)
    local l_leftVolume : i64 = p_leftVolume
    local l_rightVolume : i64 = p_rightVolume
    (jm_setVolume_2__hDD (AndroidMediaPlayerWrapper__uget_mediaPlayer this) (jd2f (jd ((jf (jd2f (jl2d (deref l_leftVolume)))) / (jf (jd 100.0:f64))))) (jd2f (jd ((jf (jd2f (jl2d (deref l_rightVolume)))) / (jf (jd 100.0:f64))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_getDuration_0 i64 -> i64
fn AndroidMediaPlayerWrapper__m_getDuration_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDuration_0 (AndroidMediaPlayerWrapper__uget_mediaPlayer this))
# jsig AndroidMediaPlayerWrapper__m_setMediaPlayer_1__pO__xMediaPlayer i64 i64 -> i64
fn AndroidMediaPlayerWrapper__m_setMediaPlayer_1__pO__xMediaPlayer (this p_mediaPlayer)
    returning i64
    let this = (jI this)
    let p_mediaPlayer = (jI p_mediaPlayer)
    local l_mediaPlayer : i64 = p_mediaPlayer
    (AndroidMediaPlayerWrapper__uset_mediaPlayer this (deref l_mediaPlayer))
    return 0:i64
# jsig AndroidMediaPlayerWrapper__m_getMediaPlayer_0 i64 -> i64
fn AndroidMediaPlayerWrapper__m_getMediaPlayer_0 (this)
    returning i64
    let this = (jI this)
    return (AndroidMediaPlayerWrapper__uget_mediaPlayer this)

