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
# jpackage org.allbinary.business.advertisement
# jclass AdConfiguration extends Object
# jfield AdConfiguration INNERACTIVE LEADBOLT ADMOB
global AdConfiguration__sinit = 0:i64
# jsig AdConfiguration__clinit -> i64
fn AdConfiguration__clinit ()
    returning i64
    if ((deref AdConfiguration__sinit) != 0:i64)
        return 0:i64
    AdConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdConfiguration__initFields i64 -> i64
fn AdConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdConfiguration__init_1 i64 i64 -> i64
fn AdConfiguration__init_1 (this p_advertIdArray)
    returning i64
    let this = (jI this)
    let p_advertIdArray = (jI p_advertIdArray)
    local l_advertIdArray : i64 = p_advertIdArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdConfiguration__initFields this)
    (AdConfiguration__uset_INNERACTIVE this (jr_aget (deref l_advertIdArray) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdConfiguration__uset_ADMOB this (jr_aget (deref l_advertIdArray) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdConfiguration__uset_LEADBOLT this (jr_aget (deref l_advertIdArray) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdConfiguration__new_1 i64 -> i64
fn AdConfiguration__new_1 (p_advertIdArray)
    returning i64
    let p_advertIdArray = (jI p_advertIdArray)
    (AdConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_AdConfiguration) (deref jsize_AdConfiguration))
    (AdConfiguration__init_1 (deref this) p_advertIdArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdConfiguration__m_getValidAdSpots_0 i64 -> i64
fn AdConfiguration__m_getValidAdSpots_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newArray 0:i64)
# jsig AdConfiguration__m_process_1__pO__xGameState i64 i64 -> i64
fn AdConfiguration__m_process_1__pO__xGameState (this p_gameState)
    returning i64
    let this = (jI this)
    let p_gameState = (jI p_gameState)
    local l_gameState : i64 = p_gameState
    return 0:i64
# jsig AdConfiguration__m_processDemo_1__pI i64 i64 -> i64
fn AdConfiguration__m_processDemo_1__pI (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    return 0:i64
# jsig AdConfiguration__m_setShowAds_0 i64 -> i64
fn AdConfiguration__m_setShowAds_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdConfiguration__m_setToggleAds_1__pZ i64 i64 -> i64
fn AdConfiguration__m_setToggleAds_1__pZ (this p_showAds)
    returning i64
    let this = (jI this)
    let p_showAds = (jI p_showAds)
    local l_showAds : i64 = p_showAds
    return 0:i64
# jsig AdConfiguration__m_isShowAds_0 i64 -> i64
fn AdConfiguration__m_isShowAds_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64

