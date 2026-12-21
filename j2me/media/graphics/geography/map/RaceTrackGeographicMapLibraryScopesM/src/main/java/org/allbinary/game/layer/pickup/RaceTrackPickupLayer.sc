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
# jclass RaceTrackPickupLayer extends PickupLayer
# jfield RaceTrackPickupLayer viewPositionEventHandler
global RaceTrackPickupLayer__sinit = 0:i64
global RaceTrackPickupLayer__sv_NAME = 0:i64
# jsig RaceTrackPickupLayer__sget_NAME -> i64
fn RaceTrackPickupLayer__sget_NAME ()
    returning i64
    (RaceTrackPickupLayer__clinit)
    return (deref RaceTrackPickupLayer__sv_NAME)
# jsig RaceTrackPickupLayer__sset_NAME i64 -> i64
fn RaceTrackPickupLayer__sset_NAME (v)
    returning i64
    let v = (jI v)
    (RaceTrackPickupLayer__clinit)
    RaceTrackPickupLayer__sv_NAME = v
    return v
# jsig RaceTrackPickupLayer__clinit -> i64
fn RaceTrackPickupLayer__clinit ()
    returning i64
    if ((deref RaceTrackPickupLayer__sinit) != 0:i64)
        return 0:i64
    RaceTrackPickupLayer__sinit = 1:i64
    (PickupLayer__clinit)
    RaceTrackPickupLayer__sv_NAME = (jr_str "RaceTrackPickupLayer")
    return 0:i64
# jsig RaceTrackPickupLayer__initFields i64 -> i64
fn RaceTrackPickupLayer__initFields (this)
    returning i64
    let this = (jI this)
    (RaceTrackPickupLayer__uset_viewPositionEventHandler this (ViewPositionEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackPickupLayer__init_0 i64 -> i64
fn RaceTrackPickupLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (PickupLayer__init_7 this (RaceTrackPickupLayer__uget_NAME this) (RemoteInfo__sget_REMOTE_INFO) 0:i64 (CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY) (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 0:i64 0:i64) (TileLayerPositionIntoViewPosition__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackPickupLayer__initFields this)
    return 0:i64
# jsig RaceTrackPickupLayer__new_0 -> i64
fn RaceTrackPickupLayer__new_0 ()
    returning i64
    (RaceTrackPickupLayer__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackPickupLayer) (deref jsize_RaceTrackPickupLayer))
    (RaceTrackPickupLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackPickupLayer__m_setTiledLayer_1__pO__xAllBinaryTiledLayer i64 i64 -> i64
fn RaceTrackPickupLayer__m_setTiledLayer_1__pO__xAllBinaryTiledLayer (this p_tiledLayer)
    returning i64
    let this = (jI this)
    let p_tiledLayer = (jI p_tiledLayer)
    local l_tiledLayer : i64 = p_tiledLayer
    local l_viewPosition : i64 = (jm_getViewPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTiledLayer_1__hO__xAllBinaryTiledLayer (deref l_viewPosition) (deref l_tiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO__xAllBinaryLayer (RaceTrackPickupLayer__uget_viewPositionEventHandler this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackPickupLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn RaceTrackPickupLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (PickupLayer__m_setDestroyed_1__hZ this (deref l_destroyed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDestroyed_0 this))
        (jm_removeListener_1__hO (RaceTrackPickupLayer__uget_viewPositionEventHandler this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

