#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass PickedUpLayerInterfaceFactoryBase extends Object implements PickedUpLayerInterfaceFactoryInterface
global PickedUpLayerInterfaceFactoryBase__sinit = 0:i64
global PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE = 0:i64
# jsig PickedUpLayerInterfaceFactoryBase__sget_NULL_PICKED_UP_LAYER_FACTORY_BASE -> i64
fn PickedUpLayerInterfaceFactoryBase__sget_NULL_PICKED_UP_LAYER_FACTORY_BASE ()
    returning i64
    (PickedUpLayerInterfaceFactoryBase__clinit)
    return (deref PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE)
# jsig PickedUpLayerInterfaceFactoryBase__sset_NULL_PICKED_UP_LAYER_FACTORY_BASE i64 -> i64
fn PickedUpLayerInterfaceFactoryBase__sset_NULL_PICKED_UP_LAYER_FACTORY_BASE (v)
    returning i64
    let v = (jI v)
    (PickedUpLayerInterfaceFactoryBase__clinit)
    PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE = v
    return v
# jsig PickedUpLayerInterfaceFactoryBase__clinit -> i64
fn PickedUpLayerInterfaceFactoryBase__clinit ()
    returning i64
    if ((deref PickedUpLayerInterfaceFactoryBase__sinit) != 0:i64)
        return 0:i64
    PickedUpLayerInterfaceFactoryBase__sinit = 1:i64
    (Object__clinit)
    PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE = (PickedUpLayerInterfaceFactoryBase__new_0)
    return 0:i64
# jsig PickedUpLayerInterfaceFactoryBase__initFields i64 -> i64
fn PickedUpLayerInterfaceFactoryBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PickedUpLayerInterfaceFactoryBase__init_0 i64 -> i64
fn PickedUpLayerInterfaceFactoryBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PickedUpLayerInterfaceFactoryBase__initFields this)
# jsig PickedUpLayerInterfaceFactoryBase__new_0 -> i64
fn PickedUpLayerInterfaceFactoryBase__new_0 ()
    returning i64
    (PickedUpLayerInterfaceFactoryBase__clinit)
    local this : i64 = (jnew (deref jcid_PickedUpLayerInterfaceFactoryBase) (deref jsize_PickedUpLayerInterfaceFactoryBase))
    (PickedUpLayerInterfaceFactoryBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PickedUpLayerInterfaceFactoryBase__m_getIconLayer_0 i64 -> i64
fn PickedUpLayerInterfaceFactoryBase__m_getIconLayer_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickedUpLayerInterfaceFactoryBase__m_getAnimationInterface_0 i64 -> i64
fn PickedUpLayerInterfaceFactoryBase__m_getAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickedUpLayerInterfaceFactoryBase__m_getPickedUpLayerType_0 i64 -> i64
fn PickedUpLayerInterfaceFactoryBase__m_getPickedUpLayerType_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

