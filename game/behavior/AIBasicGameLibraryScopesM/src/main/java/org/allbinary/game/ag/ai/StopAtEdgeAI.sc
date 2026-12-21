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
# jclass StopAtEdgeAI extends BasicAI
global StopAtEdgeAI__sinit = 0:i64
# jsig StopAtEdgeAI__clinit -> i64
fn StopAtEdgeAI__clinit ()
    returning i64
    if ((deref StopAtEdgeAI__sinit) != 0:i64)
        return 0:i64
    StopAtEdgeAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig StopAtEdgeAI__initFields i64 -> i64
fn StopAtEdgeAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StopAtEdgeAI__init_2 i64 i64 i64 -> i64
fn StopAtEdgeAI__init_2 (this p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StopAtEdgeAI__initFields this)
    return 0:i64
# jsig StopAtEdgeAI__new_2 i64 i64 -> i64
fn StopAtEdgeAI__new_2 (p_ownerLayerInterface p_gameInput)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (StopAtEdgeAI__clinit)
    local this : i64 = (jnew (deref jcid_StopAtEdgeAI) (deref jsize_StopAtEdgeAI))
    (StopAtEdgeAI__init_2 (deref this) p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StopAtEdgeAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn StopAtEdgeAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_velocityInterfaceCompositeInterface : i64 = (deref l_ownerLayerInterface)
    local l_velocityProperties : i64 = (jm_getVelocityProperties_0 (deref l_velocityInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (jm_getXP_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getYP_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x2 : i64 = (jm_getX2_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y2 : i64 = (jm_getY2_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getWidth_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((deref l_x2) + (jm_getScaled_0 (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties))))) > (jm_getLastWidth_0 (deref l_displayInfo)))))
        (jm_setPosition_3__hIII (deref l_ownerLayerInterface) (ji ((jm_getLastWidth_0 (deref l_displayInfo)) - (deref l_width))) (deref l_y) (jm_getZP_0 (deref l_ownerLayerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setint_1__hI (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((ji ((deref l_y2) + (jm_getScaled_0 (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))))) > (jm_getLastHeight_0 (deref l_displayInfo)))))
        (jm_setPosition_3__hIII (deref l_ownerLayerInterface) (deref l_x) (ji ((jm_getLastHeight_0 (deref l_displayInfo)) - (deref l_height))) (jm_getZP_0 (deref l_ownerLayerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setint_1__hI (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((ji ((deref l_x) + (jm_getScaled_0 (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties))))) < 0:i64)))
        (jm_setPosition_3__hIII (deref l_ownerLayerInterface) 0:i64 (deref l_y) (jm_getZP_0 (deref l_ownerLayerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setint_1__hI (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((ji ((deref l_y) + (jm_getScaled_0 (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))))) < 0:i64)))
        (jm_setPosition_3__hIII (deref l_ownerLayerInterface) (deref l_x) 0:i64 (jm_getZP_0 (deref l_ownerLayerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setint_1__hI (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

