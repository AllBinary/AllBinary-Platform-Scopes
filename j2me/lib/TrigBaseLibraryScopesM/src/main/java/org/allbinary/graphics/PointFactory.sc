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
# jpackage org.allbinary.graphics
# jclass PointFactory extends Object
# jfield PointFactory ZERO_ZERO
global PointFactory__sinit = 0:i64
global PointFactory__sv_instance = 0:i64
# jsig PointFactory__sget_instance -> i64
fn PointFactory__sget_instance ()
    returning i64
    (PointFactory__clinit)
    return (deref PointFactory__sv_instance)
# jsig PointFactory__sset_instance i64 -> i64
fn PointFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PointFactory__clinit)
    PointFactory__sv_instance = v
    return v
# jsig PointFactory__clinit -> i64
fn PointFactory__clinit ()
    returning i64
    if ((deref PointFactory__sinit) != 0:i64)
        return 0:i64
    PointFactory__sinit = 1:i64
    (Object__clinit)
    PointFactory__sv_instance = (PointFactory__new_0)
    return 0:i64
# jsig PointFactory__initFields i64 -> i64
fn PointFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PointFactory__uset_ZERO_ZERO this (jm_createXYZ_3__hIII this 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PointFactory__s_getInstance_0 -> i64
fn PointFactory__s_getInstance_0 ()
    returning i64
    (PointFactory__clinit)
    return (PointFactory__sget_instance)
# jsig PointFactory__m_init_0 i64 -> i64
fn PointFactory__m_init_0 (this)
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
# jsig PointFactory__m_createXY_2__pII i64 i64 i64 -> i64
fn PointFactory__m_createXY_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return (GPoint__new_3 (deref l_x) (deref l_y) 0:i64)
# jsig PointFactory__m_createXYZ_3__pIII i64 i64 i64 i64 -> i64
fn PointFactory__m_createXYZ_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return (GPoint__new_3 (deref l_x) (deref l_y) (deref l_z))

