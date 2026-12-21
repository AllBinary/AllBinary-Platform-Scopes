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
# jpackage org.allbinary.game.layer
# jclass Driver extends Object
# jfield Driver turnSpeed trackPathSelectionSkill aggression
global Driver__sinit = 0:i64
global Driver__sv_NULL_DRIVER = 0:i64
# jsig Driver__sget_NULL_DRIVER -> i64
fn Driver__sget_NULL_DRIVER ()
    returning i64
    (Driver__clinit)
    return (deref Driver__sv_NULL_DRIVER)
# jsig Driver__sset_NULL_DRIVER i64 -> i64
fn Driver__sset_NULL_DRIVER (v)
    returning i64
    let v = (jI v)
    (Driver__clinit)
    Driver__sv_NULL_DRIVER = v
    return v
# jsig Driver__clinit -> i64
fn Driver__clinit ()
    returning i64
    if ((deref Driver__sinit) != 0:i64)
        return 0:i64
    Driver__sinit = 1:i64
    (Object__clinit)
    Driver__sv_NULL_DRIVER = (Driver__new_3 (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64) (Aggression__new_3 (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64)))
    return 0:i64
# jsig Driver__initFields i64 -> i64
fn Driver__initFields (this)
    returning i64
    let this = (jI this)
    (Driver__uset_turnSpeed this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Driver__uset_trackPathSelectionSkill this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Driver__init_3 i64 i64 i64 i64 -> i64
fn Driver__init_3 (this p_turnSpeed p_trackPathSelectionSkill p_aggression)
    returning i64
    let this = (jI this)
    let p_turnSpeed = (jI p_turnSpeed)
    let p_trackPathSelectionSkill = (jI p_trackPathSelectionSkill)
    let p_aggression = (jI p_aggression)
    local l_turnSpeed : i64 = p_turnSpeed
    local l_trackPathSelectionSkill : i64 = p_trackPathSelectionSkill
    local l_aggression : i64 = p_aggression
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Driver__initFields this)
    (jm_setTurnSpeed_1__hO__xInteger this (deref l_turnSpeed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTrackPathSelectionSkill_1__hO__xInteger this (deref l_trackPathSelectionSkill))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Driver__uset_aggression this (deref l_aggression))
    return 0:i64
# jsig Driver__new_3 i64 i64 i64 -> i64
fn Driver__new_3 (p_turnSpeed p_trackPathSelectionSkill p_aggression)
    returning i64
    let p_turnSpeed = (jI p_turnSpeed)
    let p_trackPathSelectionSkill = (jI p_trackPathSelectionSkill)
    let p_aggression = (jI p_aggression)
    (Driver__clinit)
    local this : i64 = (jnew (deref jcid_Driver) (deref jsize_Driver))
    (Driver__init_3 (deref this) p_turnSpeed p_trackPathSelectionSkill p_aggression)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Driver__m_getTurnSpeed_0 i64 -> i64
fn Driver__m_getTurnSpeed_0 (this)
    returning i64
    let this = (jI this)
    return (Driver__uget_turnSpeed this)
# jsig Driver__m_setTurnSpeed_1__pO__xInteger i64 i64 -> i64
fn Driver__m_setTurnSpeed_1__pO__xInteger (this p_turnSpeed)
    returning i64
    let this = (jI this)
    let p_turnSpeed = (jI p_turnSpeed)
    local l_turnSpeed : i64 = p_turnSpeed
    (Driver__uset_turnSpeed this (deref l_turnSpeed))
    return 0:i64
# jsig Driver__m_getTrackPathSelectionSkill_0 i64 -> i64
fn Driver__m_getTrackPathSelectionSkill_0 (this)
    returning i64
    let this = (jI this)
    return (Driver__uget_trackPathSelectionSkill this)
# jsig Driver__m_setTrackPathSelectionSkill_1__pO__xInteger i64 i64 -> i64
fn Driver__m_setTrackPathSelectionSkill_1__pO__xInteger (this p_trackPathSelectionSkill)
    returning i64
    let this = (jI this)
    let p_trackPathSelectionSkill = (jI p_trackPathSelectionSkill)
    local l_trackPathSelectionSkill : i64 = p_trackPathSelectionSkill
    (Driver__uset_trackPathSelectionSkill this (deref l_trackPathSelectionSkill))
    return 0:i64
# jsig Driver__m_getAggression_0 i64 -> i64
fn Driver__m_getAggression_0 (this)
    returning i64
    let this = (jI this)
    return (Driver__uget_aggression this)
# jsig Driver__m_setAggression_1__pO__xAggression i64 i64 -> i64
fn Driver__m_setAggression_1__pO__xAggression (this p_aggression)
    returning i64
    let this = (jI this)
    let p_aggression = (jI p_aggression)
    local l_aggression : i64 = p_aggression
    (Driver__uset_aggression this (deref l_aggression))
    return 0:i64

