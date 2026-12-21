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
# jpackage org.allbinary.media.graphics.geography.map.topview
# jclass BasicTopViewGeographicMapCellType extends Object
# jfield BasicTopViewGeographicMapCellType logUtil name cost types
global BasicTopViewGeographicMapCellType__sinit = 0:i64
# jsig BasicTopViewGeographicMapCellType__clinit -> i64
fn BasicTopViewGeographicMapCellType__clinit ()
    returning i64
    if ((deref BasicTopViewGeographicMapCellType__sinit) != 0:i64)
        return 0:i64
    BasicTopViewGeographicMapCellType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicTopViewGeographicMapCellType__initFields i64 -> i64
fn BasicTopViewGeographicMapCellType__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTopViewGeographicMapCellType__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTopViewGeographicMapCellType__s_createType_3__pSII i64 i64 i64 -> i64
fn BasicTopViewGeographicMapCellType__s_createType_3__pSII (p_name p_type p_cost)
    returning i64
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    let p_cost = (jI p_cost)
    (BasicTopViewGeographicMapCellType__clinit)
    local l_name : i64 = p_name
    local l_type : i64 = p_type
    local l_cost : i64 = p_cost
    local l_types : i64 = (BasicArrayListS__new_1 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hI (deref l_types) (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicTopViewGeographicMapCellType__new_3 (deref l_name) (deref l_types) (deref l_cost))
# jsig BasicTopViewGeographicMapCellType__init_3 i64 i64 i64 i64 -> i64
fn BasicTopViewGeographicMapCellType__init_3 (this p_name p_types p_cost)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_types = (jI p_types)
    let p_cost = (jI p_cost)
    local l_name : i64 = p_name
    local l_types : i64 = p_types
    local l_cost : i64 = p_cost
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapCellType__initFields this)
    local l_size : i64 = (jm_size_0 (deref l_types))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_typeArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_typeAsInteger : i64 = 0:i64
    local l_type : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68323 : bool = true
    loop ()
        if (not (deref jfirst_N68323))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68323 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_typeAsInteger = (jm_get_1__hI (deref l_types) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_type = (jm_intValue_0 (deref l_typeAsInteger))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jr_aget (jm_getGeographicMapCellTypeArray_0 (GeographicMapCellTypeFactory__s_getInstance_0)) (deref l_type)) == 0:i64)))
            (RaceTrackGeographicMapCellType__new_4 (deref l_name) (deref l_type) (deref l_cost) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            _;
        (jr_aset (deref l_typeArray) (deref l_index) (deref l_type))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapCellType__uset_name this (deref l_name))
    (BasicTopViewGeographicMapCellType__uset_cost this (deref l_cost))
    (BasicTopViewGeographicMapCellType__uset_types this (deref l_typeArray))
    return 0:i64
# jsig BasicTopViewGeographicMapCellType__new_3 i64 i64 i64 -> i64
fn BasicTopViewGeographicMapCellType__new_3 (p_name p_types p_cost)
    returning i64
    let p_name = (jI p_name)
    let p_types = (jI p_types)
    let p_cost = (jI p_cost)
    (BasicTopViewGeographicMapCellType__clinit)
    local this : i64 = (jnew (deref jcid_BasicTopViewGeographicMapCellType) (deref jsize_BasicTopViewGeographicMapCellType))
    (BasicTopViewGeographicMapCellType__init_3 (deref this) p_name p_types p_cost)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTopViewGeographicMapCellType__m_isType_1__pO__xGeographicMapCellType i64 i64 -> i64
fn BasicTopViewGeographicMapCellType__m_isType_1__pO__xGeographicMapCellType (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    return (jm_hasType_1__hI this (jm_getType_0 (deref l_type)))
# jsig BasicTopViewGeographicMapCellType__m_hasType_1__pI i64 i64 -> i64
fn BasicTopViewGeographicMapCellType__m_hasType_1__pI (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    local l_size : i64 = (jr_alen (BasicTopViewGeographicMapCellType__uget_types this))
    local l_index : i64 = 0:i64
    local jfirst_N68949 : bool = true
    loop ()
        if (not (deref jfirst_N68949))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68949 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (BasicTopViewGeographicMapCellType__uget_types this) (deref l_index)) == (deref l_type))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTopViewGeographicMapCellType__m_getTypes_0 i64 -> i64
fn BasicTopViewGeographicMapCellType__m_getTypes_0 (this)
    returning i64
    let this = (jI this)
    return (BasicTopViewGeographicMapCellType__uget_types this)
# jsig BasicTopViewGeographicMapCellType__m_toString_0 i64 -> i64
fn BasicTopViewGeographicMapCellType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (BasicTopViewGeographicMapCellType__uget_types this))
    local l_index : i64 = 0:i64
    local jfirst_N69276 : bool = true
    loop ()
        if (not (deref jfirst_N69276))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69276 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_append_1__hS (jm_appendint_1__hI (deref l_stringMaker) (jr_aget (BasicTopViewGeographicMapCellType__uget_types this) (deref l_index))) (jgetf_COMMA (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringMaker))

