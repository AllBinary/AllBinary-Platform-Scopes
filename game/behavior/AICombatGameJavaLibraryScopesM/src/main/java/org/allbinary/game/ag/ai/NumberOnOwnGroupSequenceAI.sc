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
# jclass NumberOnOwnGroupSequenceAI extends SequenceAI
# jfield NumberOnOwnGroupSequenceAI numberOnSameTeam
global NumberOnOwnGroupSequenceAI__sinit = 0:i64
# jsig NumberOnOwnGroupSequenceAI__clinit -> i64
fn NumberOnOwnGroupSequenceAI__clinit ()
    returning i64
    if ((deref NumberOnOwnGroupSequenceAI__sinit) != 0:i64)
        return 0:i64
    NumberOnOwnGroupSequenceAI__sinit = 1:i64
    (SequenceAI__clinit)
    return 0:i64
# jsig NumberOnOwnGroupSequenceAI__initFields i64 -> i64
fn NumberOnOwnGroupSequenceAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NumberOnOwnGroupSequenceAI__init_4 i64 i64 i64 i64 i64 -> i64
fn NumberOnOwnGroupSequenceAI__init_4 (this p_numberOnSameTeam p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_numberOnSameTeam = (jI p_numberOnSameTeam)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_numberOnSameTeam : i64 = p_numberOnSameTeam
    local l_artificialIntelligenceInterface : i64 = p_artificialIntelligenceInterface
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (SequenceAI__init_3 this (deref l_artificialIntelligenceInterface) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberOnOwnGroupSequenceAI__initFields this)
    (NumberOnOwnGroupSequenceAI__uset_numberOnSameTeam this (deref l_numberOnSameTeam))
    return 0:i64
# jsig NumberOnOwnGroupSequenceAI__new_4 i64 i64 i64 i64 -> i64
fn NumberOnOwnGroupSequenceAI__new_4 (p_numberOnSameTeam p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let p_numberOnSameTeam = (jI p_numberOnSameTeam)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (NumberOnOwnGroupSequenceAI__clinit)
    local this : i64 = (jnew (deref jcid_NumberOnOwnGroupSequenceAI) (deref jsize_NumberOnOwnGroupSequenceAI))
    (NumberOnOwnGroupSequenceAI__init_4 (deref this) p_numberOnSameTeam p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NumberOnOwnGroupSequenceAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn NumberOnOwnGroupSequenceAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_layerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_getIndex_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_alen (NumberOnOwnGroupSequenceAI__uget_numberOnSameTeam this)) > (deref l_index))))
        local l_size : i64 = (jm_getGroupSizeFromInterface_1__hO__xAllBinaryLayer (GroupLayerManagerListener__s_getInstance_0) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_intValue_0 (jr_aget (NumberOnOwnGroupSequenceAI__uget_numberOnSameTeam this) (deref l_index))) > (deref l_size))))
            (jm_next_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (SequenceAI__m_processAI_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

