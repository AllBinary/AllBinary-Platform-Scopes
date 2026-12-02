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
# jpackage tags
# jclass TagStrings extends Object
# jfield TagStrings DO_START_TAG
global TagStrings__sinit = 0:i64
global TagStrings__sv_instance = 0:i64
# jsig TagStrings__sget_instance -> i64
fn TagStrings__sget_instance ()
    returning i64
    (TagStrings__clinit)
    return (deref TagStrings__sv_instance)
# jsig TagStrings__sset_instance i64 -> i64
fn TagStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (TagStrings__clinit)
    TagStrings__sv_instance = v
    return v
# jsig TagStrings__clinit -> i64
fn TagStrings__clinit ()
    returning i64
    if ((deref TagStrings__sinit) != 0:i64)
        return 0:i64
    TagStrings__sinit = 1:i64
    (Object__clinit)
    TagStrings__sv_instance = (TagStrings__new_0)
    return 0:i64
# jsig TagStrings__initFields i64 -> i64
fn TagStrings__initFields (this)
    returning i64
    let this = (jI this)
    (TagStrings__uset_DO_START_TAG this (jr_str "doStartTag"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TagStrings__init_0 i64 -> i64
fn TagStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TagStrings__initFields this)
# jsig TagStrings__new_0 -> i64
fn TagStrings__new_0 ()
    returning i64
    (TagStrings__clinit)
    local this : i64 = (jnew (deref jcid_TagStrings) (deref jsize_TagStrings))
    (TagStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TagStrings__s_getInstance_0 -> i64
fn TagStrings__s_getInstance_0 ()
    returning i64
    (TagStrings__clinit)
    return (TagStrings__sget_instance)

