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
# jclass RaceTrackInfo extends Object
# jfield RaceTrackInfo id name raceTrackFrictionProperties foregroundBasicColor backgroundBasicColor qualifyTime worstContinuePosition totalLaps
global RaceTrackInfo__sinit = 0:i64
# jsig RaceTrackInfo__clinit -> i64
fn RaceTrackInfo__clinit ()
    returning i64
    if ((deref RaceTrackInfo__sinit) != 0:i64)
        return 0:i64
    RaceTrackInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RaceTrackInfo__initFields i64 -> i64
fn RaceTrackInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackInfo__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RaceTrackInfo__init_8 (this p_id p_name p_raceTrackFrictionProperties p_foregroundBasicColor p_backgroundBasicColor p_qualifyTime p_worstContinuePosition p_totalLaps)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_raceTrackFrictionProperties = (jI p_raceTrackFrictionProperties)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_qualifyTime = (jI p_qualifyTime)
    let p_worstContinuePosition = (jI p_worstContinuePosition)
    let p_totalLaps = (jI p_totalLaps)
    local l_id : i64 = p_id
    local l_name : i64 = p_name
    local l_raceTrackFrictionProperties : i64 = p_raceTrackFrictionProperties
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_qualifyTime : i64 = p_qualifyTime
    local l_worstContinuePosition : i64 = p_worstContinuePosition
    local l_totalLaps : i64 = p_totalLaps
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackInfo__initFields this)
    (RaceTrackInfo__uset_id this (deref l_id))
    (RaceTrackInfo__uset_name this (deref l_name))
    (RaceTrackInfo__uset_raceTrackFrictionProperties this (deref l_raceTrackFrictionProperties))
    (RaceTrackInfo__uset_backgroundBasicColor this (deref l_backgroundBasicColor))
    (RaceTrackInfo__uset_foregroundBasicColor this (deref l_foregroundBasicColor))
    (RaceTrackInfo__uset_qualifyTime this (deref l_qualifyTime))
    (RaceTrackInfo__uset_worstContinuePosition this (deref l_worstContinuePosition))
    (RaceTrackInfo__uset_totalLaps this (deref l_totalLaps))
    return 0:i64
# jsig RaceTrackInfo__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RaceTrackInfo__new_8 (p_id p_name p_raceTrackFrictionProperties p_foregroundBasicColor p_backgroundBasicColor p_qualifyTime p_worstContinuePosition p_totalLaps)
    returning i64
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_raceTrackFrictionProperties = (jI p_raceTrackFrictionProperties)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_qualifyTime = (jI p_qualifyTime)
    let p_worstContinuePosition = (jI p_worstContinuePosition)
    let p_totalLaps = (jI p_totalLaps)
    (RaceTrackInfo__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackInfo) (deref jsize_RaceTrackInfo))
    (RaceTrackInfo__init_8 (deref this) p_id p_name p_raceTrackFrictionProperties p_foregroundBasicColor p_backgroundBasicColor p_qualifyTime p_worstContinuePosition p_totalLaps)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackInfo__m_getId_0 i64 -> i64
fn RaceTrackInfo__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_id this)
# jsig RaceTrackInfo__m_setId_1__pO__xInteger i64 i64 -> i64
fn RaceTrackInfo__m_setId_1__pO__xInteger (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (RaceTrackInfo__uset_id this (deref l_id))
    return 0:i64
# jsig RaceTrackInfo__m_getName_0 i64 -> i64
fn RaceTrackInfo__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_name this)
# jsig RaceTrackInfo__m_setName_1__pS i64 i64 -> i64
fn RaceTrackInfo__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (RaceTrackInfo__uset_name this (deref l_name))
    return 0:i64
# jsig RaceTrackInfo__m_getQualifyTime_0 i64 -> i64
fn RaceTrackInfo__m_getQualifyTime_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_qualifyTime this)
# jsig RaceTrackInfo__m_setQualifyTime_1__pI i64 i64 -> i64
fn RaceTrackInfo__m_setQualifyTime_1__pI (this p_qualifyTime)
    returning i64
    let this = (jI this)
    let p_qualifyTime = (jI p_qualifyTime)
    local l_qualifyTime : i64 = p_qualifyTime
    (RaceTrackInfo__uset_qualifyTime this (deref l_qualifyTime))
    return 0:i64
# jsig RaceTrackInfo__m_getWorstContinuePosition_0 i64 -> i64
fn RaceTrackInfo__m_getWorstContinuePosition_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_worstContinuePosition this)
# jsig RaceTrackInfo__m_setWorstContinuePosition_1__pI i64 i64 -> i64
fn RaceTrackInfo__m_setWorstContinuePosition_1__pI (this p_worstContinuePosition)
    returning i64
    let this = (jI this)
    let p_worstContinuePosition = (jI p_worstContinuePosition)
    local l_worstContinuePosition : i64 = p_worstContinuePosition
    (RaceTrackInfo__uset_worstContinuePosition this (deref l_worstContinuePosition))
    return 0:i64
# jsig RaceTrackInfo__m_getTotalLaps_0 i64 -> i64
fn RaceTrackInfo__m_getTotalLaps_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_totalLaps this)
# jsig RaceTrackInfo__m_setTotalLaps_1__pI i64 i64 -> i64
fn RaceTrackInfo__m_setTotalLaps_1__pI (this p_totalLaps)
    returning i64
    let this = (jI this)
    let p_totalLaps = (jI p_totalLaps)
    local l_totalLaps : i64 = p_totalLaps
    (RaceTrackInfo__uset_totalLaps this (deref l_totalLaps))
    return 0:i64
# jsig RaceTrackInfo__m_getForegroundBasicColor_0 i64 -> i64
fn RaceTrackInfo__m_getForegroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_foregroundBasicColor this)
# jsig RaceTrackInfo__m_setForegroundBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn RaceTrackInfo__m_setForegroundBasicColor_1__pO__xBasicColor (this p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (RaceTrackInfo__uset_foregroundBasicColor this (deref l_foregroundBasicColor))
    return 0:i64
# jsig RaceTrackInfo__m_getBackgroundBasicColor_0 i64 -> i64
fn RaceTrackInfo__m_getBackgroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_backgroundBasicColor this)
# jsig RaceTrackInfo__m_setBackgroundBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn RaceTrackInfo__m_setBackgroundBasicColor_1__pO__xBasicColor (this p_backgroundBasicColor)
    returning i64
    let this = (jI this)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    (RaceTrackInfo__uset_backgroundBasicColor this (deref l_backgroundBasicColor))
    return 0:i64
# jsig RaceTrackInfo__m_getRaceTrackFrictionProperties_0 i64 -> i64
fn RaceTrackInfo__m_getRaceTrackFrictionProperties_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackInfo__uget_raceTrackFrictionProperties this)
# jsig RaceTrackInfo__m_setRaceTrackFrictionProperties_1__pO__xRaceTrackFrictionProperties i64 i64 -> i64
fn RaceTrackInfo__m_setRaceTrackFrictionProperties_1__pO__xRaceTrackFrictionProperties (this p_raceTrackFrictionProperties)
    returning i64
    let this = (jI this)
    let p_raceTrackFrictionProperties = (jI p_raceTrackFrictionProperties)
    local l_raceTrackFrictionProperties : i64 = p_raceTrackFrictionProperties
    (RaceTrackInfo__uset_raceTrackFrictionProperties this (deref l_raceTrackFrictionProperties))
    return 0:i64

