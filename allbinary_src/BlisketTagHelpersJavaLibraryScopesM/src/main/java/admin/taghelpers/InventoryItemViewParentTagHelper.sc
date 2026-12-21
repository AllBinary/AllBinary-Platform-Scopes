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
# jpackage admin.taghelpers
# jclass InventoryItemViewParentTagHelper extends Object
global InventoryItemViewParentTagHelper__sinit = 0:i64
global InventoryItemViewParentTagHelper__sv_instance = 0:i64
# jsig InventoryItemViewParentTagHelper__sget_instance -> i64
fn InventoryItemViewParentTagHelper__sget_instance ()
    returning i64
    (InventoryItemViewParentTagHelper__clinit)
    return (deref InventoryItemViewParentTagHelper__sv_instance)
# jsig InventoryItemViewParentTagHelper__sset_instance i64 -> i64
fn InventoryItemViewParentTagHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (InventoryItemViewParentTagHelper__clinit)
    InventoryItemViewParentTagHelper__sv_instance = v
    return v
# jsig InventoryItemViewParentTagHelper__clinit -> i64
fn InventoryItemViewParentTagHelper__clinit ()
    returning i64
    if ((deref InventoryItemViewParentTagHelper__sinit) != 0:i64)
        return 0:i64
    InventoryItemViewParentTagHelper__sinit = 1:i64
    (Object__clinit)
    InventoryItemViewParentTagHelper__sv_instance = (InventoryItemViewParentTagHelper__new_0)
    return 0:i64
# jsig InventoryItemViewParentTagHelper__initFields i64 -> i64
fn InventoryItemViewParentTagHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InventoryItemViewParentTagHelper__init_0 i64 -> i64
fn InventoryItemViewParentTagHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InventoryItemViewParentTagHelper__initFields this)
# jsig InventoryItemViewParentTagHelper__new_0 -> i64
fn InventoryItemViewParentTagHelper__new_0 ()
    returning i64
    (InventoryItemViewParentTagHelper__clinit)
    local this : i64 = (jnew (deref jcid_InventoryItemViewParentTagHelper) (deref jsize_InventoryItemViewParentTagHelper))
    (InventoryItemViewParentTagHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryItemViewParentTagHelper__s_getInstance_0 -> i64
fn InventoryItemViewParentTagHelper__s_getInstance_0 ()
    returning i64
    (InventoryItemViewParentTagHelper__clinit)
    return (InventoryItemViewParentTagHelper__sget_instance)
# jsig InventoryItemViewParentTagHelper__m_getInventoryItemView_1__pO__xHelperTag i64 i64 -> i64
fn InventoryItemViewParentTagHelper__m_getInventoryItemView_1__pO__xHelperTag (this p_inventoryTag)
    returning i64
    let this = (jI this)
    let p_inventoryTag = (jI p_inventoryTag)
    local l_inventoryTag : i64 = p_inventoryTag
    if (jt (jb ((deref l_inventoryTag) != 0:i64)))
        (jm_checkForValidationViewHelper_1__hU this (jm_getHelper_0 (deref l_inventoryTag)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_validationViewHelper : i64 = (jm_getHelper_0 (deref l_inventoryTag))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_viewObject : i64 = (jm_getViewObject_0 (deref l_validationViewHelper))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_getTypeId_0 (deref l_viewObject)) != (InventoryItemView__sget_TYPE_ID))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Must have "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "InventoryItemView and not: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (jm_getHelper_0 (deref l_inventoryTag))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_viewObject)
    else
        (jthrow (Exception__new_1 (jr_str "Must have parent tag.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InventoryItemViewParentTagHelper__m_getDownloadableInventoryItemView_1__pO__xHelperTag i64 i64 -> i64
fn InventoryItemViewParentTagHelper__m_getDownloadableInventoryItemView_1__pO__xHelperTag (this p_inventoryTag)
    returning i64
    let this = (jI this)
    let p_inventoryTag = (jI p_inventoryTag)
    local l_inventoryTag : i64 = p_inventoryTag
    if (jt (jb ((deref l_inventoryTag) != 0:i64)))
        (jm_checkForValidationViewHelper_1__hU this (jm_getHelper_0 (deref l_inventoryTag)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_validationViewHelper : i64 = (jm_getHelper_0 (deref l_inventoryTag))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_viewObject : i64 = (jm_getViewObject_0 (deref l_validationViewHelper))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_getTypeId_0 (deref l_viewObject)) != (DownloadableInventoryItemView__sget_TYPE_ID))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Must have "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "DownloadableInventoryItemView and not: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (jm_getHelper_0 (deref l_inventoryTag))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_viewObject)
    else
        (jthrow (Exception__new_1 (jr_str "Must have parent tag.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InventoryItemViewParentTagHelper__m_getRequestMapInterface_1__pO__xHelperTag i64 i64 -> i64
fn InventoryItemViewParentTagHelper__m_getRequestMapInterface_1__pO__xHelperTag (this p_inventoryTag)
    returning i64
    let this = (jI this)
    let p_inventoryTag = (jI p_inventoryTag)
    local l_inventoryTag : i64 = p_inventoryTag
    if (jt (jb ((deref l_inventoryTag) != 0:i64)))
        (jm_checkForValidationViewHelper_1__hU this (jm_getHelper_0 (deref l_inventoryTag)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_validationViewHelper : i64 = (jm_getHelper_0 (deref l_inventoryTag))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_viewObject : i64 = (jm_getViewObject_0 (deref l_validationViewHelper))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((jm_getTypeId_0 (deref l_viewObject)) != (InventoryItemView__sget_TYPE_ID)))) and (jt (jb ((jm_getTypeId_0 (deref l_viewObject)) != (DownloadableInventoryItemView__sget_TYPE_ID)))))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Must have "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "specific TYPE_ID and not: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (jm_getHelper_0 (deref l_inventoryTag))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_viewObject)
    else
        (jthrow (Exception__new_1 (jr_str "Must have parent tag.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InventoryItemViewParentTagHelper__m_checkForValidationViewHelper_1__pO__xAny i64 i64 -> i64
fn InventoryItemViewParentTagHelper__m_checkForValidationViewHelper_1__pO__xAny (this p_helperObject)
    returning i64
    let this = (jI this)
    let p_helperObject = (jI p_helperObject)
    local l_helperObject : i64 = p_helperObject
    if (jt (jnot (jb (jisa (jclass (deref l_helperObject)) (deref jcid_ValidationViewHelper)))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Must have "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "ValidationViewHelper"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "and not: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (deref l_helperObject)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

