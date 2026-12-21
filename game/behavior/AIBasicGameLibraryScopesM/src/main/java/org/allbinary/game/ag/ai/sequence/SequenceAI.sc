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
# jclass SequenceAI extends ArrayAI
# jfield SequenceAI index
global SequenceAI__sinit = 0:i64
global SequenceAI__sv_SEQUENCE_AI = 0:i64
# jsig SequenceAI__sget_SEQUENCE_AI -> i64
fn SequenceAI__sget_SEQUENCE_AI ()
    returning i64
    (SequenceAI__clinit)
    return (deref SequenceAI__sv_SEQUENCE_AI)
# jsig SequenceAI__sset_SEQUENCE_AI i64 -> i64
fn SequenceAI__sset_SEQUENCE_AI (v)
    returning i64
    let v = (jI v)
    (SequenceAI__clinit)
    SequenceAI__sv_SEQUENCE_AI = v
    return v
# jsig SequenceAI__clinit -> i64
fn SequenceAI__clinit ()
    returning i64
    if ((deref SequenceAI__sinit) != 0:i64)
        return 0:i64
    SequenceAI__sinit = 1:i64
    (ArrayAI__clinit)
    SequenceAI__sv_SEQUENCE_AI = (jr_str "Sequence AI")
    return 0:i64
# jsig SequenceAI__initFields i64 -> i64
fn SequenceAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SequenceAI__init_3 i64 i64 i64 i64 -> i64
fn SequenceAI__init_3 (this p_artificialIntelligenceInterfaceArray p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_artificialIntelligenceInterfaceArray = (jI p_artificialIntelligenceInterfaceArray)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_artificialIntelligenceInterfaceArray : i64 = p_artificialIntelligenceInterfaceArray
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (ArrayAI__init_3 this (deref l_artificialIntelligenceInterfaceArray) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SequenceAI__initFields this)
    return 0:i64
# jsig SequenceAI__new_3 i64 i64 i64 -> i64
fn SequenceAI__new_3 (p_artificialIntelligenceInterfaceArray p_ownerLayerInterface p_gameInput)
    returning i64
    let p_artificialIntelligenceInterfaceArray = (jI p_artificialIntelligenceInterfaceArray)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (SequenceAI__clinit)
    local this : i64 = (jnew (deref jcid_SequenceAI) (deref jsize_SequenceAI))
    (SequenceAI__init_3 (deref this) p_artificialIntelligenceInterfaceArray p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SequenceAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn SequenceAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jm_processAI_1__hO__xAllBinaryLayerManager (jr_aget (jm_getArtificialIntelligenceInterface_0 this) (SequenceAI__uget_index this)) (deref l_allBinaryLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SequenceAI__m_next_0 i64 -> i64
fn SequenceAI__m_next_0 (this)
    returning i64
    let this = (jI this)
    (SequenceAI__uset_index this (ji ((SequenceAI__uget_index this) + 1:i64)))
    local l_artificialIntelligenceInterface : i64 = (jm_getSelectedArtificialIntelligenceInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getId_0 (deref l_artificialIntelligenceInterface)) == (ArtificialIntelligence__sget_AI_ID))))
        local l_artificialIntelligenceTransitionInterface : i64 = (deref l_artificialIntelligenceInterface)
        (jm_transition_0 (deref l_artificialIntelligenceTransitionInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig SequenceAI__m_getIndex_0 i64 -> i64
fn SequenceAI__m_getIndex_0 (this)
    returning i64
    let this = (jI this)
    return (SequenceAI__uget_index this)
# jsig SequenceAI__m_setIndex_1__pI i64 i64 -> i64
fn SequenceAI__m_setIndex_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (SequenceAI__uset_index this (deref l_index))
    return 0:i64
# jsig SequenceAI__m_getSelectedArtificialIntelligenceInterface_0 i64 -> i64
fn SequenceAI__m_getSelectedArtificialIntelligenceInterface_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (jm_getArtificialIntelligenceInterface_0 this) (SequenceAI__uget_index this))
# jsig SequenceAI__m_getName_0 i64 -> i64
fn SequenceAI__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (SequenceAI__sget_SEQUENCE_AI)
# jsig SequenceAI__m_toString_0 i64 -> i64
fn SequenceAI__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ArrayAI__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Selected AI: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getSelectedArtificialIntelligenceInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

