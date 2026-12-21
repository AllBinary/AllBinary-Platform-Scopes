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
# jpackage org.allbinary.game.ag.ai
# jclass MultiKeyPressesAI extends KeyPressesAI
# jfield MultiKeyPressesAI toggleTimeHelper gameTickTimeDelayHelper
global MultiKeyPressesAI__sinit = 0:i64
# jsig MultiKeyPressesAI__clinit -> i64
fn MultiKeyPressesAI__clinit ()
    returning i64
    if ((deref MultiKeyPressesAI__sinit) != 0:i64)
        return 0:i64
    MultiKeyPressesAI__sinit = 1:i64
    (KeyPressesAI__clinit)
    return 0:i64
# jsig MultiKeyPressesAI__initFields i64 -> i64
fn MultiKeyPressesAI__initFields (this)
    returning i64
    let this = (jI this)
    (MultiKeyPressesAI__uset_toggleTimeHelper this (TimeDelayHelper__new_1 600:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiKeyPressesAI__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultiKeyPressesAI__init_3 i64 i64 i64 i64 -> i64
fn MultiKeyPressesAI__init_3 (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (KeyPressesAI__init_3 this (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiKeyPressesAI__initFields this)
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultiKeyPressesAI__new_3 i64 i64 i64 -> i64
fn MultiKeyPressesAI__new_3 (p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (MultiKeyPressesAI__clinit)
    local this : i64 = (jnew (deref jcid_MultiKeyPressesAI) (deref jsize_MultiKeyPressesAI))
    (MultiKeyPressesAI__init_3 (deref this) p_hashtable p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultiKeyPressesAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn MultiKeyPressesAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    return 0:i64
# jsig MultiKeyPressesAI__m_update_0 i64 -> i64
fn MultiKeyPressesAI__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_gameInput : i64 = (jm_getGameInput_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keys : i64 = (MultiKeyPressesAI__uget_keys this)
    local l_size : i64 = (jr_alen (deref l_keys))
    if (jt (jm_isOn_0 this))
        local l_index : i64 = 0:i64
        local jfirst_N71849 : bool = true
        loop ()
            if (not (deref jfirst_N71849))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71849 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_key : i64 = (jm_intValue_0 (jr_aget (deref l_keys) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_key) != -1:i64)))
                (jm_add_1__hU (deref l_gameInput) (jm_getInstanceForKey_2__hOI (MultiKeyPressesAI__uget_gameKeyEventFactory this) this (deref l_key)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_index : i64 = 0:i64
        local jfirst_N71628 : bool = true
        loop ()
            if (not (deref jfirst_N71628))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71628 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_key : i64 = (jm_intValue_0 (jr_aget (deref l_keys) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_key) != -1:i64)))
                (jm_addForRemoval_1__hU (deref l_gameInput) (jm_getInstanceForKey_2__hOI (MultiKeyPressesAI__uget_gameKeyEventFactory this) this (deref l_key)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MultiKeyPressesAI__m_toggle_0 i64 -> i64
fn MultiKeyPressesAI__m_toggle_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (MultiKeyPressesAI__uget_toggleTimeHelper this) (jgetf_startTime (MultiKeyPressesAI__uget_gameTickTimeDelayHelper this))))
        (KeyPressesAI__m_toggle_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MultiKeyPressesAI__m_disable_0 i64 -> i64
fn MultiKeyPressesAI__m_disable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (MultiKeyPressesAI__uget_toggleTimeHelper this) (jgetf_startTime (MultiKeyPressesAI__uget_gameTickTimeDelayHelper this))))
        (KeyPressesAI__m_disable_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MultiKeyPressesAI__m_enable_0 i64 -> i64
fn MultiKeyPressesAI__m_enable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (MultiKeyPressesAI__uget_toggleTimeHelper this) (jgetf_startTime (MultiKeyPressesAI__uget_gameTickTimeDelayHelper this))))
        (KeyPressesAI__m_enable_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

