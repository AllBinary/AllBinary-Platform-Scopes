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
# jclass PacePatrolAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global PacePatrolAIFactory__sinit = 0:i64
# jsig PacePatrolAIFactory__clinit -> i64
fn PacePatrolAIFactory__clinit ()
    returning i64
    if ((deref PacePatrolAIFactory__sinit) != 0:i64)
        return 0:i64
    PacePatrolAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PacePatrolAIFactory__initFields i64 -> i64
fn PacePatrolAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PacePatrolAIFactory__init_0 i64 -> i64
fn PacePatrolAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PacePatrolAIFactory__initFields this)
# jsig PacePatrolAIFactory__new_0 -> i64
fn PacePatrolAIFactory__new_0 ()
    returning i64
    (PacePatrolAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_PacePatrolAIFactory) (deref jsize_PacePatrolAIFactory))
    (PacePatrolAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PacePatrolAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn PacePatrolAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (jm_put_2__hUU (deref l_hashtable) (BasePatrolAI__sget_MAX_DISTANCE) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 220:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PacePatrolAI__new_3 (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput))

