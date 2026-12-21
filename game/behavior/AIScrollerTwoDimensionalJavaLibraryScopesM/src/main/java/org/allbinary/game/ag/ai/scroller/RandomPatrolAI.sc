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
# jclass RandomPatrolAI extends BasePatrolAI
# jfield RandomPatrolAI changedDirection
global RandomPatrolAI__sinit = 0:i64
# jsig RandomPatrolAI__clinit -> i64
fn RandomPatrolAI__clinit ()
    returning i64
    if ((deref RandomPatrolAI__sinit) != 0:i64)
        return 0:i64
    RandomPatrolAI__sinit = 1:i64
    (BasePatrolAI__clinit)
    return 0:i64
# jsig RandomPatrolAI__initFields i64 -> i64
fn RandomPatrolAI__initFields (this)
    returning i64
    let this = (jI this)
    (RandomPatrolAI__uset_changedDirection this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RandomPatrolAI__init_3 i64 i64 i64 i64 -> i64
fn RandomPatrolAI__init_3 (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasePatrolAI__init_3 this (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RandomPatrolAI__initFields this)
    (jm_updateRandomDistance_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RandomPatrolAI__new_3 i64 i64 i64 -> i64
fn RandomPatrolAI__new_3 (p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (RandomPatrolAI__clinit)
    local this : i64 = (jnew (deref jcid_RandomPatrolAI) (deref jsize_RandomPatrolAI))
    (RandomPatrolAI__init_3 (deref this) p_hashtable p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RandomPatrolAI__m_updateRandomDistance_0 i64 -> i64
fn RandomPatrolAI__m_updateRandomDistance_0 (this)
    returning i64
    let this = (jI this)
    (RandomPatrolAI__uset_currentDistance this (jm_getAbsoluteNextInt_1__hI (MyRandomFactory__s_getInstance_0) (jm_intValue_0 (RandomPatrolAI__uget_maxDistance this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RandomPatrolAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RandomPatrolAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (BasePatrolAI__m_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasePatrolAI__m_processKeyAI_1__hU this (RandomPatrolAI__uget_keyDirection this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (RandomPatrolAI__uget_changedDirection this))
        (BasePatrolAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM1))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateRandomDistance_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (RandomPatrolAI__uset_changedDirection this 0:i64)
        _;
    return 0:i64
# jsig RandomPatrolAI__m_nextDirection_0 i64 -> i64
fn RandomPatrolAI__m_nextDirection_0 (this)
    returning i64
    let this = (jI this)
    (BasePatrolAI__m_nextDirection_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RandomPatrolAI__uset_changedDirection this 1:i64)
    return 0:i64

