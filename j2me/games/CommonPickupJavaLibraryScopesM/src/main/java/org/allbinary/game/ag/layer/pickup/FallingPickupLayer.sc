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
# jpackage org.allbinary.game.ag.layer.pickup
# jclass FallingPickupLayer extends PickupLayer implements TickableInterface
global FallingPickupLayer__sinit = 0:i64
global FallingPickupLayer__sv_NAME = 0:i64
# jsig FallingPickupLayer__sget_NAME -> i64
fn FallingPickupLayer__sget_NAME ()
    returning i64
    (FallingPickupLayer__clinit)
    return (deref FallingPickupLayer__sv_NAME)
# jsig FallingPickupLayer__sset_NAME i64 -> i64
fn FallingPickupLayer__sset_NAME (v)
    returning i64
    let v = (jI v)
    (FallingPickupLayer__clinit)
    FallingPickupLayer__sv_NAME = v
    return v
# jsig FallingPickupLayer__clinit -> i64
fn FallingPickupLayer__clinit ()
    returning i64
    if ((deref FallingPickupLayer__sinit) != 0:i64)
        return 0:i64
    FallingPickupLayer__sinit = 1:i64
    (PickupLayer__clinit)
    FallingPickupLayer__sv_NAME = (jr_str "FallingPickupLayer")
    return 0:i64
# jsig FallingPickupLayer__initFields i64 -> i64
fn FallingPickupLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FallingPickupLayer__init_1 i64 i64 -> i64
fn FallingPickupLayer__init_1 (this p_remoteInfo)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
    local l_remoteInfo : i64 = p_remoteInfo
    (PickupLayer__init_7 this (FallingPickupLayer__sget_NAME) (deref l_remoteInfo) 0:i64 (CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY) (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 0:i64 0:i64) (ViewPosition__s_getInstanceD_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FallingPickupLayer__initFields this)
    return 0:i64
# jsig FallingPickupLayer__new_1 i64 -> i64
fn FallingPickupLayer__new_1 (p_remoteInfo)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    (FallingPickupLayer__clinit)
    local this : i64 = (jnew (deref jcid_FallingPickupLayer) (deref jsize_FallingPickupLayer))
    (FallingPickupLayer__init_1 (deref this) p_remoteInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FallingPickupLayer__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn FallingPickupLayer__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jm_setPosition_3__hUUU this (FallingPickupLayer__uget_x this) (ji ((FallingPickupLayer__uget_y this) + 1:i64)) (FallingPickupLayer__uget_z this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FallingPickupLayer__m_implmentsTickableInterface_0 i64 -> i64
fn FallingPickupLayer__m_implmentsTickableInterface_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64

