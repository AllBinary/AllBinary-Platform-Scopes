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
# jpackage org.allbinary.game.layer.hud
# jclass LapInfo extends Object
# jfield LapInfo numberOfLaps totalLaps
global LapInfo__sinit = 0:i64
global LapInfo__sv_NULL_LAP_INFO = 0:i64
# jsig LapInfo__sget_NULL_LAP_INFO -> i64
fn LapInfo__sget_NULL_LAP_INFO ()
    returning i64
    (LapInfo__clinit)
    return (deref LapInfo__sv_NULL_LAP_INFO)
# jsig LapInfo__sset_NULL_LAP_INFO i64 -> i64
fn LapInfo__sset_NULL_LAP_INFO (v)
    returning i64
    let v = (jI v)
    (LapInfo__clinit)
    LapInfo__sv_NULL_LAP_INFO = v
    return v
# jsig LapInfo__clinit -> i64
fn LapInfo__clinit ()
    returning i64
    if ((deref LapInfo__sinit) != 0:i64)
        return 0:i64
    LapInfo__sinit = 1:i64
    (Object__clinit)
    LapInfo__sv_NULL_LAP_INFO = (LapInfo__new_1 -1:i64)
    return 0:i64
# jsig LapInfo__initFields i64 -> i64
fn LapInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LapInfo__init_1 i64 i64 -> i64
fn LapInfo__init_1 (this p_totalLaps)
    returning i64
    let this = (jI this)
    let p_totalLaps = (jI p_totalLaps)
    local l_totalLaps : i64 = p_totalLaps
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LapInfo__initFields this)
    (LapInfo__uset_totalLaps this (deref l_totalLaps))
    (LapInfo__uset_numberOfLaps this 1:i64)
    return 0:i64
# jsig LapInfo__new_1 i64 -> i64
fn LapInfo__new_1 (p_totalLaps)
    returning i64
    let p_totalLaps = (jI p_totalLaps)
    (LapInfo__clinit)
    local this : i64 = (jnew (deref jcid_LapInfo) (deref jsize_LapInfo))
    (LapInfo__init_1 (deref this) p_totalLaps)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LapInfo__m_add_0 i64 -> i64
fn LapInfo__m_add_0 (this)
    returning i64
    let this = (jI this)
    (LapInfo__uset_numberOfLaps this (ji ((LapInfo__uget_numberOfLaps this) + 1:i64)))
    return 0:i64
# jsig LapInfo__m_getCurrentLap_0 i64 -> i64
fn LapInfo__m_getCurrentLap_0 (this)
    returning i64
    let this = (jI this)
    return (LapInfo__uget_numberOfLaps this)
# jsig LapInfo__m_getTotalLaps_0 i64 -> i64
fn LapInfo__m_getTotalLaps_0 (this)
    returning i64
    let this = (jI this)
    return (LapInfo__uget_totalLaps this)
# jsig LapInfo__m_isDone_0 i64 -> i64
fn LapInfo__m_isDone_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((LapInfo__uget_numberOfLaps this) >= (LapInfo__uget_totalLaps this))))
        return 1:i64
    return 0:i64
# jsig LapInfo__m_toString_0 i64 -> i64
fn LapInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "isDone: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isDone_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " CurrentLap: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getCurrentLap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Total Laps: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getTotalLaps_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

