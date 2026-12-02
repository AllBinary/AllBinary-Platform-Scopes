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
# jclass PostLoadPlatformImage extends PlatformImage
global PostLoadPlatformImage__sinit = 0:i64
global PostLoadPlatformImage__sv_instance = 0:i64
# jsig PostLoadPlatformImage__sget_instance -> i64
fn PostLoadPlatformImage__sget_instance ()
    returning i64
    (PostLoadPlatformImage__clinit)
    return (deref PostLoadPlatformImage__sv_instance)
# jsig PostLoadPlatformImage__sset_instance i64 -> i64
fn PostLoadPlatformImage__sset_instance (v)
    returning i64
    let v = (jI v)
    (PostLoadPlatformImage__clinit)
    PostLoadPlatformImage__sv_instance = v
    return v
# jsig PostLoadPlatformImage__clinit -> i64
fn PostLoadPlatformImage__clinit ()
    returning i64
    if ((deref PostLoadPlatformImage__sinit) != 0:i64)
        return 0:i64
    PostLoadPlatformImage__sinit = 1:i64
    (PlatformImage__clinit)
    PostLoadPlatformImage__sv_instance = (PostLoadPlatformImage__new_0)
    return 0:i64
# jsig PostLoadPlatformImage__initFields i64 -> i64
fn PostLoadPlatformImage__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PostLoadPlatformImage__init_0 i64 -> i64
fn PostLoadPlatformImage__init_0 (this)
    returning i64
    let this = (jI this)
    (PlatformImage__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PostLoadPlatformImage__initFields this)
# jsig PostLoadPlatformImage__new_0 -> i64
fn PostLoadPlatformImage__new_0 ()
    returning i64
    (PostLoadPlatformImage__clinit)
    local this : i64 = (jnew (deref jcid_PostLoadPlatformImage) (deref jsize_PostLoadPlatformImage))
    (PostLoadPlatformImage__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PostLoadPlatformImage__s_getInstance_0 -> i64
fn PostLoadPlatformImage__s_getInstance_0 ()
    returning i64
    (PostLoadPlatformImage__clinit)
    return (PostLoadPlatformImage__sget_instance)

