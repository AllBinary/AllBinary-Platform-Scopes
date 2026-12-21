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
# jpackage org.allbinary.game.configuration.event
# jclass BaseChangedGameFeatureListener extends Object implements GameFeatureListenerInterface
# jfield BaseChangedGameFeatureListener logUtil gameFeatureUtil list changed
global BaseChangedGameFeatureListener__sinit = 0:i64
# jsig BaseChangedGameFeatureListener__clinit -> i64
fn BaseChangedGameFeatureListener__clinit ()
    returning i64
    if ((deref BaseChangedGameFeatureListener__sinit) != 0:i64)
        return 0:i64
    BaseChangedGameFeatureListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseChangedGameFeatureListener__initFields i64 -> i64
fn BaseChangedGameFeatureListener__initFields (this)
    returning i64
    let this = (jI this)
    (BaseChangedGameFeatureListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseChangedGameFeatureListener__uset_gameFeatureUtil this (GameFeatureUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseChangedGameFeatureListener__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseChangedGameFeatureListener__uset_changed this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseChangedGameFeatureListener__init_0 i64 -> i64
fn BaseChangedGameFeatureListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseChangedGameFeatureListener__initFields this)
# jsig BaseChangedGameFeatureListener__new_0 -> i64
fn BaseChangedGameFeatureListener__new_0 ()
    returning i64
    (BaseChangedGameFeatureListener__clinit)
    local this : i64 = (jnew (deref jcid_BaseChangedGameFeatureListener) (deref jsize_BaseChangedGameFeatureListener))
    (BaseChangedGameFeatureListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseChangedGameFeatureListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn BaseChangedGameFeatureListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseChangedGameFeatureListener__m_onGameFeatureChange_1__pO__xGameFeatureEvent i64 i64 -> i64
fn BaseChangedGameFeatureListener__m_onGameFeatureChange_1__pO__xGameFeatureEvent (this p_gameFeatureEvent)
    returning i64
    let this = (jI this)
    let p_gameFeatureEvent = (jI p_gameFeatureEvent)
    local l_gameFeatureEvent : i64 = p_gameFeatureEvent
    (jm_putF_3__hSOS (BaseChangedGameFeatureListener__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_GAME_FEATURE_CHANGED (BaseChangedGameFeatureListener__uget_gameFeatureUtil this))) (jm_getWhatChanged_0 (deref l_gameFeatureEvent)))) this (jgetf_ON_GAME_FEATURE_CHANGE (BaseChangedGameFeatureListener__uget_gameFeatureUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BaseChangedGameFeatureListener__uget_list this) (jm_getGameOption_0 (deref l_gameFeatureEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setChanged_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseChangedGameFeatureListener__m_add_1__pO__xFeature i64 i64 -> i64
fn BaseChangedGameFeatureListener__m_add_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    (jm_add_1__hO__xFeature (BaseChangedGameFeatureListener__uget_list this) (deref l_gameFeature))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseChangedGameFeatureListener__m_remove_1__pO__xFeature i64 i64 -> i64
fn BaseChangedGameFeatureListener__m_remove_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    (jm_remove_1__hO__xFeature (BaseChangedGameFeatureListener__uget_list this) (deref l_gameFeature))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseChangedGameFeatureListener__m_setChanged_1__pZ i64 i64 -> i64
fn BaseChangedGameFeatureListener__m_setChanged_1__pZ (this p_initialized)
    returning i64
    let this = (jI this)
    let p_initialized = (jI p_initialized)
    local l_initialized : i64 = p_initialized
    (BaseChangedGameFeatureListener__uset_changed this (deref l_initialized))
    if (jt (jnot (jm_isChanged_0 this)))
        (jm_clear_0 (BaseChangedGameFeatureListener__uget_list this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseChangedGameFeatureListener__m_isChangedFeature_1__pO__xFeature i64 i64 -> i64
fn BaseChangedGameFeatureListener__m_isChangedFeature_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    local l_isChanged : i64 = (jm_contains_1__hO__xFeature (BaseChangedGameFeatureListener__uget_list this) (deref l_gameFeature))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "GameFeature: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xFeature (StringUtil__s_getInstance_0) (deref l_gameFeature)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isFeature: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFeature_1__hO__xFeature (Features__s_getInstance_0) (deref l_gameFeature)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isChanged: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isChanged))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BaseChangedGameFeatureListener__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "isChanged"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_isChanged)
# jsig BaseChangedGameFeatureListener__m_isChanged_0 i64 -> i64
fn BaseChangedGameFeatureListener__m_isChanged_0 (this)
    returning i64
    let this = (jI this)
    return (BaseChangedGameFeatureListener__uget_changed this)

