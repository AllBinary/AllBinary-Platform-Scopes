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
# jpackage org.allbinary.game.ag.ai.scroller
# jclass HorizontalScreenPatrolAI extends BasicAI
# jfield HorizontalScreenPatrolAI keyDirection displayInfoSingleton firingX firedIndex MAX_FIRE timeDelayHelper secondaryPlayerQueue sound
global HorizontalScreenPatrolAI__sinit = 0:i64
global HorizontalScreenPatrolAI__sv_SOUND = 0:i64
# jsig HorizontalScreenPatrolAI__sget_SOUND -> i64
fn HorizontalScreenPatrolAI__sget_SOUND ()
    returning i64
    (HorizontalScreenPatrolAI__clinit)
    return (deref HorizontalScreenPatrolAI__sv_SOUND)
# jsig HorizontalScreenPatrolAI__sset_SOUND i64 -> i64
fn HorizontalScreenPatrolAI__sset_SOUND (v)
    returning i64
    let v = (jI v)
    (HorizontalScreenPatrolAI__clinit)
    HorizontalScreenPatrolAI__sv_SOUND = v
    return v
# jsig HorizontalScreenPatrolAI__clinit -> i64
fn HorizontalScreenPatrolAI__clinit ()
    returning i64
    if ((deref HorizontalScreenPatrolAI__sinit) != 0:i64)
        return 0:i64
    HorizontalScreenPatrolAI__sinit = 1:i64
    (BasicAI__clinit)
    HorizontalScreenPatrolAI__sv_SOUND = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 433:i64)
    return 0:i64
# jsig HorizontalScreenPatrolAI__initFields i64 -> i64
fn HorizontalScreenPatrolAI__initFields (this)
    returning i64
    let this = (jI this)
    (HorizontalScreenPatrolAI__uset_keyDirection this (Canvas__sget_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalScreenPatrolAI__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalScreenPatrolAI__uset_firingX this (jm_getLastHalfWidth_0 (HorizontalScreenPatrolAI__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalScreenPatrolAI__uset_firedIndex this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalScreenPatrolAI__uset_MAX_FIRE this 28:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalScreenPatrolAI__uset_timeDelayHelper this (TimeDelayHelper__new_1 240:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalScreenPatrolAI__uset_secondaryPlayerQueue this (SecondaryPlayerQueueFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HorizontalScreenPatrolAI__init_3 i64 i64 i64 i64 -> i64
fn HorizontalScreenPatrolAI__init_3 (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalScreenPatrolAI__initFields this)
    (HorizontalScreenPatrolAI__uset_sound this (jm_get_1__hO (deref l_hashtable) (HorizontalScreenPatrolAI__sget_SOUND)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((HorizontalScreenPatrolAI__uget_sound this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "No Sound Provided!!")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HorizontalScreenPatrolAI__new_3 i64 i64 i64 -> i64
fn HorizontalScreenPatrolAI__new_3 (p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (HorizontalScreenPatrolAI__clinit)
    local this : i64 = (jnew (deref jcid_HorizontalScreenPatrolAI) (deref jsize_HorizontalScreenPatrolAI))
    (HorizontalScreenPatrolAI__init_3 (deref this) p_hashtable p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HorizontalScreenPatrolAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn HorizontalScreenPatrolAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (BasicAI__m_processKeyAI_1__hI this (HorizontalScreenPatrolAI__uget_keyDirection this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isTimeTNT_0 (HorizontalScreenPatrolAI__uget_timeDelayHelper this)))
        local l_layerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_currentOwnerLayerX : i64 = (jm_getXP_0 (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_currentOwnerLayerX) < (ji (0:i64 - (jm_getWidth_0 (deref l_layerInterface)))))))
            local l_y : i64 = (jm_getAbsoluteNextIntAllowZero_1__hI (MyRandomFactory__s_getInstance_0) 50:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setPosition_3__hIII (deref l_layerInterface) (ji ((ji ((jm_getLastWidth_0 (HorizontalScreenPatrolAI__uget_displayInfoSingleton this)) + (jm_getWidth_0 (deref l_layerInterface)))) + 50:i64)) (deref l_y) (jm_getZP_0 (deref l_layerInterface)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (HorizontalScreenPatrolAI__uset_firedIndex this 0:i64)
            (HorizontalScreenPatrolAI__uset_firingX this (ji ((jm_getLastHalfWidth_0 (HorizontalScreenPatrolAI__uget_displayInfoSingleton this)) + (jm_getNextInt_1__hI (MyRandomFactory__s_getInstance_0) (jm_getLastHalfWidth_0 (HorizontalScreenPatrolAI__uget_displayInfoSingleton this))))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hO (HorizontalScreenPatrolAI__uget_secondaryPlayerQueue this) (HorizontalScreenPatrolAI__uget_sound this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jb ((jt (jb ((deref l_currentOwnerLayerX) < (HorizontalScreenPatrolAI__uget_firingX this)))) and (jt (jb ((deref l_currentOwnerLayerX) > (ji (0:i64 - (jm_getWidth_0 (deref l_layerInterface))))))))))
            (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM1))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_gameLayerManager : i64 = (deref l_allBinaryLayerManager)
            local l_FIRE : i64 = (jishr (ji ((jm_getCurrentLevel_0 (jm_getGameInfo_0 (deref l_gameLayerManager))) + 12:i64)) 2:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_FIRE) > (HorizontalScreenPatrolAI__uget_MAX_FIRE this))))
                l_FIRE = (HorizontalScreenPatrolAI__uget_MAX_FIRE this)
                _;
            if (jt (jb ((HorizontalScreenPatrolAI__uget_firedIndex this) > (deref l_FIRE))))
                (HorizontalScreenPatrolAI__uset_firedIndex this 0:i64)
                (HorizontalScreenPatrolAI__uset_firingX this (Integer__sget_MIN_VALUE))
                _;
            (HorizontalScreenPatrolAI__uset_firedIndex this (ji ((HorizontalScreenPatrolAI__uget_firedIndex this) + 1:i64)))
            _;
        _;
    return 0:i64
# jsig HorizontalScreenPatrolAI__m_nextDirection_0 i64 -> i64
fn HorizontalScreenPatrolAI__m_nextDirection_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

