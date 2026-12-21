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
# jpackage org.allbinary.graphics
# jclass RelativeRelationship extends Object
# jfield RelativeRelationship typesAllowedList x y z
global RelativeRelationship__sinit = 0:i64
global RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP = 0:i64
# jsig RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP -> i64
fn RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP ()
    returning i64
    (RelativeRelationship__clinit)
    return (deref RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP)
# jsig RelativeRelationship__sset_NULL_RELATIVE_RELATIONSHIP i64 -> i64
fn RelativeRelationship__sset_NULL_RELATIVE_RELATIONSHIP (v)
    returning i64
    let v = (jI v)
    (RelativeRelationship__clinit)
    RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP = v
    return v
# jsig RelativeRelationship__clinit -> i64
fn RelativeRelationship__clinit ()
    returning i64
    if ((deref RelativeRelationship__sinit) != 0:i64)
        return 0:i64
    RelativeRelationship__sinit = 1:i64
    (Object__clinit)
    RelativeRelationship__sv_NULL_RELATIVE_RELATIONSHIP = (RelativeRelationship__new_2 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    return 0:i64
# jsig RelativeRelationship__initFields i64 -> i64
fn RelativeRelationship__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RelativeRelationship__init_2 i64 i64 i64 -> i64
fn RelativeRelationship__init_2 (this p_point p_typesAllowedList)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    let p_typesAllowedList = (jI p_typesAllowedList)
    local l_point : i64 = p_point
    local l_typesAllowedList : i64 = p_typesAllowedList
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RelativeRelationship__initFields this)
    (RelativeRelationship__uset_x this (jm_getX_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RelativeRelationship__uset_y this (jm_getY_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RelativeRelationship__uset_z this (jm_getZ_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RelativeRelationship__uset_typesAllowedList this (deref l_typesAllowedList))
    return 0:i64
# jsig RelativeRelationship__new_2 i64 i64 -> i64
fn RelativeRelationship__new_2 (p_point p_typesAllowedList)
    returning i64
    let p_point = (jI p_point)
    let p_typesAllowedList = (jI p_typesAllowedList)
    (RelativeRelationship__clinit)
    local this : i64 = (jnew (deref jcid_RelativeRelationship) (deref jsize_RelativeRelationship))
    (RelativeRelationship__init_2 (deref this) p_point p_typesAllowedList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RelativeRelationship__m_getX_0 i64 -> i64
fn RelativeRelationship__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (RelativeRelationship__uget_x this)
# jsig RelativeRelationship__m_getY_0 i64 -> i64
fn RelativeRelationship__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (RelativeRelationship__uget_y this)
# jsig RelativeRelationship__m_getZ_0 i64 -> i64
fn RelativeRelationship__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (RelativeRelationship__uget_z this)
# jsig RelativeRelationship__m_getTypesAllowedList_0 i64 -> i64
fn RelativeRelationship__m_getTypesAllowedList_0 (this)
    returning i64
    let this = (jI this)
    return (RelativeRelationship__uget_typesAllowedList this)
# jsig RelativeRelationship__m_setTypesAllowedList_1__pO__xBasicArrayList i64 i64 -> i64
fn RelativeRelationship__m_setTypesAllowedList_1__pO__xBasicArrayList (this p_typesAllowedList)
    returning i64
    let this = (jI this)
    let p_typesAllowedList = (jI p_typesAllowedList)
    local l_typesAllowedList : i64 = p_typesAllowedList
    (RelativeRelationship__uset_typesAllowedList this (deref l_typesAllowedList))
    return 0:i64

