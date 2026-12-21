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
# jclass VehicleProperties extends Object
# jfield VehicleProperties velocityProperties vehicleFrictionProperties
global VehicleProperties__sinit = 0:i64
# jsig VehicleProperties__clinit -> i64
fn VehicleProperties__clinit ()
    returning i64
    if ((deref VehicleProperties__sinit) != 0:i64)
        return 0:i64
    VehicleProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VehicleProperties__initFields i64 -> i64
fn VehicleProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VehicleProperties__init_2 i64 i64 i64 -> i64
fn VehicleProperties__init_2 (this p_velocityProperties p_vehicleFrictionProperties)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_vehicleFrictionProperties = (jI p_vehicleFrictionProperties)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_vehicleFrictionProperties : i64 = p_vehicleFrictionProperties
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VehicleProperties__initFields this)
    (VehicleProperties__uset_velocityProperties this (deref l_velocityProperties))
    (VehicleProperties__uset_vehicleFrictionProperties this (deref l_vehicleFrictionProperties))
    return 0:i64
# jsig VehicleProperties__new_2 i64 i64 -> i64
fn VehicleProperties__new_2 (p_velocityProperties p_vehicleFrictionProperties)
    returning i64
    let p_velocityProperties = (jI p_velocityProperties)
    let p_vehicleFrictionProperties = (jI p_vehicleFrictionProperties)
    (VehicleProperties__clinit)
    local this : i64 = (jnew (deref jcid_VehicleProperties) (deref jsize_VehicleProperties))
    (VehicleProperties__init_2 (deref this) p_velocityProperties p_vehicleFrictionProperties)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VehicleProperties__m_getVehicleFrictionProperties_0 i64 -> i64
fn VehicleProperties__m_getVehicleFrictionProperties_0 (this)
    returning i64
    let this = (jI this)
    return (VehicleProperties__uget_vehicleFrictionProperties this)
# jsig VehicleProperties__m_setVehicleFrictionProperties_1__pO__xVehicleFrictionProperties i64 i64 -> i64
fn VehicleProperties__m_setVehicleFrictionProperties_1__pO__xVehicleFrictionProperties (this p_vehicleFrictionProperties)
    returning i64
    let this = (jI this)
    let p_vehicleFrictionProperties = (jI p_vehicleFrictionProperties)
    local l_vehicleFrictionProperties : i64 = p_vehicleFrictionProperties
    (VehicleProperties__uset_vehicleFrictionProperties this (deref l_vehicleFrictionProperties))
    return 0:i64
# jsig VehicleProperties__m_getVelocityProperties_0 i64 -> i64
fn VehicleProperties__m_getVelocityProperties_0 (this)
    returning i64
    let this = (jI this)
    return (VehicleProperties__uget_velocityProperties this)

