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
# jclass RandomPatrolFlockingFiringAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global RandomPatrolFlockingFiringAIFactory__sinit = 0:i64
# jsig RandomPatrolFlockingFiringAIFactory__clinit -> i64
fn RandomPatrolFlockingFiringAIFactory__clinit ()
    returning i64
    if ((deref RandomPatrolFlockingFiringAIFactory__sinit) != 0:i64)
        return 0:i64
    RandomPatrolFlockingFiringAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RandomPatrolFlockingFiringAIFactory__initFields i64 -> i64
fn RandomPatrolFlockingFiringAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RandomPatrolFlockingFiringAIFactory__init_0 i64 -> i64
fn RandomPatrolFlockingFiringAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RandomPatrolFlockingFiringAIFactory__initFields this)
# jsig RandomPatrolFlockingFiringAIFactory__new_0 -> i64
fn RandomPatrolFlockingFiringAIFactory__new_0 ()
    returning i64
    (RandomPatrolFlockingFiringAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_RandomPatrolFlockingFiringAIFactory) (deref jsize_RandomPatrolFlockingFiringAIFactory))
    (RandomPatrolFlockingFiringAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RandomPatrolFlockingFiringAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn RandomPatrolFlockingFiringAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_artificialIntelligenceInterface : i64 = (jr_newArray 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_artificialIntelligenceInterface) 0:i64 (RandomPatrolAI__new_3 (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_artificialIntelligenceInterface) 1:i64 (TimedFireAI__new_3 1800:i64 (deref l_ownerLayerInterface) (deref l_gameInput)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ArrayAI__new_3 (deref l_artificialIntelligenceInterface) (deref l_ownerLayerInterface) (deref l_gameInput))

