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
# jclass NullPaintable extends Paintable
global NullPaintable__sinit = 0:i64
global NullPaintable__sv_SINGLETON = 0:i64
# jsig NullPaintable__sget_SINGLETON -> i64
fn NullPaintable__sget_SINGLETON ()
    returning i64
    (NullPaintable__clinit)
    return (deref NullPaintable__sv_SINGLETON)
# jsig NullPaintable__sset_SINGLETON i64 -> i64
fn NullPaintable__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NullPaintable__clinit)
    NullPaintable__sv_SINGLETON = v
    return v
# jsig NullPaintable__clinit -> i64
fn NullPaintable__clinit ()
    returning i64
    if ((deref NullPaintable__sinit) != 0:i64)
        return 0:i64
    NullPaintable__sinit = 1:i64
    (Paintable__clinit)
    NullPaintable__sv_SINGLETON = (NullPaintable__new_0)
    return 0:i64
# jsig NullPaintable__initFields i64 -> i64
fn NullPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullPaintable__init_0 i64 -> i64
fn NullPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullPaintable__initFields this)
    return 0:i64
# jsig NullPaintable__new_0 -> i64
fn NullPaintable__new_0 ()
    returning i64
    (NullPaintable__clinit)
    local this : i64 = (jnew (deref jcid_NullPaintable) (deref jsize_NullPaintable))
    (NullPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullPaintable__s_getInstance_0 -> i64
fn NullPaintable__s_getInstance_0 ()
    returning i64
    (NullPaintable__clinit)
    return (NullPaintable__sget_SINGLETON)

