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
# jpackage org.allbinary.media.graphics.geography.map.platform
# jclass BasicPlatormGeographicMapCellType extends Object
# jfield BasicPlatormGeographicMapCellType types
global BasicPlatormGeographicMapCellType__sinit = 0:i64
# jsig BasicPlatormGeographicMapCellType__clinit -> i64
fn BasicPlatormGeographicMapCellType__clinit ()
    returning i64
    if ((deref BasicPlatormGeographicMapCellType__sinit) != 0:i64)
        return 0:i64
    BasicPlatormGeographicMapCellType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicPlatormGeographicMapCellType__initFields i64 -> i64
fn BasicPlatormGeographicMapCellType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlatormGeographicMapCellType__s_createType_1__pI i64 -> i64
fn BasicPlatormGeographicMapCellType__s_createType_1__pI (p_type)
    returning i64
    let p_type = (jI p_type)
    (BasicPlatormGeographicMapCellType__clinit)
    local l_type : i64 = p_type
    local l_types : i64 = (BasicArrayListS__new_1 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_types) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (deref l_type)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicPlatormGeographicMapCellType : i64 = (BasicPlatormGeographicMapCellType__new_1 (deref l_types))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_basicPlatormGeographicMapCellType)
# jsig BasicPlatormGeographicMapCellType__init_1 i64 i64 -> i64
fn BasicPlatormGeographicMapCellType__init_1 (this p_types)
    returning i64
    let this = (jI this)
    let p_types = (jI p_types)
    local l_types : i64 = p_types
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlatormGeographicMapCellType__initFields this)
    local l_size : i64 = (jm_size_0 (deref l_types))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_typeArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_typeAsInteger : i64 = 0:i64
    local l_type : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67208 : bool = true
    loop ()
        if (not (deref jfirst_N67208))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67208 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_typeAsInteger = (jm_get_1__hI (deref l_types) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_type = (jm_intValue_0 (deref l_typeAsInteger))
        if ((deref jexc) != 0:i64)
            break;
        (GeographicMapCellType__new_2 (deref l_type) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_typeArray) (deref l_index) (deref l_type))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlatormGeographicMapCellType__uset_types this (deref l_typeArray))
    return 0:i64
# jsig BasicPlatormGeographicMapCellType__new_1 i64 -> i64
fn BasicPlatormGeographicMapCellType__new_1 (p_types)
    returning i64
    let p_types = (jI p_types)
    (BasicPlatormGeographicMapCellType__clinit)
    local this : i64 = (jnew (deref jcid_BasicPlatormGeographicMapCellType) (deref jsize_BasicPlatormGeographicMapCellType))
    (BasicPlatormGeographicMapCellType__init_1 (deref this) p_types)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPlatormGeographicMapCellType__m_isType_1__pO__xGeographicMapCellType i64 i64 -> i64
fn BasicPlatormGeographicMapCellType__m_isType_1__pO__xGeographicMapCellType (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    return (jm_hasType_1__hI this (jm_getType_0 (deref l_type)))
# jsig BasicPlatormGeographicMapCellType__m_hasType_1__pI i64 i64 -> i64
fn BasicPlatormGeographicMapCellType__m_hasType_1__pI (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    local l_size : i64 = (jr_alen (BasicPlatormGeographicMapCellType__uget_types this))
    local l_index : i64 = 0:i64
    local jfirst_N67657 : bool = true
    loop ()
        if (not (deref jfirst_N67657))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67657 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (BasicPlatormGeographicMapCellType__uget_types this) (deref l_index)) == (deref l_type))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

