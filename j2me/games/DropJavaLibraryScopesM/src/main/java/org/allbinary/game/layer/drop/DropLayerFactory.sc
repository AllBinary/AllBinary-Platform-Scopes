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
# jpackage org.allbinary.game.layer.drop
# jclass DropLayerFactory extends Object
# jfield DropLayerFactory list basicArrayListUtil
global DropLayerFactory__sinit = 0:i64
global DropLayerFactory__sv_DROP_LAYER_FACTORY = 0:i64
# jsig DropLayerFactory__sget_DROP_LAYER_FACTORY -> i64
fn DropLayerFactory__sget_DROP_LAYER_FACTORY ()
    returning i64
    (DropLayerFactory__clinit)
    return (deref DropLayerFactory__sv_DROP_LAYER_FACTORY)
# jsig DropLayerFactory__sset_DROP_LAYER_FACTORY i64 -> i64
fn DropLayerFactory__sset_DROP_LAYER_FACTORY (v)
    returning i64
    let v = (jI v)
    (DropLayerFactory__clinit)
    DropLayerFactory__sv_DROP_LAYER_FACTORY = v
    return v
# jsig DropLayerFactory__clinit -> i64
fn DropLayerFactory__clinit ()
    returning i64
    if ((deref DropLayerFactory__sinit) != 0:i64)
        return 0:i64
    DropLayerFactory__sinit = 1:i64
    (Object__clinit)
    DropLayerFactory__sv_DROP_LAYER_FACTORY = (DropLayerFactory__new_0)
    return 0:i64
# jsig DropLayerFactory__initFields i64 -> i64
fn DropLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    (DropLayerFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DropLayerFactory__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DropLayerFactory__init_0 i64 -> i64
fn DropLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DropLayerFactory__initFields this)
    return 0:i64
# jsig DropLayerFactory__new_0 -> i64
fn DropLayerFactory__new_0 ()
    returning i64
    (DropLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_DropLayerFactory) (deref jsize_DropLayerFactory))
    (DropLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DropLayerFactory__m_clear_0 i64 -> i64
fn DropLayerFactory__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (DropLayerFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DropLayerFactory__s_getInstance_0 -> i64
fn DropLayerFactory__s_getInstance_0 ()
    returning i64
    (DropLayerFactory__clinit)
    return (DropLayerFactory__sget_DROP_LAYER_FACTORY)
# jsig DropLayerFactory__m_getSize_0 i64 -> i64
fn DropLayerFactory__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (DropLayerFactory__uget_list this))
# jsig DropLayerFactory__m_getRandomInstance_0 i64 -> i64
fn DropLayerFactory__m_getRandomInstance_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRandom_1__hO (DropLayerFactory__uget_basicArrayListUtil this) (DropLayerFactory__uget_list this))
# jsig DropLayerFactory__m_add_1__pO__xPickedUpLayerInterfaceFactoryInterface i64 i64 -> i64
fn DropLayerFactory__m_add_1__pO__xPickedUpLayerInterfaceFactoryInterface (this p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    (jm_add_1__hO__xPickedUpLayerInterfaceFactoryInterface (DropLayerFactory__uget_list this) (deref l_layerInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DropLayerFactory__m_getList_0 i64 -> i64
fn DropLayerFactory__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (DropLayerFactory__uget_list this)

