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
# jpackage org.allbinary.math
# jclass DistanceUtil extends Object
# jfield DistanceUtil mathUtil
global DistanceUtil__sinit = 0:i64
global DistanceUtil__sv_instance = 0:i64
# jsig DistanceUtil__sget_instance -> i64
fn DistanceUtil__sget_instance ()
    returning i64
    (DistanceUtil__clinit)
    return (deref DistanceUtil__sv_instance)
# jsig DistanceUtil__sset_instance i64 -> i64
fn DistanceUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (DistanceUtil__clinit)
    DistanceUtil__sv_instance = v
    return v
# jsig DistanceUtil__clinit -> i64
fn DistanceUtil__clinit ()
    returning i64
    if ((deref DistanceUtil__sinit) != 0:i64)
        return 0:i64
    DistanceUtil__sinit = 1:i64
    (Object__clinit)
    DistanceUtil__sv_instance = (DistanceUtil__new_0)
    return 0:i64
# jsig DistanceUtil__initFields i64 -> i64
fn DistanceUtil__initFields (this)
    returning i64
    let this = (jI this)
    (DistanceUtil__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DistanceUtil__init_0 i64 -> i64
fn DistanceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DistanceUtil__initFields this)
# jsig DistanceUtil__new_0 -> i64
fn DistanceUtil__new_0 ()
    returning i64
    (DistanceUtil__clinit)
    local this : i64 = (jnew (deref jcid_DistanceUtil) (deref jsize_DistanceUtil))
    (DistanceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DistanceUtil__s_getInstance_0 -> i64
fn DistanceUtil__s_getInstance_0 ()
    returning i64
    (DistanceUtil__clinit)
    return (DistanceUtil__sget_instance)
# jsig DistanceUtil__m_getDistance_4__pIIII i64 i64 i64 i64 i64 -> i64
fn DistanceUtil__m_getDistance_4__pIIII (this p_x1 p_y1 p_x2 p_y2)
    returning i64
    let this = (jI this)
    let p_x1 = (jI p_x1)
    let p_y1 = (jI p_y1)
    let p_x2 = (jI p_x2)
    let p_y2 = (jI p_y2)
    local l_x1 : i64 = p_x1
    local l_y1 : i64 = p_y1
    local l_x2 : i64 = p_x2
    local l_y2 : i64 = p_y2
    local l_dx : i64 = (ji ((deref l_x1) - (deref l_x2)))
    local l_dy : i64 = (ji ((deref l_y1) - (deref l_y2)))
    return (jm_sqrt_1__hI (DistanceUtil__uget_mathUtil this) (ji ((ji ((deref l_dx) * (deref l_dx))) + (ji ((deref l_dy) * (deref l_dy))))))

