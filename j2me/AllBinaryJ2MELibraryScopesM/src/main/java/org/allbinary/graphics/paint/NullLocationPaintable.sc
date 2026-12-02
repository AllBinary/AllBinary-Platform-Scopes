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
# jclass NullLocationPaintable extends LocationPaintable
global NullLocationPaintable__sinit = 0:i64
global NullLocationPaintable__sv_instanceC = 0:i64
# jsig NullLocationPaintable__sget_instanceC -> i64
fn NullLocationPaintable__sget_instanceC ()
    returning i64
    (NullLocationPaintable__clinit)
    return (deref NullLocationPaintable__sv_instanceC)
# jsig NullLocationPaintable__sset_instanceC i64 -> i64
fn NullLocationPaintable__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (NullLocationPaintable__clinit)
    NullLocationPaintable__sv_instanceC = v
    return v
# jsig NullLocationPaintable__clinit -> i64
fn NullLocationPaintable__clinit ()
    returning i64
    if ((deref NullLocationPaintable__sinit) != 0:i64)
        return 0:i64
    NullLocationPaintable__sinit = 1:i64
    (LocationPaintable__clinit)
    NullLocationPaintable__sv_instanceC = (NullLocationPaintable__new_0)
    return 0:i64
# jsig NullLocationPaintable__initFields i64 -> i64
fn NullLocationPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullLocationPaintable__init_0 i64 -> i64
fn NullLocationPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (LocationPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullLocationPaintable__initFields this)
# jsig NullLocationPaintable__new_0 -> i64
fn NullLocationPaintable__new_0 ()
    returning i64
    (NullLocationPaintable__clinit)
    local this : i64 = (jnew (deref jcid_NullLocationPaintable) (deref jsize_NullLocationPaintable))
    (NullLocationPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullLocationPaintable__s_getInstance_0 -> i64
fn NullLocationPaintable__s_getInstance_0 ()
    returning i64
    (NullLocationPaintable__clinit)
    return (NullLocationPaintable__sget_instanceC)

