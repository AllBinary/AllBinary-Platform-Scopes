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
# jclass SpinnerAI extends BasicAI
# jfield SpinnerAI isEven direction
global SpinnerAI__sinit = 0:i64
# jsig SpinnerAI__clinit -> i64
fn SpinnerAI__clinit ()
    returning i64
    if ((deref SpinnerAI__sinit) != 0:i64)
        return 0:i64
    SpinnerAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig SpinnerAI__initFields i64 -> i64
fn SpinnerAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpinnerAI__init_3 i64 i64 i64 i64 -> i64
fn SpinnerAI__init_3 (this p_direction p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_direction : i64 = p_direction
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpinnerAI__initFields this)
    (SpinnerAI__uset_direction this (deref l_direction))
    return 0:i64
# jsig SpinnerAI__new_3 i64 i64 i64 -> i64
fn SpinnerAI__new_3 (p_direction p_ownerLayerInterface p_gameInput)
    returning i64
    let p_direction = (jI p_direction)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (SpinnerAI__clinit)
    local this : i64 = (jnew (deref jcid_SpinnerAI) (deref jsize_SpinnerAI))
    (SpinnerAI__init_3 (deref this) p_direction p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpinnerAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn SpinnerAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (SpinnerAI__uget_isEven this))
        (BasicAI__m_processKeyAI_1__hI this (jr_aget (SpinnerAI__uget_direction this) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (SpinnerAI__uset_isEven this 0:i64)
        _;
    else
        (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM1))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (SpinnerAI__uset_isEven this 1:i64)
        _;
    return 0:i64

