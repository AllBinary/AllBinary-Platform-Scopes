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
# jpackage views.generic.inventory
# jclass InventoryColumnUtil extends Object
# jfield InventoryColumnUtil logUtil basicItemData
global InventoryColumnUtil__sinit = 0:i64
global InventoryColumnUtil__sv_instance = 0:i64
# jsig InventoryColumnUtil__sget_instance -> i64
fn InventoryColumnUtil__sget_instance ()
    returning i64
    (InventoryColumnUtil__clinit)
    return (deref InventoryColumnUtil__sv_instance)
# jsig InventoryColumnUtil__sset_instance i64 -> i64
fn InventoryColumnUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (InventoryColumnUtil__clinit)
    InventoryColumnUtil__sv_instance = v
    return v
# jsig InventoryColumnUtil__clinit -> i64
fn InventoryColumnUtil__clinit ()
    returning i64
    if ((deref InventoryColumnUtil__sinit) != 0:i64)
        return 0:i64
    InventoryColumnUtil__sinit = 1:i64
    (Object__clinit)
    InventoryColumnUtil__sv_instance = (InventoryColumnUtil__new_0)
    return 0:i64
# jsig InventoryColumnUtil__initFields i64 -> i64
fn InventoryColumnUtil__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryColumnUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryColumnUtil__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryColumnUtil__init_0 i64 -> i64
fn InventoryColumnUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InventoryColumnUtil__initFields this)
# jsig InventoryColumnUtil__new_0 -> i64
fn InventoryColumnUtil__new_0 ()
    returning i64
    (InventoryColumnUtil__clinit)
    local this : i64 = (jnew (deref jcid_InventoryColumnUtil) (deref jsize_InventoryColumnUtil))
    (InventoryColumnUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryColumnUtil__s_getInstance_0 -> i64
fn InventoryColumnUtil__s_getInstance_0 ()
    returning i64
    (InventoryColumnUtil__clinit)
    return (InventoryColumnUtil__sget_instance)
# jsig InventoryColumnUtil__m_getColumnWhereLike_3__pOSS__xInventoryEntity_String_String i64 i64 i64 i64 -> i64
fn InventoryColumnUtil__m_getColumnWhereLike_3__pOSS__xInventoryEntity_String_String (this p_inventoryEntity p_category p_column)
    returning i64
    let this = (jI this)
    let p_inventoryEntity = (jI p_inventoryEntity)
    let p_category = (jI p_category)
    let p_column = (jI p_column)
    local l_inventoryEntity : i64 = p_inventoryEntity
    local l_category : i64 = p_category
    local l_column : i64 = p_column
    (jm_putF_3__hSOS (InventoryColumnUtil__uget_logUtil this) (jr_concat (jr_str "Start Category: ") (deref l_category)) this (jr_str "getKeywords"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keywords : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vectorOfHashMaps : i64 = (jm_getAllRows_0 (deref l_inventoryEntity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vectorOfHashMaps))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71716 : bool = true
    loop ()
        if (not (deref jfirst_N71716))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71716 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_hashMap : i64 = (jm_get_1__hI (deref l_vectorOfHashMaps) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_CATEGORY (InventoryColumnUtil__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_categoryName)))) and (jt (jm_startsWith_1__hS (deref l_categoryName) (deref l_category))))))
            (jm_add_1__hU (deref l_keywords) (jm_get_1__hS (deref l_hashMap) (deref l_column)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_keywords)

