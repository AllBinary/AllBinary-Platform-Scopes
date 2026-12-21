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
# jpackage org.allbinary.layer
# jclass AllBinaryLayerCircularPool extends BaseCircularPool
global AllBinaryLayerCircularPool__sinit = 0:i64
# jsig AllBinaryLayerCircularPool__clinit -> i64
fn AllBinaryLayerCircularPool__clinit ()
    returning i64
    if ((deref AllBinaryLayerCircularPool__sinit) != 0:i64)
        return 0:i64
    AllBinaryLayerCircularPool__sinit = 1:i64
    (BaseCircularPool__clinit)
    return 0:i64
# jsig AllBinaryLayerCircularPool__initFields i64 -> i64
fn AllBinaryLayerCircularPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryLayerCircularPool__init_0 i64 -> i64
fn AllBinaryLayerCircularPool__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerCircularPool__initFields this)
    return 0:i64
# jsig AllBinaryLayerCircularPool__new_0 -> i64
fn AllBinaryLayerCircularPool__new_0 ()
    returning i64
    (AllBinaryLayerCircularPool__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryLayerCircularPool) (deref jsize_AllBinaryLayerCircularPool))
    (AllBinaryLayerCircularPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__pOI__xAllBinaryLayerFactoryInterface_int i64 i64 i64 -> i64
fn AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__pOI__xAllBinaryLayerFactoryInterface_int (this p_allbinaryLayerFactoryInterface p_total)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerFactoryInterface = (jI p_allbinaryLayerFactoryInterface)
    let p_total = (jI p_total)
    local l_allbinaryLayerFactoryInterface : i64 = p_allbinaryLayerFactoryInterface
    local l_total : i64 = p_total
    (AllBinaryLayerCircularPool__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (deref l_total)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerCircularPool__uset_OBJECT_ARRAY this (jr_newArray (deref l_total)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_localIndex : i64 = 0:i64
    local jfirst_N66939 : bool = true
    loop ()
        if (not (deref jfirst_N66939))
            l_localIndex = (ji ((deref l_localIndex) + 1:i64))
            _;
        jfirst_N66939 = false
        if (not (jt (jb ((deref l_localIndex) < (deref l_total)))))
            break;
        (jr_aset (AllBinaryLayerCircularPool__uget_OBJECT_ARRAY this) (deref l_localIndex) (jm_getInstance_0 (deref l_allbinaryLayerFactoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

