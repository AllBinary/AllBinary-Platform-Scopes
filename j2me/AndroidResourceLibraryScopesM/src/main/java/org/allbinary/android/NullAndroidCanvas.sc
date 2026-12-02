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
# jpackage org.allbinary.android
# jclass NullAndroidCanvas extends Object
global NullAndroidCanvas__sinit = 0:i64
global NullAndroidCanvas__sv_NULL_CANVAS = 0:i64
# jsig NullAndroidCanvas__sget_NULL_CANVAS -> i64
fn NullAndroidCanvas__sget_NULL_CANVAS ()
    returning i64
    (NullAndroidCanvas__clinit)
    return (deref NullAndroidCanvas__sv_NULL_CANVAS)
# jsig NullAndroidCanvas__sset_NULL_CANVAS i64 -> i64
fn NullAndroidCanvas__sset_NULL_CANVAS (v)
    returning i64
    let v = (jI v)
    (NullAndroidCanvas__clinit)
    NullAndroidCanvas__sv_NULL_CANVAS = v
    return v
global NullAndroidCanvas__sv_NULL_MEDIA_PLAYER = 0:i64
# jsig NullAndroidCanvas__sget_NULL_MEDIA_PLAYER -> i64
fn NullAndroidCanvas__sget_NULL_MEDIA_PLAYER ()
    returning i64
    (NullAndroidCanvas__clinit)
    return (deref NullAndroidCanvas__sv_NULL_MEDIA_PLAYER)
# jsig NullAndroidCanvas__sset_NULL_MEDIA_PLAYER i64 -> i64
fn NullAndroidCanvas__sset_NULL_MEDIA_PLAYER (v)
    returning i64
    let v = (jI v)
    (NullAndroidCanvas__clinit)
    NullAndroidCanvas__sv_NULL_MEDIA_PLAYER = v
    return v
# jsig NullAndroidCanvas__clinit -> i64
fn NullAndroidCanvas__clinit ()
    returning i64
    if ((deref NullAndroidCanvas__sinit) != 0:i64)
        return 0:i64
    NullAndroidCanvas__sinit = 1:i64
    (Object__clinit)
    NullAndroidCanvas__sv_NULL_CANVAS = (Canvas__new_0)
    NullAndroidCanvas__sv_NULL_MEDIA_PLAYER = (MediaPlayer__new_0)
    return 0:i64
# jsig NullAndroidCanvas__initFields i64 -> i64
fn NullAndroidCanvas__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullAndroidCanvas__init_0 i64 -> i64
fn NullAndroidCanvas__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullAndroidCanvas__initFields this)
# jsig NullAndroidCanvas__new_0 -> i64
fn NullAndroidCanvas__new_0 ()
    returning i64
    (NullAndroidCanvas__clinit)
    local this : i64 = (jnew (deref jcid_NullAndroidCanvas) (deref jsize_NullAndroidCanvas))
    (NullAndroidCanvas__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

