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
# jclass Line extends Object
# jfield Line p1 p2 deltaX deltaY
global Line__sinit = 0:i64
# jsig Line__clinit -> i64
fn Line__clinit ()
    returning i64
    if ((deref Line__sinit) != 0:i64)
        return 0:i64
    Line__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Line__initFields i64 -> i64
fn Line__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Line__init_2 i64 i64 i64 -> i64
fn Line__init_2 (this p_p1 p_p2)
    returning i64
    let this = (jI this)
    let p_p1 = (jI p_p1)
    let p_p2 = (jI p_p2)
    local l_p1 : i64 = p_p1
    local l_p2 : i64 = p_p2
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Line__initFields this)
    (Line__uset_p1 this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Line__uset_p2 this (Line__uget_p1 this))
    (jm_setP1_1__hO__xGPoint this (deref l_p1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setP2_1__hO__xGPoint this (deref l_p2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Line__new_2 i64 i64 -> i64
fn Line__new_2 (p_p1 p_p2)
    returning i64
    let p_p1 = (jI p_p1)
    let p_p2 = (jI p_p2)
    (Line__clinit)
    local this : i64 = (jnew (deref jcid_Line) (deref jsize_Line))
    (Line__init_2 (deref this) p_p1 p_p2)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Line__m_getGradient_0 i64 -> i64
fn Line__m_getGradient_0 (this)
    returning i64
    let this = (jI this)
    return (jd ((jf (jm_getDeltaY_0 this)) / (jf (jm_getDeltaX_0 this))))
# jsig Line__m_update_0 i64 -> i64
fn Line__m_update_0 (this)
    returning i64
    let this = (jI this)
    (Line__uset_deltaX this (jd ((jf (jl2d (jm_getX_0 (jm_getP1_0 this)))) - (jf (jl2d (jm_getX_0 (jm_getP2_0 this)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Line__uset_deltaY this (jd ((jf (jl2d (jm_getY_0 (jm_getP1_0 this)))) - (jf (jl2d (jm_getY_0 (jm_getP2_0 this)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Line__m_getDeltaX_0 i64 -> i64
fn Line__m_getDeltaX_0 (this)
    returning i64
    let this = (jI this)
    return (Line__uget_deltaX this)
# jsig Line__m_getDeltaY_0 i64 -> i64
fn Line__m_getDeltaY_0 (this)
    returning i64
    let this = (jI this)
    return (Line__uget_deltaY this)
# jsig Line__m_getP1_0 i64 -> i64
fn Line__m_getP1_0 (this)
    returning i64
    let this = (jI this)
    return (Line__uget_p1 this)
# jsig Line__m_getP2_0 i64 -> i64
fn Line__m_getP2_0 (this)
    returning i64
    let this = (jI this)
    return (Line__uget_p2 this)
# jsig Line__m_setP1_1__pO__xGPoint i64 i64 -> i64
fn Line__m_setP1_1__pO__xGPoint (this p_p1)
    returning i64
    let this = (jI this)
    let p_p1 = (jI p_p1)
    local l_p1 : i64 = p_p1
    (Line__uset_p1 this (deref l_p1))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Line__m_setP2_1__pO__xGPoint i64 i64 -> i64
fn Line__m_setP2_1__pO__xGPoint (this p_p2)
    returning i64
    let this = (jI this)
    let p_p2 = (jI p_p2)
    local l_p2 : i64 = p_p2
    (Line__uset_p2 this (deref l_p2))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

