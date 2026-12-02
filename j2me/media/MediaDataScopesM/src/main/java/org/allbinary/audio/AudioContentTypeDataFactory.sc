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
# jpackage org.allbinary.audio
# jclass AudioContentTypeDataFactory extends Object
# jfield AudioContentTypeDataFactory MIME_AUDIO_TONE MIME_AUDIO_AMR MIME_AUDIO_AMR_WB MIME_AUDIO_WAV MIME_AUDIO_MIDI MIME_AUDIO_SP_MIDI
global AudioContentTypeDataFactory__sinit = 0:i64
global AudioContentTypeDataFactory__sv_instance = 0:i64
# jsig AudioContentTypeDataFactory__sget_instance -> i64
fn AudioContentTypeDataFactory__sget_instance ()
    returning i64
    (AudioContentTypeDataFactory__clinit)
    return (deref AudioContentTypeDataFactory__sv_instance)
# jsig AudioContentTypeDataFactory__sset_instance i64 -> i64
fn AudioContentTypeDataFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AudioContentTypeDataFactory__clinit)
    AudioContentTypeDataFactory__sv_instance = v
    return v
# jsig AudioContentTypeDataFactory__clinit -> i64
fn AudioContentTypeDataFactory__clinit ()
    returning i64
    if ((deref AudioContentTypeDataFactory__sinit) != 0:i64)
        return 0:i64
    AudioContentTypeDataFactory__sinit = 1:i64
    (Object__clinit)
    AudioContentTypeDataFactory__sv_instance = (AudioContentTypeDataFactory__new_0)
    return 0:i64
# jsig AudioContentTypeDataFactory__initFields i64 -> i64
fn AudioContentTypeDataFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AudioContentTypeDataFactory__uset_MIME_AUDIO_TONE this (AudioContentTypeData__new_1 (jr_str "audio/x-tone-seq")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AudioContentTypeDataFactory__uset_MIME_AUDIO_AMR this (AudioContentTypeData__new_1 (jr_str "audio/amr")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AudioContentTypeDataFactory__uset_MIME_AUDIO_AMR_WB this (AudioContentTypeData__new_1 (jr_str "audio/amr-wb")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AudioContentTypeDataFactory__uset_MIME_AUDIO_WAV this (AudioContentTypeData__new_1 (jr_str "audio/x-wav")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AudioContentTypeDataFactory__uset_MIME_AUDIO_MIDI this (AudioContentTypeData__new_1 (jr_str "audio/midi")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AudioContentTypeDataFactory__uset_MIME_AUDIO_SP_MIDI this (AudioContentTypeData__new_1 (jr_str "audio/sp-midi")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AudioContentTypeDataFactory__s_getInstance_0 -> i64
fn AudioContentTypeDataFactory__s_getInstance_0 ()
    returning i64
    (AudioContentTypeDataFactory__clinit)
    return (AudioContentTypeDataFactory__sget_instance)
# jsig AudioContentTypeDataFactory__init_0 i64 -> i64
fn AudioContentTypeDataFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AudioContentTypeDataFactory__initFields this)
    return 0:i64
# jsig AudioContentTypeDataFactory__new_0 -> i64
fn AudioContentTypeDataFactory__new_0 ()
    returning i64
    (AudioContentTypeDataFactory__clinit)
    local this : i64 = (jnew (deref jcid_AudioContentTypeDataFactory) (deref jsize_AudioContentTypeDataFactory))
    (AudioContentTypeDataFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

