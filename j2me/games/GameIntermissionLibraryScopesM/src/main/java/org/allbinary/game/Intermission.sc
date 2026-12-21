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
# jpackage org.allbinary.game
# jclass Intermission extends Object implements IntermissionInterface
# jfield Intermission enabled timeElapsedHelper intermissionEnableListener
global Intermission__sinit = 0:i64
# jsig Intermission__clinit -> i64
fn Intermission__clinit ()
    returning i64
    if ((deref Intermission__sinit) != 0:i64)
        return 0:i64
    Intermission__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Intermission__initFields i64 -> i64
fn Intermission__initFields (this)
    returning i64
    let this = (jI this)
    (Intermission__uset_timeElapsedHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Intermission__uset_intermissionEnableListener this (NullIntermissionEnableListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Intermission__init_0 i64 -> i64
fn Intermission__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Intermission__initFields this)
    return 0:i64
# jsig Intermission__new_0 -> i64
fn Intermission__new_0 ()
    returning i64
    (Intermission__clinit)
    local this : i64 = (jnew (deref jcid_Intermission) (deref jsize_Intermission))
    (Intermission__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Intermission__m_setListener_1__pO__xIntermissionEnableListenerInterface i64 i64 -> i64
fn Intermission__m_setListener_1__pO__xIntermissionEnableListenerInterface (this p_enableListener)
    returning i64
    let this = (jI this)
    let p_enableListener = (jI p_enableListener)
    local l_enableListener : i64 = p_enableListener
    (Intermission__uset_intermissionEnableListener this (deref l_enableListener))
    return 0:i64
# jsig Intermission__m_getTimeDelayHelper_0 i64 -> i64
fn Intermission__m_getTimeDelayHelper_0 (this)
    returning i64
    let this = (jI this)
    return (Intermission__uget_timeElapsedHelper this)
# jsig Intermission__m_setEnabled_1__pZ i64 i64 -> i64
fn Intermission__m_setEnabled_1__pZ (this p_enabled)
    returning i64
    let this = (jI this)
    let p_enabled = (jI p_enabled)
    local l_enabled : i64 = p_enabled
    (Intermission__uset_enabled this (deref l_enabled))
    if (jt (jm_isEnabled_0 this))
        (jm_setStartTimeTNT_0 (jm_getTimeDelayHelper_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_notifyIntermission_1__hZ (Intermission__uget_intermissionEnableListener this) (deref l_enabled))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Intermission__m_isEnabled_0 i64 -> i64
fn Intermission__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    return (Intermission__uget_enabled this)

