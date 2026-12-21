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
# jclass CountedPickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements CountedPickedUpLayerInterfaceFactoryInterface
# jfield CountedPickedUpLayerInterfaceFactory id
global CountedPickedUpLayerInterfaceFactory__sinit = 0:i64
global CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY = 0:i64
# jsig CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY -> i64
fn CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY ()
    returning i64
    (CountedPickedUpLayerInterfaceFactory__clinit)
    return (deref CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY)
# jsig CountedPickedUpLayerInterfaceFactory__sset_NULL_COUNTED_PICKUP_LAYER_FACTORY i64 -> i64
fn CountedPickedUpLayerInterfaceFactory__sset_NULL_COUNTED_PICKUP_LAYER_FACTORY (v)
    returning i64
    let v = (jI v)
    (CountedPickedUpLayerInterfaceFactory__clinit)
    CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY = v
    return v
# jsig CountedPickedUpLayerInterfaceFactory__clinit -> i64
fn CountedPickedUpLayerInterfaceFactory__clinit ()
    returning i64
    if ((deref CountedPickedUpLayerInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    CountedPickedUpLayerInterfaceFactory__sinit = 1:i64
    (PickedUpLayerInterfaceFactory__clinit)
    CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY = (CountedPickedUpLayerInterfaceFactory__new_3 (jgetf_NONE (PickedUpLayerTypeFactory__s_getInstance_0)) (IconLayer__sget_NULL_ICON_LAYER) (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    return 0:i64
# jsig CountedPickedUpLayerInterfaceFactory__initFields i64 -> i64
fn CountedPickedUpLayerInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CountedPickedUpLayerInterfaceFactory__init_3 i64 i64 i64 i64 -> i64
fn CountedPickedUpLayerInterfaceFactory__init_3 (this p_pickeUpLayerType p_iconLayer p_animationInterface)
    returning i64
    let this = (jI this)
    let p_pickeUpLayerType = (jI p_pickeUpLayerType)
    let p_iconLayer = (jI p_iconLayer)
    let p_animationInterface = (jI p_animationInterface)
    local l_pickeUpLayerType : i64 = p_pickeUpLayerType
    local l_iconLayer : i64 = p_iconLayer
    local l_animationInterface : i64 = p_animationInterface
    (PickedUpLayerInterfaceFactory__init_3 this (deref l_pickeUpLayerType) (deref l_iconLayer) (deref l_animationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CountedPickedUpLayerInterfaceFactory__initFields this)
    local l_list : i64 = (jm_getList_0 (CountedPickedUpLayerInterfaceFactoryPool__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CountedPickedUpLayerInterfaceFactory__uset_id this (jm_size_0 (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_list) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CountedPickedUpLayerInterfaceFactory__new_3 i64 i64 i64 -> i64
fn CountedPickedUpLayerInterfaceFactory__new_3 (p_pickeUpLayerType p_iconLayer p_animationInterface)
    returning i64
    let p_pickeUpLayerType = (jI p_pickeUpLayerType)
    let p_iconLayer = (jI p_iconLayer)
    let p_animationInterface = (jI p_animationInterface)
    (CountedPickedUpLayerInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_CountedPickedUpLayerInterfaceFactory) (deref jsize_CountedPickedUpLayerInterfaceFactory))
    (CountedPickedUpLayerInterfaceFactory__init_3 (deref this) p_pickeUpLayerType p_iconLayer p_animationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CountedPickedUpLayerInterfaceFactory__m_getNextInstance_4__pOIII__xABHashtable_int_int_int i64 i64 i64 i64 i64 -> i64
fn CountedPickedUpLayerInterfaceFactory__m_getNextInstance_4__pOIII__xABHashtable_int_int_int (this p_hashtable p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_hashtable : i64 = p_hashtable
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CountedPickedUpLayerInterfaceFactory__m_getTotal_0 i64 -> i64
fn CountedPickedUpLayerInterfaceFactory__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig CountedPickedUpLayerInterfaceFactory__m_getId_0 i64 -> i64
fn CountedPickedUpLayerInterfaceFactory__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (CountedPickedUpLayerInterfaceFactory__uget_id this)

