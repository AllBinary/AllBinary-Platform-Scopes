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
# jpackage org.allbinary.game.layer
# jclass CollidableVehicleBehavior extends CollidableDestroyableDamageableBehavior
# jfield CollidableVehicleBehavior totalImpactVelocity halfImpactVelocityX halfImpactVelocityY
global CollidableVehicleBehavior__sinit = 0:i64
# jsig CollidableVehicleBehavior__clinit -> i64
fn CollidableVehicleBehavior__clinit ()
    returning i64
    if ((deref CollidableVehicleBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableVehicleBehavior__sinit = 1:i64
    (CollidableDestroyableDamageableBehavior__clinit)
    return 0:i64
# jsig CollidableVehicleBehavior__initFields i64 -> i64
fn CollidableVehicleBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableVehicleBehavior__uset_totalImpactVelocity this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableVehicleBehavior__init_1 i64 i64 -> i64
fn CollidableVehicleBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableDestroyableDamageableBehavior__init_1 this (deref l_collidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableVehicleBehavior__initFields this)
    return 0:i64
# jsig CollidableVehicleBehavior__new_1 i64 -> i64
fn CollidableVehicleBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableVehicleBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableVehicleBehavior) (deref jsize_CollidableVehicleBehavior))
    (CollidableVehicleBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableVehicleBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableVehicleBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_collisionTypeFactory : i64 = (CollisionTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_collisionType : i64 = (jm_getCollisionTypeWith_1__hO__xCollidableCompositeLayer (jm_getCollidableInferface_0 (deref l_collidableInterfaceCompositeInterface)) (deref l_ownerLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_collisionType) == (jgetf_PICKUP (deref l_collisionTypeFactory)))))
        local l_collidableDestroyableDamageableLayer : i64 = (deref l_ownerLayer)
        (jm_doPickupLayer_1__hO__xPickedUpLayerInterface (jm_getPickupBehavior_0 (deref l_collidableDestroyableDamageableLayer)) (deref l_collidableInterfaceCompositeInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_collisionType) == (jgetf_COLLISION (deref l_collisionTypeFactory)))))
            (CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_collideVehicle_2__hOO__xCollidableCompositeLayer_VehiclePropertiesCompositeInterface this (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig CollidableVehicleBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableVehicleBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    (ForcedLogUtil__s_log_2__hSO (jr_str "Don't Use Interface Version It Is Slower") this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableVehicleBehavior__m_collideVehicle_2__pOO__xCollidableCompositeLayer_VehiclePropertiesCompositeInterface i64 i64 i64 -> i64
fn CollidableVehicleBehavior__m_collideVehicle_2__pOO__xCollidableCompositeLayer_VehiclePropertiesCompositeInterface (this p_ownerLayer p_vehiclePropertiesCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_vehiclePropertiesCompositeInterface = (jI p_vehiclePropertiesCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_vehiclePropertiesCompositeInterface : i64 = p_vehiclePropertiesCompositeInterface
    local l_ownerVehicleLayerInterface : i64 = (deref l_ownerLayer)
    local l_ownerVehicleProperties : i64 = (jm_getVehicleProperties_0 (deref l_ownerVehicleLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vehicleProperties : i64 = (jm_getVehicleProperties_0 (deref l_vehiclePropertiesCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_impactVelocityX : i64 = (jlsub (jm_getUnscaled_0 (jm_getVelocityXBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_ownerVehicleProperties)))) (jm_getUnscaled_0 (jm_getVelocityXBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_vehicleProperties)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_impactVelocityY : i64 = (jlsub (jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_ownerVehicleProperties)))) (jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_vehicleProperties)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_impactVelocityX) != 0:i64)))
        (CollidableVehicleBehavior__uset_halfImpactVelocityX this (jlshr (deref l_impactVelocityX) 1:i64))
        (jm_addlong_1__hL (jm_getVelocityXBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_ownerVehicleProperties))) (CollidableVehicleBehavior__uget_halfImpactVelocityX this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addlong_1__hL (jm_getVelocityXBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_vehicleProperties))) (CollidableVehicleBehavior__uget_halfImpactVelocityX this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    if (jt (jb ((deref l_impactVelocityY) != 0:i64)))
        (CollidableVehicleBehavior__uset_halfImpactVelocityY this (jlshr (deref l_impactVelocityY) 1:i64))
        (jm_addlong_1__hL (jm_getVelocityYBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_ownerVehicleProperties))) (CollidableVehicleBehavior__uget_halfImpactVelocityY this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addlong_1__hL (jm_getVelocityXBasicDecimalP_0 (jm_getVelocityProperties_0 (deref l_vehicleProperties))) (CollidableVehicleBehavior__uget_halfImpactVelocityY this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    (jm_collideFriction_1__hO__xVehiclePropertiesCompositeInterface this (deref l_ownerVehicleLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_collideFriction_1__hO__xVehiclePropertiesCompositeInterface this (deref l_vehiclePropertiesCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableVehicleBehavior__uset_totalImpactVelocity this (jladd (deref l_impactVelocityX) (deref l_impactVelocityY)))
    return 0:i64
# jsig CollidableVehicleBehavior__m_collideFriction_1__pO__xVehiclePropertiesCompositeInterface i64 i64 -> i64
fn CollidableVehicleBehavior__m_collideFriction_1__pO__xVehiclePropertiesCompositeInterface (this p_vehiclePropertiesCompositeInterface)
    returning i64
    let this = (jI this)
    let p_vehiclePropertiesCompositeInterface = (jI p_vehiclePropertiesCompositeInterface)
    local l_vehiclePropertiesCompositeInterface : i64 = p_vehiclePropertiesCompositeInterface
    local l_vehicleFrictionProperties : i64 = (jm_getVehicleFrictionProperties_0 (jm_getVehicleProperties_0 (deref l_vehiclePropertiesCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_friction_2__hUI (jm_getVehicleFrictionProperties_0 (jm_getVehicleProperties_0 (deref l_vehiclePropertiesCompositeInterface))) (jm_getVelocityProperties_0 (jm_getVehicleProperties_0 (deref l_vehiclePropertiesCompositeInterface))) (jm_getCrashFrictionNominator_0 (deref l_vehicleFrictionProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

