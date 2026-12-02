#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage javax.microedition.lcdui
# jclass PreLoadPlatformImage extends PlatformImage
global PreLoadPlatformImage__sinit = 0:i64
global PreLoadPlatformImage__sv_instance = 0:i64
# jsig PreLoadPlatformImage__sget_instance -> i64
fn PreLoadPlatformImage__sget_instance ()
    returning i64
    (PreLoadPlatformImage__clinit)
    return (deref PreLoadPlatformImage__sv_instance)
# jsig PreLoadPlatformImage__sset_instance i64 -> i64
fn PreLoadPlatformImage__sset_instance (v)
    returning i64
    let v = (jI v)
    (PreLoadPlatformImage__clinit)
    PreLoadPlatformImage__sv_instance = v
    return v
# jsig PreLoadPlatformImage__clinit -> i64
fn PreLoadPlatformImage__clinit ()
    returning i64
    if ((deref PreLoadPlatformImage__sinit) != 0:i64)
        return 0:i64
    PreLoadPlatformImage__sinit = 1:i64
    (PlatformImage__clinit)
    PreLoadPlatformImage__sv_instance = (PreLoadPlatformImage__new_0)
    return 0:i64
# jsig PreLoadPlatformImage__initFields i64 -> i64
fn PreLoadPlatformImage__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreLoadPlatformImage__init_0 i64 -> i64
fn PreLoadPlatformImage__init_0 (this)
    returning i64
    let this = (jI this)
    (PlatformImage__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PreLoadPlatformImage__initFields this)
# jsig PreLoadPlatformImage__new_0 -> i64
fn PreLoadPlatformImage__new_0 ()
    returning i64
    (PreLoadPlatformImage__clinit)
    local this : i64 = (jnew (deref jcid_PreLoadPlatformImage) (deref jsize_PreLoadPlatformImage))
    (PreLoadPlatformImage__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreLoadPlatformImage__s_getInstance_0 -> i64
fn PreLoadPlatformImage__s_getInstance_0 ()
    returning i64
    (PreLoadPlatformImage__clinit)
    return (PreLoadPlatformImage__sget_instance)

