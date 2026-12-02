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
# jclass ImageJ2SEUtil extends Object
# jfield ImageJ2SEUtil TRANSPARENT_COLOR
global ImageJ2SEUtil__sinit = 0:i64
global ImageJ2SEUtil__sv_instance = 0:i64
# jsig ImageJ2SEUtil__sget_instance -> i64
fn ImageJ2SEUtil__sget_instance ()
    returning i64
    (ImageJ2SEUtil__clinit)
    return (deref ImageJ2SEUtil__sv_instance)
# jsig ImageJ2SEUtil__sset_instance i64 -> i64
fn ImageJ2SEUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageJ2SEUtil__clinit)
    ImageJ2SEUtil__sv_instance = v
    return v
# jsig ImageJ2SEUtil__clinit -> i64
fn ImageJ2SEUtil__clinit ()
    returning i64
    if ((deref ImageJ2SEUtil__sinit) != 0:i64)
        return 0:i64
    ImageJ2SEUtil__sinit = 1:i64
    (Object__clinit)
    ImageJ2SEUtil__sv_instance = (ImageJ2SEUtil__new_0)
    return 0:i64
# jsig ImageJ2SEUtil__initFields i64 -> i64
fn ImageJ2SEUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageJ2SEUtil__uset_TRANSPARENT_COLOR this (Color__new_4 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageJ2SEUtil__init_0 i64 -> i64
fn ImageJ2SEUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageJ2SEUtil__initFields this)
# jsig ImageJ2SEUtil__new_0 -> i64
fn ImageJ2SEUtil__new_0 ()
    returning i64
    (ImageJ2SEUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageJ2SEUtil) (deref jsize_ImageJ2SEUtil))
    (ImageJ2SEUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageJ2SEUtil__s_getInstance_0 -> i64
fn ImageJ2SEUtil__s_getInstance_0 ()
    returning i64
    (ImageJ2SEUtil__clinit)
    return (ImageJ2SEUtil__sget_instance)

