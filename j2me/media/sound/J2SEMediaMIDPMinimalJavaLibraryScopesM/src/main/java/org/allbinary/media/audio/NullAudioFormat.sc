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
# jclass NullAudioFormat extends Object
global NullAudioFormat__sinit = 0:i64
global NullAudioFormat__sv_NULL_AUDIO_FORMAT = 0:i64
# jsig NullAudioFormat__sget_NULL_AUDIO_FORMAT -> i64
fn NullAudioFormat__sget_NULL_AUDIO_FORMAT ()
    returning i64
    (NullAudioFormat__clinit)
    return (deref NullAudioFormat__sv_NULL_AUDIO_FORMAT)
# jsig NullAudioFormat__sset_NULL_AUDIO_FORMAT i64 -> i64
fn NullAudioFormat__sset_NULL_AUDIO_FORMAT (v)
    returning i64
    let v = (jI v)
    (NullAudioFormat__clinit)
    NullAudioFormat__sv_NULL_AUDIO_FORMAT = v
    return v
# jsig NullAudioFormat__clinit -> i64
fn NullAudioFormat__clinit ()
    returning i64
    if ((deref NullAudioFormat__sinit) != 0:i64)
        return 0:i64
    NullAudioFormat__sinit = 1:i64
    (Object__clinit)
    NullAudioFormat__sv_NULL_AUDIO_FORMAT = (AudioFormat__new_7 (jgetf_PCM_UNSIGNED (AudioFormat__sget_Encoding)) (jd 0.0:f64) 0:i64 0:i64 0:i64 (jd 0.0:f64) 0:i64)
    return 0:i64
# jsig NullAudioFormat__initFields i64 -> i64
fn NullAudioFormat__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullAudioFormat__init_0 i64 -> i64
fn NullAudioFormat__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullAudioFormat__initFields this)
# jsig NullAudioFormat__new_0 -> i64
fn NullAudioFormat__new_0 ()
    returning i64
    (NullAudioFormat__clinit)
    local this : i64 = (jnew (deref jcid_NullAudioFormat) (deref jsize_NullAudioFormat))
    (NullAudioFormat__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

