#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass GameAdStateBase extends Object
# jfield GameAdStateBase adConfigurationP advertisementsP okayToShowAdsP
global GameAdStateBase__sinit = 0:i64
# jsig GameAdStateBase__clinit -> i64
fn GameAdStateBase__clinit ()
    returning i64
    if ((deref GameAdStateBase__sinit) != 0:i64)
        return 0:i64
    GameAdStateBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameAdStateBase__initFields i64 -> i64
fn GameAdStateBase__initFields (this)
    returning i64
    let this = (jI this)
    (GameAdStateBase__uset_advertisementsP this (Advertisements__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameAdStateBase__init_1 i64 i64 -> i64
fn GameAdStateBase__init_1 (this p_adConfiguration)
    returning i64
    let this = (jI this)
    let p_adConfiguration = (jI p_adConfiguration)
    local l_adConfiguration : i64 = p_adConfiguration
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameAdStateBase__initFields this)
    (GameAdStateBase__uset_adConfigurationP this (deref l_adConfiguration))
    return 0:i64
# jsig GameAdStateBase__new_1 i64 -> i64
fn GameAdStateBase__new_1 (p_adConfiguration)
    returning i64
    let p_adConfiguration = (jI p_adConfiguration)
    (GameAdStateBase__clinit)
    local this : i64 = (jnew (deref jcid_GameAdStateBase) (deref jsize_GameAdStateBase))
    (GameAdStateBase__init_1 (deref this) p_adConfiguration)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameAdStateBase__m_initViewArray_1__pA__xAnyA i64 i64 -> i64
fn GameAdStateBase__m_initViewArray_1__pA__xAnyA (this p_viewArray)
    returning i64
    let this = (jI this)
    let p_viewArray = (jI p_viewArray)
    local l_viewArray : i64 = p_viewArray
    return 0:i64
# jsig GameAdStateBase__m_onStart_1__pO__xAny i64 i64 -> i64
fn GameAdStateBase__m_onStart_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameAdStateBase__m_init_0 i64 -> i64
fn GameAdStateBase__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_isShowingAtLocation_1__pI i64 i64 -> i64
fn GameAdStateBase__m_isShowingAtLocation_1__pI (this p_location)
    returning i64
    let this = (jI this)
    let p_location = (jI p_location)
    local l_location : i64 = p_location
    return 0:i64
# jsig GameAdStateBase__m_isShowingAt_0 i64 -> i64
fn GameAdStateBase__m_isShowingAt_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_show_0 i64 -> i64
fn GameAdStateBase__m_show_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_hide_0 i64 -> i64
fn GameAdStateBase__m_hide_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameAdStateBase__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameAdStateBase__m_processAdState_2__pOO__xGameState_GameType i64 i64 i64 -> i64
fn GameAdStateBase__m_processAdState_2__pOO__xGameState_GameType (this p_gameState p_gameType)
    returning i64
    let this = (jI this)
    let p_gameState = (jI p_gameState)
    let p_gameType = (jI p_gameType)
    local l_gameState : i64 = p_gameState
    local l_gameType : i64 = p_gameType
    return 0:i64
# jsig GameAdStateBase__m_processPageAdState_0 i64 -> i64
fn GameAdStateBase__m_processPageAdState_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_playingAdState_0 i64 -> i64
fn GameAdStateBase__m_playingAdState_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_playingAdStateWH_2__pII i64 i64 i64 -> i64
fn GameAdStateBase__m_playingAdStateWH_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return 0:i64
# jsig GameAdStateBase__m_notPlayingAdState_0 i64 -> i64
fn GameAdStateBase__m_notPlayingAdState_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_setGameIsReady_1__pZ i64 i64 -> i64
fn GameAdStateBase__m_setGameIsReady_1__pZ (this p_gameIsReady)
    returning i64
    let this = (jI this)
    let p_gameIsReady = (jI p_gameIsReady)
    local l_gameIsReady : i64 = p_gameIsReady
    return 0:i64
# jsig GameAdStateBase__m_isGameIsReady_0 i64 -> i64
fn GameAdStateBase__m_isGameIsReady_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_getAdvertisements_0 i64 -> i64
fn GameAdStateBase__m_getAdvertisements_0 (this)
    returning i64
    let this = (jI this)
    return (GameAdStateBase__uget_advertisementsP this)
# jsig GameAdStateBase__m_getAdConfiguration_0 i64 -> i64
fn GameAdStateBase__m_getAdConfiguration_0 (this)
    returning i64
    let this = (jI this)
    return (GameAdStateBase__uget_adConfigurationP this)
# jsig GameAdStateBase__m_isOkayToShowPageAd_0 i64 -> i64
fn GameAdStateBase__m_isOkayToShowPageAd_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameAdStateBase__m_setOkayToShowAds_1__pZ i64 i64 -> i64
fn GameAdStateBase__m_setOkayToShowAds_1__pZ (this p_okayToShowAds)
    returning i64
    let this = (jI this)
    let p_okayToShowAds = (jI p_okayToShowAds)
    local l_okayToShowAds : i64 = p_okayToShowAds
    (GameAdStateBase__uset_okayToShowAdsP this (deref l_okayToShowAds))
    return 0:i64
# jsig GameAdStateBase__m_isOkayToShowAds_0 i64 -> i64
fn GameAdStateBase__m_isOkayToShowAds_0 (this)
    returning i64
    let this = (jI this)
    return (GameAdStateBase__uget_okayToShowAdsP this)
# jsig GameAdStateBase__m_isEnabled_0 i64 -> i64
fn GameAdStateBase__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

