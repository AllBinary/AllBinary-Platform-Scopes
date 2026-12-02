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
# jclass ImageStrings extends Object
# jfield ImageStrings PNG PNG_EXTENSION
global ImageStrings__sinit = 0:i64
global ImageStrings__sv_instance = 0:i64
# jsig ImageStrings__sget_instance -> i64
fn ImageStrings__sget_instance ()
    returning i64
    (ImageStrings__clinit)
    return (deref ImageStrings__sv_instance)
# jsig ImageStrings__sset_instance i64 -> i64
fn ImageStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageStrings__clinit)
    ImageStrings__sv_instance = v
    return v
# jsig ImageStrings__clinit -> i64
fn ImageStrings__clinit ()
    returning i64
    if ((deref ImageStrings__sinit) != 0:i64)
        return 0:i64
    ImageStrings__sinit = 1:i64
    (Object__clinit)
    ImageStrings__sv_instance = (ImageStrings__new_0)
    return 0:i64
# jsig ImageStrings__initFields i64 -> i64
fn ImageStrings__initFields (this)
    returning i64
    let this = (jI this)
    (ImageStrings__uset_PNG this (jr_str "PNG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageStrings__uset_PNG_EXTENSION this (jr_str ".png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageStrings__init_0 i64 -> i64
fn ImageStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageStrings__initFields this)
# jsig ImageStrings__new_0 -> i64
fn ImageStrings__new_0 ()
    returning i64
    (ImageStrings__clinit)
    local this : i64 = (jnew (deref jcid_ImageStrings) (deref jsize_ImageStrings))
    (ImageStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageStrings__s_getInstance_0 -> i64
fn ImageStrings__s_getInstance_0 ()
    returning i64
    (ImageStrings__clinit)
    return (ImageStrings__sget_instance)

