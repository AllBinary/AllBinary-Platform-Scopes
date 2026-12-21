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
# jpackage org.allbinary.game.midlet
# jclass DemoGameMidletEvent extends AllBinaryEventObject
# jfield DemoGameMidletEvent demoGameMidletState
global DemoGameMidletEvent__sinit = 0:i64
# jsig DemoGameMidletEvent__clinit -> i64
fn DemoGameMidletEvent__clinit ()
    returning i64
    if ((deref DemoGameMidletEvent__sinit) != 0:i64)
        return 0:i64
    DemoGameMidletEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig DemoGameMidletEvent__initFields i64 -> i64
fn DemoGameMidletEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoGameMidletEvent__init_2 i64 i64 i64 -> i64
fn DemoGameMidletEvent__init_2 (this p_anyType p_demoGameMidletState)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_demoGameMidletState = (jI p_demoGameMidletState)
    local l_anyType : i64 = p_anyType
    local l_demoGameMidletState : i64 = p_demoGameMidletState
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameMidletEvent__initFields this)
    (DemoGameMidletEvent__uset_demoGameMidletState this (deref l_demoGameMidletState))
    return 0:i64
# jsig DemoGameMidletEvent__new_2 i64 i64 -> i64
fn DemoGameMidletEvent__new_2 (p_anyType p_demoGameMidletState)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_demoGameMidletState = (jI p_demoGameMidletState)
    (DemoGameMidletEvent__clinit)
    local this : i64 = (jnew (deref jcid_DemoGameMidletEvent) (deref jsize_DemoGameMidletEvent))
    (DemoGameMidletEvent__init_2 (deref this) p_anyType p_demoGameMidletState)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoGameMidletEvent__m_init_1__pO__xAny i64 i64 -> i64
fn DemoGameMidletEvent__m_init_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_setSource_1__hO__xAny this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameMidletEvent__m_setDemoGameMidletState_1__pO__xDemoGameMidletState i64 i64 -> i64
fn DemoGameMidletEvent__m_setDemoGameMidletState_1__pO__xDemoGameMidletState (this p_demoGameMidletState)
    returning i64
    let this = (jI this)
    let p_demoGameMidletState = (jI p_demoGameMidletState)
    local l_demoGameMidletState : i64 = p_demoGameMidletState
    (DemoGameMidletEvent__uset_demoGameMidletState this (deref l_demoGameMidletState))
    return 0:i64
# jsig DemoGameMidletEvent__m_getDemoGameMidletState_0 i64 -> i64
fn DemoGameMidletEvent__m_getDemoGameMidletState_0 (this)
    returning i64
    let this = (jI this)
    return (DemoGameMidletEvent__uget_demoGameMidletState this)

