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
# jpackage org.allbinary.media.graphics.geography.map
# jclass GeographicMapCellTypeFactory extends Object
# jfield GeographicMapCellTypeFactory logUtil geographicMapCellTypeArray
global GeographicMapCellTypeFactory__sinit = 0:i64
global GeographicMapCellTypeFactory__sv_instance = 0:i64
# jsig GeographicMapCellTypeFactory__sget_instance -> i64
fn GeographicMapCellTypeFactory__sget_instance ()
    returning i64
    (GeographicMapCellTypeFactory__clinit)
    return (deref GeographicMapCellTypeFactory__sv_instance)
# jsig GeographicMapCellTypeFactory__sset_instance i64 -> i64
fn GeographicMapCellTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellTypeFactory__clinit)
    GeographicMapCellTypeFactory__sv_instance = v
    return v
# jsig GeographicMapCellTypeFactory__clinit -> i64
fn GeographicMapCellTypeFactory__clinit ()
    returning i64
    if ((deref GeographicMapCellTypeFactory__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellTypeFactory__sinit = 1:i64
    (Object__clinit)
    GeographicMapCellTypeFactory__sv_instance = (GeographicMapCellTypeFactory__new_0)
    return 0:i64
# jsig GeographicMapCellTypeFactory__initFields i64 -> i64
fn GeographicMapCellTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellTypeFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellTypeFactory__uset_geographicMapCellTypeArray this (jr_newArray 512:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellTypeFactory__init_0 i64 -> i64
fn GeographicMapCellTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeographicMapCellTypeFactory__initFields this)
# jsig GeographicMapCellTypeFactory__new_0 -> i64
fn GeographicMapCellTypeFactory__new_0 ()
    returning i64
    (GeographicMapCellTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellTypeFactory) (deref jsize_GeographicMapCellTypeFactory))
    (GeographicMapCellTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellTypeFactory__s_getInstance_0 -> i64
fn GeographicMapCellTypeFactory__s_getInstance_0 ()
    returning i64
    (GeographicMapCellTypeFactory__clinit)
    return (GeographicMapCellTypeFactory__sget_instance)
# jsig GeographicMapCellTypeFactory__m_get_1__pI i64 i64 -> i64
fn GeographicMapCellTypeFactory__m_get_1__pI (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    return (jr_aget (GeographicMapCellTypeFactory__uget_geographicMapCellTypeArray this) (deref l_type))
# jsig GeographicMapCellTypeFactory__m_getGeographicMapCellTypeArray_0 i64 -> i64
fn GeographicMapCellTypeFactory__m_getGeographicMapCellTypeArray_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellTypeFactory__uget_geographicMapCellTypeArray this)
# jsig GeographicMapCellTypeFactory__m_getStartType_0 i64 -> i64
fn GeographicMapCellTypeFactory__m_getStartType_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellTypeFactory__m_getEndType_0 i64 -> i64
fn GeographicMapCellTypeFactory__m_getEndType_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellTypeFactory__m_getEmptyType_0 i64 -> i64
fn GeographicMapCellTypeFactory__m_getEmptyType_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType i64 i64 -> i64
fn GeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType (this p_cellType)
    returning i64
    let this = (jI this)
    let p_cellType = (jI p_cellType)
    local l_cellType : i64 = p_cellType
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

