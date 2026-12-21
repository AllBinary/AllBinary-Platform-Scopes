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
# jpackage org.allbinary.game.ag.ai.sequence
# jclass NumberLayersSequenceAIFactory extends Object
global NumberLayersSequenceAIFactory__sinit = 0:i64
# jsig NumberLayersSequenceAIFactory__clinit -> i64
fn NumberLayersSequenceAIFactory__clinit ()
    returning i64
    if ((deref NumberLayersSequenceAIFactory__sinit) != 0:i64)
        return 0:i64
    NumberLayersSequenceAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NumberLayersSequenceAIFactory__initFields i64 -> i64
fn NumberLayersSequenceAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NumberLayersSequenceAIFactory__init_0 i64 -> i64
fn NumberLayersSequenceAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NumberLayersSequenceAIFactory__initFields this)
# jsig NumberLayersSequenceAIFactory__new_0 -> i64
fn NumberLayersSequenceAIFactory__new_0 ()
    returning i64
    (NumberLayersSequenceAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_NumberLayersSequenceAIFactory) (deref jsize_NumberLayersSequenceAIFactory))
    (NumberLayersSequenceAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NumberLayersSequenceAIFactory__m_getInstance_4__pIAOO__xint_ArtificialIntelligenceInterfaceA_AllBinaryLayer_GameInput i64 i64 i64 i64 i64 -> i64
fn NumberLayersSequenceAIFactory__m_getInstance_4__pIAOO__xint_ArtificialIntelligenceInterfaceA_AllBinaryLayer_GameInput (this p_numberOfEnemiesLeft p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_numberOfEnemiesLeft = (jI p_numberOfEnemiesLeft)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_numberOfEnemiesLeft : i64 = p_numberOfEnemiesLeft
    local l_artificialIntelligenceInterface : i64 = p_artificialIntelligenceInterface
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    return (NumberLayersSequenceAI__new_4 (deref l_numberOfEnemiesLeft) (deref l_artificialIntelligenceInterface) (deref l_ownerLayerInterface) (deref l_gameInput))

