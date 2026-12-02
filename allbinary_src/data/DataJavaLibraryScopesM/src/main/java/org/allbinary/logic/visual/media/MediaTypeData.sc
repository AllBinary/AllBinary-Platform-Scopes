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
# jpackage org.allbinary.logic.visual.media
# jclass MediaTypeData extends Object
# jfield MediaTypeData RESIZABLE_MEDIA NOT_RESIZABLE_MEDIA
global MediaTypeData__sinit = 0:i64
global MediaTypeData__sv_instance = 0:i64
# jsig MediaTypeData__sget_instance -> i64
fn MediaTypeData__sget_instance ()
    returning i64
    (MediaTypeData__clinit)
    return (deref MediaTypeData__sv_instance)
# jsig MediaTypeData__sset_instance i64 -> i64
fn MediaTypeData__sset_instance (v)
    returning i64
    let v = (jI v)
    (MediaTypeData__clinit)
    MediaTypeData__sv_instance = v
    return v
# jsig MediaTypeData__clinit -> i64
fn MediaTypeData__clinit ()
    returning i64
    if ((deref MediaTypeData__sinit) != 0:i64)
        return 0:i64
    MediaTypeData__sinit = 1:i64
    (Object__clinit)
    MediaTypeData__sv_instance = (MediaTypeData__new_0)
    return 0:i64
# jsig MediaTypeData__initFields i64 -> i64
fn MediaTypeData__initFields (this)
    returning i64
    let this = (jI this)
    (MediaTypeData__uset_RESIZABLE_MEDIA this (jr_str "RESIZABLE_MEDIA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaTypeData__uset_NOT_RESIZABLE_MEDIA this (jr_str "NOT_RESIZABLE_MEDIA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MediaTypeData__s_getInstance_0 -> i64
fn MediaTypeData__s_getInstance_0 ()
    returning i64
    (MediaTypeData__clinit)
    return (MediaTypeData__sget_instance)
# jsig MediaTypeData__init_0 i64 -> i64
fn MediaTypeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaTypeData__initFields this)
    return 0:i64
# jsig MediaTypeData__new_0 -> i64
fn MediaTypeData__new_0 ()
    returning i64
    (MediaTypeData__clinit)
    local this : i64 = (jnew (deref jcid_MediaTypeData) (deref jsize_MediaTypeData))
    (MediaTypeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

