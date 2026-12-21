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
# jclass MediaPlayerUtil extends Object
# jfield MediaPlayerUtil logUtil
global MediaPlayerUtil__sinit = 0:i64
global MediaPlayerUtil__sv_instance = 0:i64
# jsig MediaPlayerUtil__sget_instance -> i64
fn MediaPlayerUtil__sget_instance ()
    returning i64
    (MediaPlayerUtil__clinit)
    return (deref MediaPlayerUtil__sv_instance)
# jsig MediaPlayerUtil__sset_instance i64 -> i64
fn MediaPlayerUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MediaPlayerUtil__clinit)
    MediaPlayerUtil__sv_instance = v
    return v
# jsig MediaPlayerUtil__clinit -> i64
fn MediaPlayerUtil__clinit ()
    returning i64
    if ((deref MediaPlayerUtil__sinit) != 0:i64)
        return 0:i64
    MediaPlayerUtil__sinit = 1:i64
    (Object__clinit)
    MediaPlayerUtil__sv_instance = (MediaPlayerUtil__new_0)
    return 0:i64
# jsig MediaPlayerUtil__initFields i64 -> i64
fn MediaPlayerUtil__initFields (this)
    returning i64
    let this = (jI this)
    (MediaPlayerUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MediaPlayerUtil__init_0 i64 -> i64
fn MediaPlayerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MediaPlayerUtil__initFields this)
# jsig MediaPlayerUtil__new_0 -> i64
fn MediaPlayerUtil__new_0 ()
    returning i64
    (MediaPlayerUtil__clinit)
    local this : i64 = (jnew (deref jcid_MediaPlayerUtil) (deref jsize_MediaPlayerUtil))
    (MediaPlayerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaPlayerUtil__s_getInstance_0 -> i64
fn MediaPlayerUtil__s_getInstance_0 ()
    returning i64
    (MediaPlayerUtil__clinit)
    return (MediaPlayerUtil__sget_instance)
# jsig MediaPlayerUtil__m_waitForMediaPlayer_1__pO__xMediaPlayer i64 i64 -> i64
fn MediaPlayerUtil__m_waitForMediaPlayer_1__pO__xMediaPlayer (this p_mediaPlayer)
    returning i64
    let this = (jI this)
    let p_mediaPlayer = (jI p_mediaPlayer)
    local l_mediaPlayer : i64 = p_mediaPlayer
    local l_MESSAGE : i64 = (jr_str "Not Stopped Waiting")
    local l_METHOD_NAME : i64 = (jr_str "wait")
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((jt (jm_isPlaying_0 (deref l_mediaPlayer))) and (jt (jb ((deref l_index) < 50:i64))))))
            (jm_putF_3__hSOS (MediaPlayerUtil__uget_logUtil this) (deref l_MESSAGE) this (deref l_METHOD_NAME))
            if ((deref jexc) != 0:i64)
                break;
            (Thread__s_sleep_1__hI 100:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

