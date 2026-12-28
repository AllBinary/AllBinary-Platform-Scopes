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
# jpackage org.allbinary.logic.util.cache
# jclass BaseCircularPool extends Object
# jfield BaseCircularPool lockObject circularIndexUtil OBJECT_ARRAY
global BaseCircularPool__sinit = 0:i64
# jsig BaseCircularPool__clinit -> i64
fn BaseCircularPool__clinit ()
    returning i64
    if ((deref BaseCircularPool__sinit) != 0:i64)
        return 0:i64
    BaseCircularPool__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseCircularPool__initFields i64 -> i64
fn BaseCircularPool__initFields (this)
    returning i64
    let this = (jI this)
    (BaseCircularPool__uset_lockObject this (Object__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseCircularPool__uset_circularIndexUtil this (CircularIndexUtil__sget_NULL_CIRCULAR_INDEX_UTIL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseCircularPool__uset_OBJECT_ARRAY this (jgetf_NULL_OBJECT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseCircularPool__init_0 i64 -> i64
fn BaseCircularPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseCircularPool__initFields this)
# jsig BaseCircularPool__new_0 -> i64
fn BaseCircularPool__new_0 ()
    returning i64
    (BaseCircularPool__clinit)
    local this : i64 = (jnew (deref jcid_BaseCircularPool) (deref jsize_BaseCircularPool))
    (BaseCircularPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseCircularPool__m_getNextInstance_0 i64 -> i64
fn BaseCircularPool__m_getNextInstance_0 (this)
    returning i64
    let this = (jI this)
    local l_anyType : i64 = (jr_aget (BaseCircularPool__uget_OBJECT_ARRAY this) (jm_getIndex_0 (BaseCircularPool__uget_circularIndexUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (BaseCircularPool__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_anyType)
# jsig BaseCircularPool__m_init_1__pO__xAllBinaryObjectFactoryInterface i64 i64 -> i64
fn BaseCircularPool__m_init_1__pO__xAllBinaryObjectFactoryInterface (this p_allBinaryObjectFactoryInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryObjectFactoryInterface = (jI p_allBinaryObjectFactoryInterface)
    local l_allBinaryObjectFactoryInterface : i64 = p_allBinaryObjectFactoryInterface
    (jm_setIndex_1__hI (BaseCircularPool__uget_circularIndexUtil this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_getSize_0 (BaseCircularPool__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66369 : bool = true
    loop ()
        if (not (deref jfirst_N66369))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66369 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (BaseCircularPool__uget_OBJECT_ARRAY this) (deref l_index) (jm_getInstance_0 (deref l_allBinaryObjectFactoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseCircularPool__m_getInstance_1__pI i64 i64 -> i64
fn BaseCircularPool__m_getInstance_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (BaseCircularPool__uget_OBJECT_ARRAY this) (deref l_index))

