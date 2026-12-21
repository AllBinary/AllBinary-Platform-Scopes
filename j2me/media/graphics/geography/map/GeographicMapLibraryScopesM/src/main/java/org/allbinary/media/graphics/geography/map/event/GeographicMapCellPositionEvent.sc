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
# jclass GeographicMapCellPositionEvent extends AllBinaryEventObject
# jfield GeographicMapCellPositionEvent geographicMapCellPosition
global GeographicMapCellPositionEvent__sinit = 0:i64
# jsig GeographicMapCellPositionEvent__clinit -> i64
fn GeographicMapCellPositionEvent__clinit ()
    returning i64
    if ((deref GeographicMapCellPositionEvent__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPositionEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig GeographicMapCellPositionEvent__initFields i64 -> i64
fn GeographicMapCellPositionEvent__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellPositionEvent__uset_geographicMapCellPosition this (jgetf_NONE (CellPositionFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEvent__init_2 i64 i64 i64 -> i64
fn GeographicMapCellPositionEvent__init_2 (this p_anyType p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_anyType : i64 = p_anyType
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPositionEvent__initFields this)
    (GeographicMapCellPositionEvent__uset_geographicMapCellPosition this (deref l_geographicMapCellPosition))
    return 0:i64
# jsig GeographicMapCellPositionEvent__new_2 i64 i64 -> i64
fn GeographicMapCellPositionEvent__new_2 (p_anyType p_geographicMapCellPosition)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    (GeographicMapCellPositionEvent__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPositionEvent) (deref jsize_GeographicMapCellPositionEvent))
    (GeographicMapCellPositionEvent__init_2 (deref this) p_anyType p_geographicMapCellPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPositionEvent__m_init_1__pO__xAny i64 i64 -> i64
fn GeographicMapCellPositionEvent__m_init_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_setSource_1__hO__xAny this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEvent__m_setGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn GeographicMapCellPositionEvent__m_setGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (GeographicMapCellPositionEvent__uset_geographicMapCellPosition this (deref l_geographicMapCellPosition))
    return 0:i64
# jsig GeographicMapCellPositionEvent__m_getGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPositionEvent__m_getGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPositionEvent__uget_geographicMapCellPosition this)
# jsig GeographicMapCellPositionEvent__m_toString_0 i64 -> i64
fn GeographicMapCellPositionEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "CellPositionEvent: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AGeographicMapCellPosition: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getGeographicMapCellPosition_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

