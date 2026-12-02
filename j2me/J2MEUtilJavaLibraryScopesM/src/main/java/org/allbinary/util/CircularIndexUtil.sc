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
# jpackage org.allbinary.util
# jclass CircularIndexUtil extends Object
# jfield CircularIndexUtil index lastIndex size
global CircularIndexUtil__sinit = 0:i64
global CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL = 0:i64
# jsig CircularIndexUtil__sget_NULL_CIRCULAR_INDEX_UTIL -> i64
fn CircularIndexUtil__sget_NULL_CIRCULAR_INDEX_UTIL ()
    returning i64
    (CircularIndexUtil__clinit)
    return (deref CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL)
# jsig CircularIndexUtil__sset_NULL_CIRCULAR_INDEX_UTIL i64 -> i64
fn CircularIndexUtil__sset_NULL_CIRCULAR_INDEX_UTIL (v)
    returning i64
    let v = (jI v)
    (CircularIndexUtil__clinit)
    CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL = v
    return v
# jsig CircularIndexUtil__clinit -> i64
fn CircularIndexUtil__clinit ()
    returning i64
    if ((deref CircularIndexUtil__sinit) != 0:i64)
        return 0:i64
    CircularIndexUtil__sinit = 1:i64
    (Object__clinit)
    CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL = (CircularIndexUtil__new_2 0:i64 0:i64)
    return 0:i64
# jsig CircularIndexUtil__initFields i64 -> i64
fn CircularIndexUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CircularIndexUtil__uset_index this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CircularIndexUtil__uset_lastIndex this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CircularIndexUtil__uset_size this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CircularIndexUtil__init_2 i64 i64 i64 -> i64
fn CircularIndexUtil__init_2 (this p_index p_size)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_size = (jI p_size)
    local l_index : i64 = p_index
    local l_size : i64 = p_size
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CircularIndexUtil__initFields this)
    (jm_setSize_1__hI this (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setIndex_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CircularIndexUtil__new_2 i64 i64 -> i64
fn CircularIndexUtil__new_2 (p_index p_size)
    returning i64
    let p_index = (jI p_index)
    let p_size = (jI p_size)
    (CircularIndexUtil__clinit)
    local this : i64 = (jnew (deref jcid_CircularIndexUtil) (deref jsize_CircularIndexUtil))
    (CircularIndexUtil__init_2 (deref this) p_index p_size)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CircularIndexUtil__m_next_0 i64 -> i64
fn CircularIndexUtil__m_next_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((CircularIndexUtil__uget_index this) >= (CircularIndexUtil__uget_lastIndex this))))
        (CircularIndexUtil__uset_index this 0:i64)
        _;
    else
        (CircularIndexUtil__uset_index this (ji ((CircularIndexUtil__uget_index this) + 1:i64)))
        _;
    return (CircularIndexUtil__uget_index this)
# jsig CircularIndexUtil__m_previous_0 i64 -> i64
fn CircularIndexUtil__m_previous_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((CircularIndexUtil__uget_index this) < 1:i64)))
        (CircularIndexUtil__uset_index this (CircularIndexUtil__uget_lastIndex this))
        _;
    else
        (CircularIndexUtil__uset_index this (ji ((CircularIndexUtil__uget_index this) - 1:i64)))
        _;
    return (CircularIndexUtil__uget_index this)
# jsig CircularIndexUtil__m_setIndex_1__pI i64 i64 -> i64
fn CircularIndexUtil__m_setIndex_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    if (jt (jb ((deref l_index) > (CircularIndexUtil__uget_lastIndex this))))
        return 0:i64
    (CircularIndexUtil__uset_index this (deref l_index))
    return 0:i64
# jsig CircularIndexUtil__m_getIndex_0 i64 -> i64
fn CircularIndexUtil__m_getIndex_0 (this)
    returning i64
    let this = (jI this)
    return (CircularIndexUtil__uget_index this)
# jsig CircularIndexUtil__s_createInstance_1__pI i64 -> i64
fn CircularIndexUtil__s_createInstance_1__pI (p_max)
    returning i64
    let p_max = (jI p_max)
    (CircularIndexUtil__clinit)
    local l_max : i64 = p_max
    return (CircularIndexUtil__new_2 0:i64 (deref l_max))
# jsig CircularIndexUtil__s_createInstanceAt_2__pII i64 i64 -> i64
fn CircularIndexUtil__s_createInstanceAt_2__pII (p_index p_max)
    returning i64
    let p_index = (jI p_index)
    let p_max = (jI p_max)
    (CircularIndexUtil__clinit)
    local l_index : i64 = p_index
    local l_max : i64 = p_max
    return (CircularIndexUtil__new_2 (deref l_index) (deref l_max))
# jsig CircularIndexUtil__m_setSize_1__pI i64 i64 -> i64
fn CircularIndexUtil__m_setSize_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    (CircularIndexUtil__uset_size this (deref l_size))
    (CircularIndexUtil__uset_lastIndex this (ji ((deref l_size) - 1:i64)))
    (CircularIndexUtil__uset_index this 0:i64)
    return 0:i64
# jsig CircularIndexUtil__m_getSize_0 i64 -> i64
fn CircularIndexUtil__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (CircularIndexUtil__uget_size this)
# jsig CircularIndexUtil__m_toString_0 i64 -> i64
fn CircularIndexUtil__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_INDEX_LABEL (CommonLabels__s_getInstance_0))) (CircularIndexUtil__uget_index this)) (jr_str "lastIndex: ")) (CircularIndexUtil__uget_lastIndex this)) (jr_str "size: ")) (CircularIndexUtil__uget_size this)))

