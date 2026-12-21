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
# jclass UpDownVectorAI extends BasicAI
# jfield UpDownVectorAI velocityInterface index
global UpDownVectorAI__sinit = 0:i64
# jsig UpDownVectorAI__clinit -> i64
fn UpDownVectorAI__clinit ()
    returning i64
    if ((deref UpDownVectorAI__sinit) != 0:i64)
        return 0:i64
    UpDownVectorAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig UpDownVectorAI__initFields i64 -> i64
fn UpDownVectorAI__initFields (this)
    returning i64
    let this = (jI this)
    (UpDownVectorAI__uset_index this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpDownVectorAI__init_2 i64 i64 i64 -> i64
fn UpDownVectorAI__init_2 (this p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpDownVectorAI__initFields this)
    local l_velocityInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpDownVectorAI__uset_velocityInterface this (jm_getVelocityProperties_0 (deref l_velocityInterfaceCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (jm_getVelocityYBasicDecimalP_0 (UpDownVectorAI__uget_velocityInterface this)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpDownVectorAI__new_2 i64 i64 -> i64
fn UpDownVectorAI__new_2 (p_ownerLayerInterface p_gameInput)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (UpDownVectorAI__clinit)
    local this : i64 = (jnew (deref jcid_UpDownVectorAI) (deref jsize_UpDownVectorAI))
    (UpDownVectorAI__init_2 (deref this) p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpDownVectorAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn UpDownVectorAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_y : i64 = (ji ((jm_getHeight_0 (jm_getOwnerLayerInterface_0 this)) * 270:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((UpDownVectorAI__uget_index this) < 5:i64)))
        local l_basicDecimal : i64 = (jm_getVelocityYBasicDecimalP_0 (UpDownVectorAI__uget_velocityInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setint_1__hI (deref l_basicDecimal) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addint_1__hI (deref l_basicDecimal) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (UpDownVectorAI__uset_index this (ji ((UpDownVectorAI__uget_index this) + 1:i64)))
        _;
    else
        if (jt (jb ((UpDownVectorAI__uget_index this) < 10:i64)))
            local l_basicDecimal : i64 = (jm_getVelocityYBasicDecimalP_0 (UpDownVectorAI__uget_velocityInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setint_1__hI (deref l_basicDecimal) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_subtractint_1__hI (deref l_basicDecimal) (deref l_y))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (UpDownVectorAI__uset_index this (ji ((UpDownVectorAI__uget_index this) + 1:i64)))
            _;
        else
            (UpDownVectorAI__uset_index this 0:i64)
            (jm_processAI_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

