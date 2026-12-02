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
# jpackage org.allbinary.graphics.color
# jclass ColorLevel extends Object
global ColorLevel__sinit = 0:i64
global ColorLevel__sv_COLOR_MASK = 0:i64
# jsig ColorLevel__sget_COLOR_MASK -> i64
fn ColorLevel__sget_COLOR_MASK ()
    returning i64
    (ColorLevel__clinit)
    return (deref ColorLevel__sv_COLOR_MASK)
# jsig ColorLevel__sset_COLOR_MASK i64 -> i64
fn ColorLevel__sset_COLOR_MASK (v)
    returning i64
    let v = (jI v)
    (ColorLevel__clinit)
    ColorLevel__sv_COLOR_MASK = v
    return v
global ColorLevel__sv_MIN = 0:i64
# jsig ColorLevel__sget_MIN -> i64
fn ColorLevel__sget_MIN ()
    returning i64
    (ColorLevel__clinit)
    return (deref ColorLevel__sv_MIN)
# jsig ColorLevel__sset_MIN i64 -> i64
fn ColorLevel__sset_MIN (v)
    returning i64
    let v = (jI v)
    (ColorLevel__clinit)
    ColorLevel__sv_MIN = v
    return v
global ColorLevel__sv_AVG = 0:i64
# jsig ColorLevel__sget_AVG -> i64
fn ColorLevel__sget_AVG ()
    returning i64
    (ColorLevel__clinit)
    return (deref ColorLevel__sv_AVG)
# jsig ColorLevel__sset_AVG i64 -> i64
fn ColorLevel__sset_AVG (v)
    returning i64
    let v = (jI v)
    (ColorLevel__clinit)
    ColorLevel__sv_AVG = v
    return v
global ColorLevel__sv_LIGHT = 0:i64
# jsig ColorLevel__sget_LIGHT -> i64
fn ColorLevel__sget_LIGHT ()
    returning i64
    (ColorLevel__clinit)
    return (deref ColorLevel__sv_LIGHT)
# jsig ColorLevel__sset_LIGHT i64 -> i64
fn ColorLevel__sset_LIGHT (v)
    returning i64
    let v = (jI v)
    (ColorLevel__clinit)
    ColorLevel__sv_LIGHT = v
    return v
global ColorLevel__sv_HIGH = 0:i64
# jsig ColorLevel__sget_HIGH -> i64
fn ColorLevel__sget_HIGH ()
    returning i64
    (ColorLevel__clinit)
    return (deref ColorLevel__sv_HIGH)
# jsig ColorLevel__sset_HIGH i64 -> i64
fn ColorLevel__sset_HIGH (v)
    returning i64
    let v = (jI v)
    (ColorLevel__clinit)
    ColorLevel__sv_HIGH = v
    return v
# jsig ColorLevel__clinit -> i64
fn ColorLevel__clinit ()
    returning i64
    if ((deref ColorLevel__sinit) != 0:i64)
        return 0:i64
    ColorLevel__sinit = 1:i64
    (Object__clinit)
    ColorLevel__sv_COLOR_MASK = 16777215:i64
    ColorLevel__sv_MIN = 68:i64
    ColorLevel__sv_AVG = 119:i64
    ColorLevel__sv_LIGHT = 170:i64
    ColorLevel__sv_HIGH = 238:i64
    return 0:i64
# jsig ColorLevel__initFields i64 -> i64
fn ColorLevel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorLevel__init_0 i64 -> i64
fn ColorLevel__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorLevel__initFields this)
    return 0:i64
# jsig ColorLevel__new_0 -> i64
fn ColorLevel__new_0 ()
    returning i64
    (ColorLevel__clinit)
    local this : i64 = (jnew (deref jcid_ColorLevel) (deref jsize_ColorLevel))
    (ColorLevel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

