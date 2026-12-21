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
# jclass ComboSequenceAI extends SequenceAI
global ComboSequenceAI__sinit = 0:i64
# jsig ComboSequenceAI__clinit -> i64
fn ComboSequenceAI__clinit ()
    returning i64
    if ((deref ComboSequenceAI__sinit) != 0:i64)
        return 0:i64
    ComboSequenceAI__sinit = 1:i64
    (SequenceAI__clinit)
    return 0:i64
# jsig ComboSequenceAI__initFields i64 -> i64
fn ComboSequenceAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ComboSequenceAI__init_3 i64 i64 i64 i64 -> i64
fn ComboSequenceAI__init_3 (this p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_artificialIntelligenceInterface : i64 = p_artificialIntelligenceInterface
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (SequenceAI__init_3 this (deref l_artificialIntelligenceInterface) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComboSequenceAI__initFields this)
    return 0:i64
# jsig ComboSequenceAI__new_3 i64 i64 i64 -> i64
fn ComboSequenceAI__new_3 (p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (ComboSequenceAI__clinit)
    local this : i64 = (jnew (deref jcid_ComboSequenceAI) (deref jsize_ComboSequenceAI))
    (ComboSequenceAI__init_3 (deref this) p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ComboSequenceAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn ComboSequenceAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_artificialIntelligenceInterfaceArray : i64 = (jm_getArtificialIntelligenceInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_artificialIntelligenceInterfaceArray))
    local l_index : i64 = 0:i64
    local jfirst_N70265 : bool = true
    loop ()
        if (not (deref jfirst_N70265))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70265 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_setIndex_1__hI this (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (SequenceAI__m_processAI_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

