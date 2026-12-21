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
# jclass NumberLayersSequenceAI extends SequenceAI
# jfield NumberLayersSequenceAI numberOfLayersLeft
global NumberLayersSequenceAI__sinit = 0:i64
# jsig NumberLayersSequenceAI__clinit -> i64
fn NumberLayersSequenceAI__clinit ()
    returning i64
    if ((deref NumberLayersSequenceAI__sinit) != 0:i64)
        return 0:i64
    NumberLayersSequenceAI__sinit = 1:i64
    (SequenceAI__clinit)
    return 0:i64
# jsig NumberLayersSequenceAI__initFields i64 -> i64
fn NumberLayersSequenceAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NumberLayersSequenceAI__init_4 i64 i64 i64 i64 i64 -> i64
fn NumberLayersSequenceAI__init_4 (this p_numberOfEnemiesLeft p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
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
    (SequenceAI__init_3 this (deref l_artificialIntelligenceInterface) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberLayersSequenceAI__initFields this)
    (NumberLayersSequenceAI__uset_numberOfLayersLeft this (deref l_numberOfEnemiesLeft))
    return 0:i64
# jsig NumberLayersSequenceAI__new_4 i64 i64 i64 i64 -> i64
fn NumberLayersSequenceAI__new_4 (p_numberOfEnemiesLeft p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let p_numberOfEnemiesLeft = (jI p_numberOfEnemiesLeft)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (NumberLayersSequenceAI__clinit)
    local this : i64 = (jnew (deref jcid_NumberLayersSequenceAI) (deref jsize_NumberLayersSequenceAI))
    (NumberLayersSequenceAI__init_4 (deref this) p_numberOfEnemiesLeft p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NumberLayersSequenceAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn NumberLayersSequenceAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jb ((jm_getIndex_0 this) == 0:i64)))
        if (jt (jb ((jm_getSize_0 (deref l_allBinaryLayerManager)) < (NumberLayersSequenceAI__uget_numberOfLayersLeft this))))
            (jm_setIndex_1__hI this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (SequenceAI__m_processAI_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

