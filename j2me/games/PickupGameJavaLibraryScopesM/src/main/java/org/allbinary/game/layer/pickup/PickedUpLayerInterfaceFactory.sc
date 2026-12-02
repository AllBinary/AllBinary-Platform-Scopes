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
# jpackage org.allbinary.game.layer.pickup
# jclass PickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactoryBase
# jfield PickedUpLayerInterfaceFactory pickedUpLayerType iconLayer animationInterface
global PickedUpLayerInterfaceFactory__sinit = 0:i64
# jsig PickedUpLayerInterfaceFactory__clinit -> i64
fn PickedUpLayerInterfaceFactory__clinit ()
    returning i64
    if ((deref PickedUpLayerInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    PickedUpLayerInterfaceFactory__sinit = 1:i64
    (PickedUpLayerInterfaceFactoryBase__clinit)
    return 0:i64
# jsig PickedUpLayerInterfaceFactory__initFields i64 -> i64
fn PickedUpLayerInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PickedUpLayerInterfaceFactory__init_3 i64 i64 i64 i64 -> i64
fn PickedUpLayerInterfaceFactory__init_3 (this p_pickeUpLayerType p_iconLayer p_animationInterface)
    returning i64
    let this = (jI this)
    let p_pickeUpLayerType = (jI p_pickeUpLayerType)
    let p_iconLayer = (jI p_iconLayer)
    let p_animationInterface = (jI p_animationInterface)
    local l_pickeUpLayerType : i64 = p_pickeUpLayerType
    local l_iconLayer : i64 = p_iconLayer
    local l_animationInterface : i64 = p_animationInterface
    (PickedUpLayerInterfaceFactoryBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerInterfaceFactory__initFields this)
    (PickedUpLayerInterfaceFactory__uset_pickedUpLayerType this (deref l_pickeUpLayerType))
    (PickedUpLayerInterfaceFactory__uset_animationInterface this (deref l_animationInterface))
    (PickedUpLayerInterfaceFactory__uset_iconLayer this (deref l_iconLayer))
    return 0:i64
# jsig PickedUpLayerInterfaceFactory__new_3 i64 i64 i64 -> i64
fn PickedUpLayerInterfaceFactory__new_3 (p_pickeUpLayerType p_iconLayer p_animationInterface)
    returning i64
    let p_pickeUpLayerType = (jI p_pickeUpLayerType)
    let p_iconLayer = (jI p_iconLayer)
    let p_animationInterface = (jI p_animationInterface)
    (PickedUpLayerInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_PickedUpLayerInterfaceFactory) (deref jsize_PickedUpLayerInterfaceFactory))
    (PickedUpLayerInterfaceFactory__init_3 (deref this) p_pickeUpLayerType p_iconLayer p_animationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PickedUpLayerInterfaceFactory__m_getIconLayer_0 i64 -> i64
fn PickedUpLayerInterfaceFactory__m_getIconLayer_0 (this)
    returning i64
    let this = (jI this)
    return (PickedUpLayerInterfaceFactory__uget_iconLayer this)
# jsig PickedUpLayerInterfaceFactory__m_getAnimationInterface_0 i64 -> i64
fn PickedUpLayerInterfaceFactory__m_getAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (PickedUpLayerInterfaceFactory__uget_animationInterface this)
# jsig PickedUpLayerInterfaceFactory__m_getPickedUpLayerType_0 i64 -> i64
fn PickedUpLayerInterfaceFactory__m_getPickedUpLayerType_0 (this)
    returning i64
    let this = (jI this)
    return (PickedUpLayerInterfaceFactory__uget_pickedUpLayerType this)

