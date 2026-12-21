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
# jclass TerrainPatrolAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global TerrainPatrolAIFactory__sinit = 0:i64
# jsig TerrainPatrolAIFactory__clinit -> i64
fn TerrainPatrolAIFactory__clinit ()
    returning i64
    if ((deref TerrainPatrolAIFactory__sinit) != 0:i64)
        return 0:i64
    TerrainPatrolAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TerrainPatrolAIFactory__initFields i64 -> i64
fn TerrainPatrolAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TerrainPatrolAIFactory__init_0 i64 -> i64
fn TerrainPatrolAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TerrainPatrolAIFactory__initFields this)
# jsig TerrainPatrolAIFactory__new_0 -> i64
fn TerrainPatrolAIFactory__new_0 ()
    returning i64
    (TerrainPatrolAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_TerrainPatrolAIFactory) (deref jsize_TerrainPatrolAIFactory))
    (TerrainPatrolAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TerrainPatrolAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn TerrainPatrolAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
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
    return (TerrainPatrolAI__new_3 (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput))

