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
# jpackage org.allbinary.media.graphics.geography.map.event
# jclass GeographicMapCellPositionEventUtil extends Object
# jfield GeographicMapCellPositionEventUtil geographicMapCellPositionEvent geographicMapCellPositionEventHandler
global GeographicMapCellPositionEventUtil__sinit = 0:i64
# jsig GeographicMapCellPositionEventUtil__clinit -> i64
fn GeographicMapCellPositionEventUtil__clinit ()
    returning i64
    if ((deref GeographicMapCellPositionEventUtil__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPositionEventUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GeographicMapCellPositionEventUtil__initFields i64 -> i64
fn GeographicMapCellPositionEventUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellPositionEventUtil__uset_geographicMapCellPositionEventHandler this (GeographicMapCellPositionEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEventUtil__init_1 i64 i64 -> i64
fn GeographicMapCellPositionEventUtil__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPositionEventUtil__initFields this)
    (GeographicMapCellPositionEventUtil__uset_geographicMapCellPositionEvent this (GeographicMapCellPositionEvent__new_2 (deref l_anyType) (jgetf_NONE (CellPositionFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEventUtil__new_1 i64 -> i64
fn GeographicMapCellPositionEventUtil__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (GeographicMapCellPositionEventUtil__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPositionEventUtil) (deref jsize_GeographicMapCellPositionEventUtil))
    (GeographicMapCellPositionEventUtil__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPositionEventUtil__m_update_1__pO__xGeographicMapCellPositionTracking i64 i64 -> i64
fn GeographicMapCellPositionEventUtil__m_update_1__pO__xGeographicMapCellPositionTracking (this p_geographicMapCellPositionTracking)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPositionTracking = (jI p_geographicMapCellPositionTracking)
    local l_geographicMapCellPositionTracking : i64 = p_geographicMapCellPositionTracking
    (jm_setGeographicMapCellPosition_1__hU (GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent this) (jm_getCurrentGeographicMapCellPosition_0 (deref l_geographicMapCellPositionTracking)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO (GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEventHandler this) (GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEventUtil__m_remove_1__pO__xGeographicMapCellPositionTracking i64 i64 -> i64
fn GeographicMapCellPositionEventUtil__m_remove_1__pO__xGeographicMapCellPositionTracking (this p_geographicMapCellPositionTracking)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPositionTracking = (jI p_geographicMapCellPositionTracking)
    local l_geographicMapCellPositionTracking : i64 = p_geographicMapCellPositionTracking
    (jm_setGeographicMapCellPosition_1__hU (GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent this) (jm_getCurrentGeographicMapCellPosition_0 (deref l_geographicMapCellPositionTracking)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireRemoveEvent_1__hO (GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEventHandler this) (GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

