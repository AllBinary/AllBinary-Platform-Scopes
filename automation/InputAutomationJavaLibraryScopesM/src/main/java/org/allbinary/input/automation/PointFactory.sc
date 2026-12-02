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
# jpackage org.allbinary.input.automation
# jclass PointFactory extends Object
global PointFactory__sinit = 0:i64
global PointFactory__sv_pointArray = 0:i64
# jsig PointFactory__sget_pointArray -> i64
fn PointFactory__sget_pointArray ()
    returning i64
    (PointFactory__clinit)
    return (deref PointFactory__sv_pointArray)
# jsig PointFactory__sset_pointArray i64 -> i64
fn PointFactory__sset_pointArray (v)
    returning i64
    let v = (jI v)
    (PointFactory__clinit)
    PointFactory__sv_pointArray = v
    return v
# jsig PointFactory__clinit -> i64
fn PointFactory__clinit ()
    returning i64
    if ((deref PointFactory__sinit) != 0:i64)
        return 0:i64
    PointFactory__sinit = 1:i64
    (Object__clinit)
    PointFactory__sv_pointArray = (jr_newArray2 3000:i64 3000:i64)
    return 0:i64
# jsig PointFactory__initFields i64 -> i64
fn PointFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PointFactory__init_0 i64 -> i64
fn PointFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointFactory__initFields this)
    return 0:i64
# jsig PointFactory__new_0 -> i64
fn PointFactory__new_0 ()
    returning i64
    (PointFactory__clinit)
    local this : i64 = (jnew (deref jcid_PointFactory) (deref jsize_PointFactory))
    (PointFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointFactory__s_getInstance_2__pII i64 i64 -> i64
fn PointFactory__s_getInstance_2__pII (p_x p_y)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (PointFactory__clinit)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_point : i64 = (jr_aget (jr_aget (PointFactory__sget_pointArray) (deref l_x)) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_point) == 0:i64)))
        (jr_aset (jr_aget (PointFactory__sget_pointArray) (deref l_x)) (deref l_y) (Point__new_2 (deref l_x) (deref l_y)))
        l_point = (jr_aget (jr_aget (PointFactory__sget_pointArray) (deref l_x)) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_point)

