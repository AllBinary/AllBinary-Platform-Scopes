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
# jpackage org.allbinary.graphics.paint
# jclass NullInitUpdatePaintable extends InitUpdatePaintable
global NullInitUpdatePaintable__sinit = 0:i64
global NullInitUpdatePaintable__sv_SINGLETON = 0:i64
# jsig NullInitUpdatePaintable__sget_SINGLETON -> i64
fn NullInitUpdatePaintable__sget_SINGLETON ()
    returning i64
    (NullInitUpdatePaintable__clinit)
    return (deref NullInitUpdatePaintable__sv_SINGLETON)
# jsig NullInitUpdatePaintable__sset_SINGLETON i64 -> i64
fn NullInitUpdatePaintable__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NullInitUpdatePaintable__clinit)
    NullInitUpdatePaintable__sv_SINGLETON = v
    return v
# jsig NullInitUpdatePaintable__clinit -> i64
fn NullInitUpdatePaintable__clinit ()
    returning i64
    if ((deref NullInitUpdatePaintable__sinit) != 0:i64)
        return 0:i64
    NullInitUpdatePaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    NullInitUpdatePaintable__sv_SINGLETON = (NullInitUpdatePaintable__new_0)
    return 0:i64
# jsig NullInitUpdatePaintable__initFields i64 -> i64
fn NullInitUpdatePaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullInitUpdatePaintable__init_0 i64 -> i64
fn NullInitUpdatePaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullInitUpdatePaintable__initFields this)
    return 0:i64
# jsig NullInitUpdatePaintable__new_0 -> i64
fn NullInitUpdatePaintable__new_0 ()
    returning i64
    (NullInitUpdatePaintable__clinit)
    local this : i64 = (jnew (deref jcid_NullInitUpdatePaintable) (deref jsize_NullInitUpdatePaintable))
    (NullInitUpdatePaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullInitUpdatePaintable__s_getInstance_0 -> i64
fn NullInitUpdatePaintable__s_getInstance_0 ()
    returning i64
    (NullInitUpdatePaintable__clinit)
    return (NullInitUpdatePaintable__sget_SINGLETON)

