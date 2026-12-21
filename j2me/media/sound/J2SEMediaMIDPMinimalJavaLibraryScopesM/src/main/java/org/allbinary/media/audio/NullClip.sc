#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass NullClip extends Object implements Clip
global NullClip__sinit = 0:i64
global NullClip__sv_NULL_CONTROL = 0:i64
# jsig NullClip__sget_NULL_CONTROL -> i64
fn NullClip__sget_NULL_CONTROL ()
    returning i64
    (NullClip__clinit)
    return (deref NullClip__sv_NULL_CONTROL)
# jsig NullClip__sset_NULL_CONTROL i64 -> i64
fn NullClip__sset_NULL_CONTROL (v)
    returning i64
    let v = (jI v)
    (NullClip__clinit)
    NullClip__sv_NULL_CONTROL = v
    return v
# jsig NullClip__clinit -> i64
fn NullClip__clinit ()
    returning i64
    if ((deref NullClip__sinit) != 0:i64)
        return 0:i64
    NullClip__sinit = 1:i64
    (Object__clinit)
    NullClip__sv_NULL_CONTROL = (NullJ2SEControl__new_1 (jgetf_MUTE (BooleanControl__sget_Type)))
    return 0:i64
# jsig NullClip__initFields i64 -> i64
fn NullClip__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__init_0 i64 -> i64
fn NullClip__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullClip__initFields this)
# jsig NullClip__new_0 -> i64
fn NullClip__new_0 ()
    returning i64
    (NullClip__clinit)
    local this : i64 = (jnew (deref jcid_NullClip) (deref jsize_NullClip))
    (NullClip__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullClip__m_open_4__pOAII__xAudioFormat_byteA_int_int i64 i64 i64 i64 i64 -> i64
fn NullClip__m_open_4__pOAII__xAudioFormat_byteA_int_int (this p_format p_data p_offset p_bufferSize)
    returning i64
    let this = (jI this)
    let p_format = (jI p_format)
    let p_data = (jI p_data)
    let p_offset = (jI p_offset)
    let p_bufferSize = (jI p_bufferSize)
    local l_format : i64 = p_format
    local l_data : i64 = p_data
    local l_offset : i64 = p_offset
    local l_bufferSize : i64 = p_bufferSize
    return 0:i64
# jsig NullClip__m_open_1__pO__xAudioInputStream i64 i64 -> i64
fn NullClip__m_open_1__pO__xAudioInputStream (this p_stream)
    returning i64
    let this = (jI this)
    let p_stream = (jI p_stream)
    local l_stream : i64 = p_stream
    return 0:i64
# jsig NullClip__m_getFrameLength_0 i64 -> i64
fn NullClip__m_getFrameLength_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_getMicrosecondLength_0 i64 -> i64
fn NullClip__m_getMicrosecondLength_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_setFramePosition_1__pI i64 i64 -> i64
fn NullClip__m_setFramePosition_1__pI (this p_frames)
    returning i64
    let this = (jI this)
    let p_frames = (jI p_frames)
    local l_frames : i64 = p_frames
    return 0:i64
# jsig NullClip__m_setMicrosecondPosition_1__pL i64 i64 -> i64
fn NullClip__m_setMicrosecondPosition_1__pL (this p_microseconds)
    returning i64
    let this = (jI this)
    let p_microseconds = (jI p_microseconds)
    local l_microseconds : i64 = p_microseconds
    return 0:i64
# jsig NullClip__m_setLoopPoints_2__pII i64 i64 i64 -> i64
fn NullClip__m_setLoopPoints_2__pII (this p_start p_end)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_end = (jI p_end)
    local l_start : i64 = p_start
    local l_end : i64 = p_end
    return 0:i64
# jsig NullClip__m_loop_1__pI i64 i64 -> i64
fn NullClip__m_loop_1__pI (this p_count)
    returning i64
    let this = (jI this)
    let p_count = (jI p_count)
    local l_count : i64 = p_count
    return 0:i64
# jsig NullClip__m_drain_0 i64 -> i64
fn NullClip__m_drain_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_flush_0 i64 -> i64
fn NullClip__m_flush_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_start_0 i64 -> i64
fn NullClip__m_start_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_stop_0 i64 -> i64
fn NullClip__m_stop_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_isRunning_0 i64 -> i64
fn NullClip__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_isActive_0 i64 -> i64
fn NullClip__m_isActive_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_getFormat_0 i64 -> i64
fn NullClip__m_getFormat_0 (this)
    returning i64
    let this = (jI this)
    return (NullAudioFormat__sget_NULL_AUDIO_FORMAT)
# jsig NullClip__m_getBufferSize_0 i64 -> i64
fn NullClip__m_getBufferSize_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_available_0 i64 -> i64
fn NullClip__m_available_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_getFramePosition_0 i64 -> i64
fn NullClip__m_getFramePosition_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_getLongFramePosition_0 i64 -> i64
fn NullClip__m_getLongFramePosition_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_getMicrosecondPosition_0 i64 -> i64
fn NullClip__m_getMicrosecondPosition_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_getLevel_0 i64 -> i64
fn NullClip__m_getLevel_0 (this)
    returning i64
    let this = (jI this)
    return (jd 0.0:f64)
# jsig NullClip__m_getLineInfo_0 i64 -> i64
fn NullClip__m_getLineInfo_0 (this)
    returning i64
    let this = (jI this)
    return (Info__new_2 (jr_classNameOf this) (NullAudioFormat__sget_NULL_AUDIO_FORMAT))
# jsig NullClip__m_open_0 i64 -> i64
fn NullClip__m_open_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_close_0 i64 -> i64
fn NullClip__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_isOpen_0 i64 -> i64
fn NullClip__m_isOpen_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullClip__m_getControls_0 i64 -> i64
fn NullClip__m_getControls_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newArray 0:i64)
# jsig NullClip__m_isControlSupported_1__pO__xType i64 i64 -> i64
fn NullClip__m_isControlSupported_1__pO__xType (this p_control)
    returning i64
    let this = (jI this)
    let p_control = (jI p_control)
    local l_control : i64 = p_control
    return 0:i64
# jsig NullClip__m_getControl_1__pO__xType i64 i64 -> i64
fn NullClip__m_getControl_1__pO__xType (this p_control)
    returning i64
    let this = (jI this)
    let p_control = (jI p_control)
    local l_control : i64 = p_control
    return (NullClip__sget_NULL_CONTROL)
# jsig NullClip__m_addLineListener_1__pO__xLineListener i64 i64 -> i64
fn NullClip__m_addLineListener_1__pO__xLineListener (this p_listener)
    returning i64
    let this = (jI this)
    let p_listener = (jI p_listener)
    local l_listener : i64 = p_listener
    return 0:i64
# jsig NullClip__m_removeLineListener_1__pO__xLineListener i64 i64 -> i64
fn NullClip__m_removeLineListener_1__pO__xLineListener (this p_listener)
    returning i64
    let this = (jI this)
    let p_listener = (jI p_listener)
    local l_listener : i64 = p_listener
    return 0:i64

