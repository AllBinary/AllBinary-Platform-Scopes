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
# jpackage org.allbinary.game.part
# jclass MakeCountedPartsSingletonArrayFactory extends Object
# jfield MakeCountedPartsSingletonArrayFactory logUtil list
global MakeCountedPartsSingletonArrayFactory__sinit = 0:i64
global MakeCountedPartsSingletonArrayFactory__sv_instance = 0:i64
# jsig MakeCountedPartsSingletonArrayFactory__sget_instance -> i64
fn MakeCountedPartsSingletonArrayFactory__sget_instance ()
    returning i64
    (MakeCountedPartsSingletonArrayFactory__clinit)
    return (deref MakeCountedPartsSingletonArrayFactory__sv_instance)
# jsig MakeCountedPartsSingletonArrayFactory__sset_instance i64 -> i64
fn MakeCountedPartsSingletonArrayFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (MakeCountedPartsSingletonArrayFactory__clinit)
    MakeCountedPartsSingletonArrayFactory__sv_instance = v
    return v
# jsig MakeCountedPartsSingletonArrayFactory__clinit -> i64
fn MakeCountedPartsSingletonArrayFactory__clinit ()
    returning i64
    if ((deref MakeCountedPartsSingletonArrayFactory__sinit) != 0:i64)
        return 0:i64
    MakeCountedPartsSingletonArrayFactory__sinit = 1:i64
    (Object__clinit)
    MakeCountedPartsSingletonArrayFactory__sv_instance = (MakeCountedPartsSingletonArrayFactory__new_0)
    return 0:i64
# jsig MakeCountedPartsSingletonArrayFactory__initFields i64 -> i64
fn MakeCountedPartsSingletonArrayFactory__initFields (this)
    returning i64
    let this = (jI this)
    (MakeCountedPartsSingletonArrayFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MakeCountedPartsSingletonArrayFactory__uset_list this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MakeCountedPartsSingletonArrayFactory__init_0 i64 -> i64
fn MakeCountedPartsSingletonArrayFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MakeCountedPartsSingletonArrayFactory__initFields this)
# jsig MakeCountedPartsSingletonArrayFactory__new_0 -> i64
fn MakeCountedPartsSingletonArrayFactory__new_0 ()
    returning i64
    (MakeCountedPartsSingletonArrayFactory__clinit)
    local this : i64 = (jnew (deref jcid_MakeCountedPartsSingletonArrayFactory) (deref jsize_MakeCountedPartsSingletonArrayFactory))
    (MakeCountedPartsSingletonArrayFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MakeCountedPartsSingletonArrayFactory__s_getInstance_0 -> i64
fn MakeCountedPartsSingletonArrayFactory__s_getInstance_0 ()
    returning i64
    (MakeCountedPartsSingletonArrayFactory__clinit)
    return (MakeCountedPartsSingletonArrayFactory__sget_instance)
# jsig MakeCountedPartsSingletonArrayFactory__m_getUpdated_1__pA__xPartInterfaceA i64 i64 -> i64
fn MakeCountedPartsSingletonArrayFactory__m_getUpdated_1__pA__xPartInterfaceA (this p_partInterfaceArray)
    returning i64
    let this = (jI this)
    let p_partInterfaceArray = (jI p_partInterfaceArray)
    local l_partInterfaceArray : i64 = p_partInterfaceArray
    (MakeCountedPartsSingletonArrayFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69600 : bool = true
    loop ()
        if (not (deref jfirst_N69600))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69600 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_partInterfaceArray))))))
            break;
        (jm_add_1__hO (MakeCountedPartsSingletonArrayFactory__uget_list this) (jr_aget (deref l_partInterfaceArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_countedBasicArrayList : i64 = (jm_getList_0 (CountedPickedUpLayerInterfaceFactoryPool__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerInterfaceFactoryInterface : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_countedBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69852 : bool = true
    loop ()
        if (not (deref jfirst_N69852))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69852 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_layerInterfaceFactoryInterface = (jr_aget (jgetf_objectArray (deref l_countedBasicArrayList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xCountedLayerInterfaceFactoryPart (MakeCountedPartsSingletonArrayFactory__uget_list this) (CountedLayerInterfaceFactoryPart__new_2 0:i64 (deref l_layerInterfaceFactoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Total Parts: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (MakeCountedPartsSingletonArrayFactory__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Counted: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_countedBasicArrayList)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (MakeCountedPartsSingletonArrayFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newPartInterfaceArray : i64 = (jr_newArray (jm_size_0 (MakeCountedPartsSingletonArrayFactory__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newSize : i64 = (jr_alen (deref l_newPartInterfaceArray))
    local l_index : i64 = 0:i64
    local jfirst_N70455 : bool = true
    loop ()
        if (not (deref jfirst_N70455))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70455 = false
        if (not (jt (jb ((deref l_index) < (deref l_newSize)))))
            break;
        (jr_aset (deref l_newPartInterfaceArray) (deref l_index) (jm_get_1__hI (MakeCountedPartsSingletonArrayFactory__uget_list this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newPartInterfaceArray)

