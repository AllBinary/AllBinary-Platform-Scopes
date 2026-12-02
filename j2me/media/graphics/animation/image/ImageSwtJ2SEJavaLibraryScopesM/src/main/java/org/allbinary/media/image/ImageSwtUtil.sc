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
# jpackage org.allbinary.media.image
# jclass ImageSwtUtil extends Object
global ImageSwtUtil__sinit = 0:i64
global ImageSwtUtil__sv_instance = 0:i64
# jsig ImageSwtUtil__sget_instance -> i64
fn ImageSwtUtil__sget_instance ()
    returning i64
    (ImageSwtUtil__clinit)
    return (deref ImageSwtUtil__sv_instance)
# jsig ImageSwtUtil__sset_instance i64 -> i64
fn ImageSwtUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageSwtUtil__clinit)
    ImageSwtUtil__sv_instance = v
    return v
# jsig ImageSwtUtil__clinit -> i64
fn ImageSwtUtil__clinit ()
    returning i64
    if ((deref ImageSwtUtil__sinit) != 0:i64)
        return 0:i64
    ImageSwtUtil__sinit = 1:i64
    (Object__clinit)
    ImageSwtUtil__sv_instance = (ImageSwtUtil__new_0)
    return 0:i64
# jsig ImageSwtUtil__initFields i64 -> i64
fn ImageSwtUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageSwtUtil__init_0 i64 -> i64
fn ImageSwtUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageSwtUtil__initFields this)
# jsig ImageSwtUtil__new_0 -> i64
fn ImageSwtUtil__new_0 ()
    returning i64
    (ImageSwtUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageSwtUtil) (deref jsize_ImageSwtUtil))
    (ImageSwtUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageSwtUtil__s_getInstance_0 -> i64
fn ImageSwtUtil__s_getInstance_0 ()
    returning i64
    (ImageSwtUtil__clinit)
    return (ImageSwtUtil__sget_instance)

