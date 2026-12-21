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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass GeographicMapCellPathHistoryInfo extends Object
# jfield GeographicMapCellPathHistoryInfo previousGeographicMapCellPosition previousOnPathGeographicMapCellPosition nextUnvisitedOnPathGeographicMapCellPosition nextOnPathGeographicMapCellPosition nextChosenOnPathGeographicMapCellPosition
global GeographicMapCellPathHistoryInfo__sinit = 0:i64
# jsig GeographicMapCellPathHistoryInfo__clinit -> i64
fn GeographicMapCellPathHistoryInfo__clinit ()
    returning i64
    if ((deref GeographicMapCellPathHistoryInfo__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPathHistoryInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GeographicMapCellPathHistoryInfo__initFields i64 -> i64
fn GeographicMapCellPathHistoryInfo__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellPathHistoryInfo__uset_previousGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPathHistoryInfo__uset_previousOnPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPathHistoryInfo__uset_nextUnvisitedOnPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPathHistoryInfo__uset_nextOnPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPathHistoryInfo__uset_nextChosenOnPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPathHistoryInfo__init_0 i64 -> i64
fn GeographicMapCellPathHistoryInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeographicMapCellPathHistoryInfo__initFields this)
# jsig GeographicMapCellPathHistoryInfo__new_0 -> i64
fn GeographicMapCellPathHistoryInfo__new_0 ()
    returning i64
    (GeographicMapCellPathHistoryInfo__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPathHistoryInfo) (deref jsize_GeographicMapCellPathHistoryInfo))
    (GeographicMapCellPathHistoryInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPathHistoryInfo__m_getPreviousGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_getPreviousGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPathHistoryInfo__uget_previousGeographicMapCellPosition this)
# jsig GeographicMapCellPathHistoryInfo__m_setPreviousGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_setPreviousGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_previousGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_previousGeographicMapCellPosition = (jI p_previousGeographicMapCellPosition)
    local l_previousGeographicMapCellPosition : i64 = p_previousGeographicMapCellPosition
    (GeographicMapCellPathHistoryInfo__uset_previousGeographicMapCellPosition this (deref l_previousGeographicMapCellPosition))
    return 0:i64
# jsig GeographicMapCellPathHistoryInfo__m_getPreviousOnPathGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_getPreviousOnPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPathHistoryInfo__uget_previousOnPathGeographicMapCellPosition this)
# jsig GeographicMapCellPathHistoryInfo__m_setPreviousOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_setPreviousOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_previousOnPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_previousOnPathGeographicMapCellPosition = (jI p_previousOnPathGeographicMapCellPosition)
    local l_previousOnPathGeographicMapCellPosition : i64 = p_previousOnPathGeographicMapCellPosition
    (GeographicMapCellPathHistoryInfo__uset_previousOnPathGeographicMapCellPosition this (deref l_previousOnPathGeographicMapCellPosition))
    return 0:i64
# jsig GeographicMapCellPathHistoryInfo__m_getNextUnvisitedOnPathGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_getNextUnvisitedOnPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPathHistoryInfo__uget_nextUnvisitedOnPathGeographicMapCellPosition this)
# jsig GeographicMapCellPathHistoryInfo__m_setNextUnvisitedOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_setNextUnvisitedOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_nextUnvisitedOnPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_nextUnvisitedOnPathGeographicMapCellPosition = (jI p_nextUnvisitedOnPathGeographicMapCellPosition)
    local l_nextUnvisitedOnPathGeographicMapCellPosition : i64 = p_nextUnvisitedOnPathGeographicMapCellPosition
    (GeographicMapCellPathHistoryInfo__uset_nextUnvisitedOnPathGeographicMapCellPosition this (deref l_nextUnvisitedOnPathGeographicMapCellPosition))
    return 0:i64
# jsig GeographicMapCellPathHistoryInfo__m_getNextOnPathGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_getNextOnPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPathHistoryInfo__uget_nextOnPathGeographicMapCellPosition this)
# jsig GeographicMapCellPathHistoryInfo__m_setNextOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_setNextOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_nextOnPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_nextOnPathGeographicMapCellPosition = (jI p_nextOnPathGeographicMapCellPosition)
    local l_nextOnPathGeographicMapCellPosition : i64 = p_nextOnPathGeographicMapCellPosition
    (GeographicMapCellPathHistoryInfo__uset_nextOnPathGeographicMapCellPosition this (deref l_nextOnPathGeographicMapCellPosition))
    return 0:i64
# jsig GeographicMapCellPathHistoryInfo__m_getNextChosenOnPathGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_getNextChosenOnPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPathHistoryInfo__uget_nextChosenOnPathGeographicMapCellPosition this)
# jsig GeographicMapCellPathHistoryInfo__m_setNextChosenOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellPathHistoryInfo__m_setNextChosenOnPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_nextChosenOnPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_nextChosenOnPathGeographicMapCellPosition = (jI p_nextChosenOnPathGeographicMapCellPosition)
    local l_nextChosenOnPathGeographicMapCellPosition : i64 = p_nextChosenOnPathGeographicMapCellPosition
    (GeographicMapCellPathHistoryInfo__uset_nextChosenOnPathGeographicMapCellPosition this (deref l_nextChosenOnPathGeographicMapCellPosition))
    return 0:i64

