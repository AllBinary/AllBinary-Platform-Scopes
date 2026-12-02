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
# jclass VehicleFrictionProperties extends FrictionProperties
# jfield VehicleFrictionProperties TIRE_FRICTION_NOMINATOR BRAKE_FRICTION_NOMINATOR AIR_FRICTION_NOMINATOR CRASH_FRICTION_NOMINATOR
global VehicleFrictionProperties__sinit = 0:i64
# jsig VehicleFrictionProperties__clinit -> i64
fn VehicleFrictionProperties__clinit ()
    returning i64
    if ((deref VehicleFrictionProperties__sinit) != 0:i64)
        return 0:i64
    VehicleFrictionProperties__sinit = 1:i64
    (FrictionProperties__clinit)
    return 0:i64
# jsig VehicleFrictionProperties__initFields i64 -> i64
fn VehicleFrictionProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VehicleFrictionProperties__init_4 i64 i64 i64 i64 i64 -> i64
fn VehicleFrictionProperties__init_4 (this p_tireFriction p_brakeFriction p_airFriction p_crashFriction)
    returning i64
    let this = (jI this)
    let p_tireFriction = (jI p_tireFriction)
    let p_brakeFriction = (jI p_brakeFriction)
    let p_airFriction = (jI p_airFriction)
    let p_crashFriction = (jI p_crashFriction)
    local l_tireFriction : i64 = p_tireFriction
    local l_brakeFriction : i64 = p_brakeFriction
    local l_airFriction : i64 = p_airFriction
    local l_crashFriction : i64 = p_crashFriction
    (FrictionProperties__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VehicleFrictionProperties__initFields this)
    (VehicleFrictionProperties__uset_TIRE_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_tireFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VehicleFrictionProperties__uset_BRAKE_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_brakeFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VehicleFrictionProperties__uset_AIR_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_airFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VehicleFrictionProperties__uset_CRASH_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_crashFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VehicleFrictionProperties__new_4 i64 i64 i64 i64 -> i64
fn VehicleFrictionProperties__new_4 (p_tireFriction p_brakeFriction p_airFriction p_crashFriction)
    returning i64
    let p_tireFriction = (jI p_tireFriction)
    let p_brakeFriction = (jI p_brakeFriction)
    let p_airFriction = (jI p_airFriction)
    let p_crashFriction = (jI p_crashFriction)
    (VehicleFrictionProperties__clinit)
    local this : i64 = (jnew (deref jcid_VehicleFrictionProperties) (deref jsize_VehicleFrictionProperties))
    (VehicleFrictionProperties__init_4 (deref this) p_tireFriction p_brakeFriction p_airFriction p_crashFriction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VehicleFrictionProperties__m_getTireFrictionNominator_0 i64 -> i64
fn VehicleFrictionProperties__m_getTireFrictionNominator_0 (this)
    returning i64
    let this = (jI this)
    return (VehicleFrictionProperties__uget_TIRE_FRICTION_NOMINATOR this)
# jsig VehicleFrictionProperties__m_getBrakeFrictionNominator_0 i64 -> i64
fn VehicleFrictionProperties__m_getBrakeFrictionNominator_0 (this)
    returning i64
    let this = (jI this)
    return (VehicleFrictionProperties__uget_BRAKE_FRICTION_NOMINATOR this)
# jsig VehicleFrictionProperties__m_getAirFrictionNominator_0 i64 -> i64
fn VehicleFrictionProperties__m_getAirFrictionNominator_0 (this)
    returning i64
    let this = (jI this)
    return (VehicleFrictionProperties__uget_AIR_FRICTION_NOMINATOR this)
# jsig VehicleFrictionProperties__m_getCrashFrictionNominator_0 i64 -> i64
fn VehicleFrictionProperties__m_getCrashFrictionNominator_0 (this)
    returning i64
    let this = (jI this)
    return (VehicleFrictionProperties__uget_CRASH_FRICTION_NOMINATOR this)

