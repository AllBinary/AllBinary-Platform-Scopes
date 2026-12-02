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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass RaceTrackFrictionProperties extends Object
# jfield RaceTrackFrictionProperties ROAD_FRICTION_NOMINATOR GROUND_FRICTION_NOMINATOR
global RaceTrackFrictionProperties__sinit = 0:i64
# jsig RaceTrackFrictionProperties__clinit -> i64
fn RaceTrackFrictionProperties__clinit ()
    returning i64
    if ((deref RaceTrackFrictionProperties__sinit) != 0:i64)
        return 0:i64
    RaceTrackFrictionProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RaceTrackFrictionProperties__initFields i64 -> i64
fn RaceTrackFrictionProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackFrictionProperties__init_2 i64 i64 i64 -> i64
fn RaceTrackFrictionProperties__init_2 (this p_roadFriction p_groundFriction)
    returning i64
    let this = (jI this)
    let p_roadFriction = (jI p_roadFriction)
    let p_groundFriction = (jI p_groundFriction)
    local l_roadFriction : i64 = p_roadFriction
    local l_groundFriction : i64 = p_groundFriction
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackFrictionProperties__initFields this)
    (RaceTrackFrictionProperties__uset_ROAD_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_roadFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackFrictionProperties__uset_GROUND_FRICTION_NOMINATOR this (ji ((FrictionData__s_getFrictionDenominator_0) - (deref l_groundFriction))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackFrictionProperties__new_2 i64 i64 -> i64
fn RaceTrackFrictionProperties__new_2 (p_roadFriction p_groundFriction)
    returning i64
    let p_roadFriction = (jI p_roadFriction)
    let p_groundFriction = (jI p_groundFriction)
    (RaceTrackFrictionProperties__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackFrictionProperties) (deref jsize_RaceTrackFrictionProperties))
    (RaceTrackFrictionProperties__init_2 (deref this) p_roadFriction p_groundFriction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackFrictionProperties__m_getRoadFrictionNominator_0 i64 -> i64
fn RaceTrackFrictionProperties__m_getRoadFrictionNominator_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackFrictionProperties__uget_ROAD_FRICTION_NOMINATOR this)
# jsig RaceTrackFrictionProperties__m_getGroundFrictionNominator_0 i64 -> i64
fn RaceTrackFrictionProperties__m_getGroundFrictionNominator_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackFrictionProperties__uget_GROUND_FRICTION_NOMINATOR this)

