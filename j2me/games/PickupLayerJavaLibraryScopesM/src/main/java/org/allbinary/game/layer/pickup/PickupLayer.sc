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
# jclass PickupLayer extends MultiPlayerGameLayer implements PickedUpLayerInterface PickupableInterface
# jfield PickupLayer pickedUpLayerInterfaceFactoryInterface destroyed animationInterface
global PickupLayer__sinit = 0:i64
# jsig PickupLayer__clinit -> i64
fn PickupLayer__clinit ()
    returning i64
    if ((deref PickupLayer__sinit) != 0:i64)
        return 0:i64
    PickupLayer__sinit = 1:i64
    (MultiPlayerGameLayer__clinit)
    return 0:i64
# jsig PickupLayer__initFields i64 -> i64
fn PickupLayer__initFields (this)
    returning i64
    let this = (jI this)
    (PickupLayer__uset_pickedUpLayerInterfaceFactoryInterface this (CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickupLayer__uset_animationInterface this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupLayer__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PickupLayer__init_7 (this p_name p_remoteInfo p_total p_pickedUpLayerInterfaceFactoryInterface p_animationInterface p_rectangle p_viewPosition)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_total = (jI p_total)
    let p_pickedUpLayerInterfaceFactoryInterface = (jI p_pickedUpLayerInterfaceFactoryInterface)
    let p_animationInterface = (jI p_animationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    local l_name : i64 = p_name
    local l_remoteInfo : i64 = p_remoteInfo
    local l_total : i64 = p_total
    local l_pickedUpLayerInterfaceFactoryInterface : i64 = p_pickedUpLayerInterfaceFactoryInterface
    local l_animationInterface : i64 = p_animationInterface
    local l_rectangle : i64 = p_rectangle
    local l_viewPosition : i64 = p_viewPosition
    (MultiPlayerGameLayer__init_5 this (deref l_remoteInfo) (jgetf_NONE_ARRAY (BasicGroupFactory__s_getInstance_0)) (deref l_name) (deref l_rectangle) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickupLayer__initFields this)
    (jm_setCollidableInferface_1__hU this (jm_createBehavior_0 (CollidableAlwaysPickupNeverCollideBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerWidth_1__hI this 10:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerHeight_1__hI this 10:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hOO__xPickedUpLayerInterfaceFactoryInterface_Animation this (deref l_pickedUpLayerInterfaceFactoryInterface) (deref l_animationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupLayer__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PickupLayer__new_7 (p_name p_remoteInfo p_total p_pickedUpLayerInterfaceFactoryInterface p_animationInterface p_rectangle p_viewPosition)
    returning i64
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_total = (jI p_total)
    let p_pickedUpLayerInterfaceFactoryInterface = (jI p_pickedUpLayerInterfaceFactoryInterface)
    let p_animationInterface = (jI p_animationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    (PickupLayer__clinit)
    local this : i64 = (jnew (deref jcid_PickupLayer) (deref jsize_PickupLayer))
    (PickupLayer__init_7 (deref this) p_name p_remoteInfo p_total p_pickedUpLayerInterfaceFactoryInterface p_animationInterface p_rectangle p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PickupLayer__m_init_2__pOO__xPickedUpLayerInterfaceFactoryInterface_Animation i64 i64 i64 -> i64
fn PickupLayer__m_init_2__pOO__xPickedUpLayerInterfaceFactoryInterface_Animation (this p_pickedUpLayerInterfaceFactoryInterface p_animationInterface)
    returning i64
    let this = (jI this)
    let p_pickedUpLayerInterfaceFactoryInterface = (jI p_pickedUpLayerInterfaceFactoryInterface)
    let p_animationInterface = (jI p_animationInterface)
    local l_pickedUpLayerInterfaceFactoryInterface : i64 = p_pickedUpLayerInterfaceFactoryInterface
    local l_animationInterface : i64 = p_animationInterface
    (PickupLayer__uset_pickedUpLayerInterfaceFactoryInterface this (deref l_pickedUpLayerInterfaceFactoryInterface))
    (PickupLayer__uset_animationInterface this (deref l_animationInterface))
    (jm_setDestroyed_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupLayer__m_initXYZ_3__pIII i64 i64 i64 i64 -> i64
fn PickupLayer__m_initXYZ_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jm_setPosition_3__hIII this (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PickupLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_viewPosition : i64 = (jm_getViewPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewX : i64 = (jm_getX_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewY : i64 = (jm_getY_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (PickupLayer__uget_animationInterface this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupLayer__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn PickupLayer__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_viewPosition : i64 = (jm_getViewPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewX : i64 = (jm_getX_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewY : i64 = (jm_getY_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (PickupLayer__uget_animationInterface this) (deref l_graphics) (deref l_viewX) (deref l_viewY) 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupLayer__m_getPickedUpLayerInterfaceFactoryInterface_0 i64 -> i64
fn PickupLayer__m_getPickedUpLayerInterfaceFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (PickupLayer__uget_pickedUpLayerInterfaceFactoryInterface this)
# jsig PickupLayer__m_setPickedUp_0 i64 -> i64
fn PickupLayer__m_setPickedUp_0 (this)
    returning i64
    let this = (jI this)
    (jm_setDestroyed_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupLayer__m_isDestroyed_0 i64 -> i64
fn PickupLayer__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    return (PickupLayer__uget_destroyed this)
# jsig PickupLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn PickupLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (PickupLayer__uset_destroyed this (deref l_destroyed))
    if (jt (jm_isDestroyed_0 this))
        (jm_add_1__hO (DestroyedLayerProcessor__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PickupLayer__m_damage_2__pII i64 i64 i64 -> i64
fn PickupLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig PickupLayer__m_getDamage_1__pI i64 i64 -> i64
fn PickupLayer__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig PickupLayer__m_set_1__pO__xGL i64 i64 -> i64
fn PickupLayer__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_openGLSurfaceChangedInterface : i64 = (PickupLayer__uget_animationInterface this)
    (jm_set_1__hO__xGL (deref l_openGLSurfaceChangedInterface) (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

