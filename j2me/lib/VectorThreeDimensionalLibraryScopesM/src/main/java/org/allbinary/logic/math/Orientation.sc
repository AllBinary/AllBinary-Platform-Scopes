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
# jpackage org.allbinary.logic.math
# jclass Orientation extends Object
# jfield Orientation yaw pitch roll
global Orientation__sinit = 0:i64
global Orientation__sv_NONE = 0:i64
# jsig Orientation__sget_NONE -> i64
fn Orientation__sget_NONE ()
    returning i64
    (Orientation__clinit)
    return (deref Orientation__sv_NONE)
# jsig Orientation__sset_NONE i64 -> i64
fn Orientation__sset_NONE (v)
    returning i64
    let v = (jI v)
    (Orientation__clinit)
    Orientation__sv_NONE = v
    return v
global Orientation__sv_SINGLETON = 0:i64
# jsig Orientation__sget_SINGLETON -> i64
fn Orientation__sget_SINGLETON ()
    returning i64
    (Orientation__clinit)
    return (deref Orientation__sv_SINGLETON)
# jsig Orientation__sset_SINGLETON i64 -> i64
fn Orientation__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (Orientation__clinit)
    Orientation__sv_SINGLETON = v
    return v
# jsig Orientation__clinit -> i64
fn Orientation__clinit ()
    returning i64
    if ((deref Orientation__sinit) != 0:i64)
        return 0:i64
    Orientation__sinit = 1:i64
    (Object__clinit)
    Orientation__sv_NONE = (Orientation__new_3 0:i64 0:i64 0:i64)
    Orientation__sv_SINGLETON = (Orientation__new_3 0:i64 0:i64 0:i64)
    return 0:i64
# jsig Orientation__initFields i64 -> i64
fn Orientation__initFields (this)
    returning i64
    let this = (jI this)
    (Orientation__uset_yaw this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Orientation__uset_pitch this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Orientation__uset_roll this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Orientation__s_getInstance_3__pIII i64 i64 i64 -> i64
fn Orientation__s_getInstance_3__pIII (p_yaw p_pitch p_roll)
    returning i64
    let p_yaw = (jI p_yaw)
    let p_pitch = (jI p_pitch)
    let p_roll = (jI p_roll)
    (Orientation__clinit)
    local l_yaw : i64 = p_yaw
    local l_pitch : i64 = p_pitch
    local l_roll : i64 = p_roll
    (jm_setint_1__hI (jgetf_yaw (Orientation__sget_SINGLETON)) (deref l_yaw))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (jgetf_pitch (Orientation__sget_SINGLETON)) (deref l_pitch))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (jgetf_roll (Orientation__sget_SINGLETON)) (deref l_roll))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Orientation__sget_SINGLETON)
# jsig Orientation__init_3 i64 i64 i64 i64 -> i64
fn Orientation__init_3 (this p_yaw p_pitch p_roll)
    returning i64
    let this = (jI this)
    let p_yaw = (jI p_yaw)
    let p_pitch = (jI p_pitch)
    let p_roll = (jI p_roll)
    local l_yaw : i64 = p_yaw
    local l_pitch : i64 = p_pitch
    local l_roll : i64 = p_roll
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Orientation__initFields this)
    (jm_setint_1__hI (Orientation__uget_yaw this) (deref l_yaw))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (Orientation__uget_pitch this) (deref l_pitch))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (Orientation__uget_roll this) (deref l_roll))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Orientation__new_3 i64 i64 i64 -> i64
fn Orientation__new_3 (p_yaw p_pitch p_roll)
    returning i64
    let p_yaw = (jI p_yaw)
    let p_pitch = (jI p_pitch)
    let p_roll = (jI p_roll)
    (Orientation__clinit)
    local this : i64 = (jnew (deref jcid_Orientation) (deref jsize_Orientation))
    (Orientation__init_3 (deref this) p_yaw p_pitch p_roll)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Orientation__m_toString_0 i64 -> i64
fn Orientation__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Y: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Orientation__uget_yaw this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " P: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Orientation__uget_pitch this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " R: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Orientation__uget_roll this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

