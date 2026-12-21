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
# jclass DamageWeaponLayer extends WeaponLayer
global DamageWeaponLayer__sinit = 0:i64
# jsig DamageWeaponLayer__clinit -> i64
fn DamageWeaponLayer__clinit ()
    returning i64
    if ((deref DamageWeaponLayer__sinit) != 0:i64)
        return 0:i64
    DamageWeaponLayer__sinit = 1:i64
    (WeaponLayer__clinit)
    return 0:i64
# jsig DamageWeaponLayer__initFields i64 -> i64
fn DamageWeaponLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DamageWeaponLayer__init_11 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn DamageWeaponLayer__init_11 (this p_name p_remoteInfo p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition p_username p_actorSessionId p_id p_multiPlayerType)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_destroyedAnimationInterface = (jI p_destroyedAnimationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    let p_username = (jI p_username)
    let p_actorSessionId = (jI p_actorSessionId)
    let p_id = (jI p_id)
    let p_multiPlayerType = (jI p_multiPlayerType)
    local l_name : i64 = p_name
    local l_remoteInfo : i64 = p_remoteInfo
    local l_movement : i64 = p_movement
    local l_animationInterface : i64 = p_animationInterface
    local l_destroyedAnimationInterface : i64 = p_destroyedAnimationInterface
    local l_rectangle : i64 = p_rectangle
    local l_viewPosition : i64 = p_viewPosition
    local l_username : i64 = p_username
    local l_actorSessionId : i64 = p_actorSessionId
    local l_id : i64 = p_id
    local l_multiPlayerType : i64 = p_multiPlayerType
    (WeaponLayer__init_8 this (deref l_name) (deref l_remoteInfo) (deref l_multiPlayerType) (deref l_movement) (deref l_animationInterface) (deref l_destroyedAnimationInterface) (deref l_rectangle) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DamageWeaponLayer__initFields this)
    (jm_setCollidableInferface_1__hO__xCollidableDamageWeaponBehavior this (CollidableDamageWeaponBehavior__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DamageWeaponLayer__new_11 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn DamageWeaponLayer__new_11 (p_name p_remoteInfo p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition p_username p_actorSessionId p_id p_multiPlayerType)
    returning i64
    let p_name = (jI p_name)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_destroyedAnimationInterface = (jI p_destroyedAnimationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    let p_username = (jI p_username)
    let p_actorSessionId = (jI p_actorSessionId)
    let p_id = (jI p_id)
    let p_multiPlayerType = (jI p_multiPlayerType)
    (DamageWeaponLayer__clinit)
    local this : i64 = (jnew (deref jcid_DamageWeaponLayer) (deref jsize_DamageWeaponLayer))
    (DamageWeaponLayer__init_11 (deref this) p_name p_remoteInfo p_movement p_animationInterface p_destroyedAnimationInterface p_rectangle p_viewPosition p_username p_actorSessionId p_id p_multiPlayerType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

