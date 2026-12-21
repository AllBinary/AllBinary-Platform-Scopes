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
# jpackage org.allbinary.logic.util.event
# jclass AllBinaryEventCircularPool extends BaseCircularPool
global AllBinaryEventCircularPool__sinit = 0:i64
# jsig AllBinaryEventCircularPool__clinit -> i64
fn AllBinaryEventCircularPool__clinit ()
    returning i64
    if ((deref AllBinaryEventCircularPool__sinit) != 0:i64)
        return 0:i64
    AllBinaryEventCircularPool__sinit = 1:i64
    (BaseCircularPool__clinit)
    return 0:i64
# jsig AllBinaryEventCircularPool__initFields i64 -> i64
fn AllBinaryEventCircularPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryEventCircularPool__init_1 i64 i64 -> i64
fn AllBinaryEventCircularPool__init_1 (this p_max)
    returning i64
    let this = (jI this)
    let p_max = (jI p_max)
    local l_max : i64 = p_max
    (BaseCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryEventCircularPool__initFields this)
    (AllBinaryEventCircularPool__uset_OBJECT_ARRAY this (jr_newArray (deref l_max)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryEventCircularPool__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (deref l_max)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryEventCircularPool__new_1 i64 -> i64
fn AllBinaryEventCircularPool__new_1 (p_max)
    returning i64
    let p_max = (jI p_max)
    (AllBinaryEventCircularPool__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryEventCircularPool) (deref jsize_AllBinaryEventCircularPool))
    (AllBinaryEventCircularPool__init_1 (deref this) p_max)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryEventCircularPool__m_initAllBinaryEventCircularPool_1__pO__xAllBinaryEventObjectFactoryInterface i64 i64 -> i64
fn AllBinaryEventCircularPool__m_initAllBinaryEventCircularPool_1__pO__xAllBinaryEventObjectFactoryInterface (this p_allBinaryEventObjectFactoryInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryEventObjectFactoryInterface = (jI p_allBinaryEventObjectFactoryInterface)
    local l_allBinaryEventObjectFactoryInterface : i64 = p_allBinaryEventObjectFactoryInterface
    (jm_setIndex_1__hI (AllBinaryEventCircularPool__uget_circularIndexUtil this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_getSize_0 (AllBinaryEventCircularPool__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66453 : bool = true
    loop ()
        if (not (deref jfirst_N66453))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66453 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (AllBinaryEventCircularPool__uget_OBJECT_ARRAY this) (deref l_index) (jm_getInstance_0 (deref l_allBinaryEventObjectFactoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

