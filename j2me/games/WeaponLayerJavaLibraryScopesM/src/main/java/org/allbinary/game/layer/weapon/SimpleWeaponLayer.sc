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
# jpackage org.allbinary.game.layer.weapon
# jclass SimpleWeaponLayer extends WeaponLayer
global SimpleWeaponLayer__sinit = 0:i64
# jsig SimpleWeaponLayer__clinit -> i64
fn SimpleWeaponLayer__clinit ()
    returning i64
    if ((deref SimpleWeaponLayer__sinit) != 0:i64)
        return 0:i64
    SimpleWeaponLayer__sinit = 1:i64
    (WeaponLayer__clinit)
    return 0:i64
# jsig SimpleWeaponLayer__initFields i64 -> i64
fn SimpleWeaponLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleWeaponLayer__s_createDestroyed_0 -> i64
fn SimpleWeaponLayer__s_createDestroyed_0 ()
    returning i64
    (SimpleWeaponLayer__clinit)
    return (jm_getInstanceAnimation_1__hU (jm_getProcedural_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_THIRD_EXPLOSION_RESOURCE (ExplosionResources__s_getInstance_0))) (jm_getInstance_1__hI (NullIndexedAnimationFactory__s_getFactoryInstance_0) 0:i64))
# jsig SimpleWeaponLayer__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SimpleWeaponLayer__init_8 (this p_name p_remoteInfo p_multiPlayerType p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_multiPlayerType = (jI p_multiPlayerType)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_destroyedAnimationInterface = (jI p_destroyedAnimationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    local l_name : i64 = p_name
    local l_remoteInfo : i64 = p_remoteInfo
    local l_multiPlayerType : i64 = p_multiPlayerType
    local l_movement : i64 = p_movement
    local l_animationInterface : i64 = p_animationInterface
    local l_destroyedAnimationInterface : i64 = p_destroyedAnimationInterface
    local l_rectangle : i64 = p_rectangle
    local l_viewPosition : i64 = p_viewPosition
    (WeaponLayer__init_8 this (deref l_name) (deref l_remoteInfo) (deref l_multiPlayerType) (deref l_movement) (deref l_animationInterface) (deref l_destroyedAnimationInterface) (deref l_rectangle) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleWeaponLayer__initFields this)
    (jm_setCollidableInferface_1__hO__xCollidableWeaponBehavior this (CollidableWeaponBehavior__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleWeaponLayer__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SimpleWeaponLayer__new_8 (p_name p_remoteInfo p_multiPlayerType p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition)
    returning i64
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_multiPlayerType = (jI p_multiPlayerType)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_destroyedAnimationInterface = (jI p_destroyedAnimationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    (SimpleWeaponLayer__clinit)
    local this : i64 = (jnew (deref jcid_SimpleWeaponLayer) (deref jsize_SimpleWeaponLayer))
    (SimpleWeaponLayer__init_8 (deref this) p_name p_remoteInfo p_multiPlayerType p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

