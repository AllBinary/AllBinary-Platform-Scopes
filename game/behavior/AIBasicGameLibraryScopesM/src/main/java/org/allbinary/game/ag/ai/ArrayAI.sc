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
# jclass ArrayAI extends BasicAI
# jfield ArrayAI artificialIntelligenceInterfaceArray
global ArrayAI__sinit = 0:i64
# jsig ArrayAI__clinit -> i64
fn ArrayAI__clinit ()
    returning i64
    if ((deref ArrayAI__sinit) != 0:i64)
        return 0:i64
    ArrayAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig ArrayAI__initFields i64 -> i64
fn ArrayAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ArrayAI__init_3 i64 i64 i64 i64 -> i64
fn ArrayAI__init_3 (this p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_artificialIntelligenceInterface : i64 = p_artificialIntelligenceInterface
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ArrayAI__initFields this)
    (ArrayAI__uset_artificialIntelligenceInterfaceArray this (deref l_artificialIntelligenceInterface))
    return 0:i64
# jsig ArrayAI__new_3 i64 i64 i64 -> i64
fn ArrayAI__new_3 (p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (ArrayAI__clinit)
    local this : i64 = (jnew (deref jcid_ArrayAI) (deref jsize_ArrayAI))
    (ArrayAI__init_3 (deref this) p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ArrayAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn ArrayAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_size : i64 = (jr_alen (ArrayAI__uget_artificialIntelligenceInterfaceArray this))
    local l_index : i64 = 0:i64
    local jfirst_N70215 : bool = true
    loop ()
        if (not (deref jfirst_N70215))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70215 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_processAI_1__hO__xAllBinaryLayerManager (jr_aget (ArrayAI__uget_artificialIntelligenceInterfaceArray this) (deref l_index)) (deref l_allBinaryLayerManager))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ArrayAI__m_getArtificialIntelligenceInterface_0 i64 -> i64
fn ArrayAI__m_getArtificialIntelligenceInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ArrayAI__uget_artificialIntelligenceInterfaceArray this)

