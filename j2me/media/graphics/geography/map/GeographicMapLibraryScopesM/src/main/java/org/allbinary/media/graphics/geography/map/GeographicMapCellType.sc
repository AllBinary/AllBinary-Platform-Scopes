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
# jclass GeographicMapCellType extends Object
# jfield GeographicMapCellType logUtil type
global GeographicMapCellType__sinit = 0:i64
global GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY = 0:i64
# jsig GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY -> i64
fn GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY ()
    returning i64
    (GeographicMapCellType__clinit)
    return (deref GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY)
# jsig GeographicMapCellType__sset_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY i64 -> i64
fn GeographicMapCellType__sset_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellType__clinit)
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY = v
    return v
global GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE = 0:i64
# jsig GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE -> i64
fn GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE ()
    returning i64
    (GeographicMapCellType__clinit)
    return (deref GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE)
# jsig GeographicMapCellType__sset_NULL_GEOGRAPHIC_MAP_CELL_TYPE i64 -> i64
fn GeographicMapCellType__sset_NULL_GEOGRAPHIC_MAP_CELL_TYPE (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellType__clinit)
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE = v
    return v
# jsig GeographicMapCellType__clinit -> i64
fn GeographicMapCellType__clinit ()
    returning i64
    if ((deref GeographicMapCellType__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellType__sinit = 1:i64
    (Object__clinit)
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY = (jr_newArray 0:i64)
    GeographicMapCellType__sv_NULL_GEOGRAPHIC_MAP_CELL_TYPE = (GeographicMapCellType__new_2 (Integer__sget_MIN_VALUE) 0:i64)
    return 0:i64
# jsig GeographicMapCellType__initFields i64 -> i64
fn GeographicMapCellType__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellType__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellType__init_2 i64 i64 i64 -> i64
fn GeographicMapCellType__init_2 (this p_type p_reset)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    let p_reset = (jI p_reset)
    local l_type : i64 = p_type
    local l_reset : i64 = p_reset
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellType__initFields this)
    (GeographicMapCellType__uset_type this (deref l_type))
    if (jt (jb ((deref l_type) != (Integer__sget_MIN_VALUE))))
        local l_geographicMapCellTypeFactory : i64 = (GeographicMapCellTypeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapCellTypeArray : i64 = (jm_getGeographicMapCellTypeArray_0 (deref l_geographicMapCellTypeFactory))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((jr_aget (deref l_geographicMapCellTypeArray) (deref l_type)) == 0:i64))) or (jt (jb ((deref l_reset) == 1:i64))))))
            (jr_aset (deref l_geographicMapCellTypeArray) (deref l_type) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_reset) != -1:i64)))
                (jthrow (RuntimeException__new_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig GeographicMapCellType__new_2 i64 i64 -> i64
fn GeographicMapCellType__new_2 (p_type p_reset)
    returning i64
    let p_type = (jI p_type)
    let p_reset = (jI p_reset)
    (GeographicMapCellType__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellType) (deref jsize_GeographicMapCellType))
    (GeographicMapCellType__init_2 (deref this) p_type p_reset)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellType__m_getType_0 i64 -> i64
fn GeographicMapCellType__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellType__uget_type this)
# jsig GeographicMapCellType__m_toString_0 i64 -> i64
fn GeographicMapCellType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (GeographicMapCellType__uget_type this)))

