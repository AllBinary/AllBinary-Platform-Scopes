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
# jpackage org.allbinary.business.user.commerce.inventory.basket
# jclass BasketReview extends Object
# jfield BasketReview items
global BasketReview__sinit = 0:i64
# jsig BasketReview__clinit -> i64
fn BasketReview__clinit ()
    returning i64
    if ((deref BasketReview__sinit) != 0:i64)
        return 0:i64
    BasketReview__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasketReview__initFields i64 -> i64
fn BasketReview__initFields (this)
    returning i64
    let this = (jI this)
    (BasketReview__uset_items this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketReview__init_0 i64 -> i64
fn BasketReview__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketReview__initFields this)
    return 0:i64
# jsig BasketReview__new_0 -> i64
fn BasketReview__new_0 ()
    returning i64
    (BasketReview__clinit)
    local this : i64 = (jnew (deref jcid_BasketReview) (deref jsize_BasketReview))
    (BasketReview__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasketReview__m_isValid_0 i64 -> i64
fn BasketReview__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig BasketReview__m_addItem_1__pO__xItem i64 i64 -> i64
fn BasketReview__m_addItem_1__pO__xItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    (jm_add_1__hO__xItem (BasketReview__uget_items this) (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketReview__m_getItems_0 i64 -> i64
fn BasketReview__m_getItems_0 (this)
    returning i64
    let this = (jI this)
    return (BasketReview__uget_items this)
# jsig BasketReview__m_removeItem_1__pS i64 i64 -> i64
fn BasketReview__m_removeItem_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_itemArray : i64 = (jm_toArray_0 (BasketReview__uget_items this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_itemArray))
    local l_index : i64 = 0:i64
    local jfirst_N73337 : bool = true
    loop ()
        if (not (deref jfirst_N73337))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73337 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jr_aget (deref l_itemArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getId_0 (deref l_item)) (deref l_id)) == 0:i64)))
            (jm_remove_1__hO__xItem (BasketReview__uget_items this) (deref l_item))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketReview__m_adjustItem_2__pSS i64 i64 i64 -> i64
fn BasketReview__m_adjustItem_2__pSS (this p_id p_num)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_num = (jI p_num)
    local l_id : i64 = p_id
    local l_num : i64 = p_num
    local l_itemArray : i64 = (jm_toArray_0 (BasketReview__uget_items this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_itemArray))
    local l_index : i64 = 0:i64
    local jfirst_N73708 : bool = true
    loop ()
        if (not (deref jfirst_N73708))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73708 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jr_aget (deref l_itemArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getId_0 (deref l_item)) (deref l_id)) == 0:i64)))
            (jm_setNumber_1__hS (deref l_item) (deref l_num))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketReview__m_getTotalWeight_0 i64 -> i64
fn BasketReview__m_getTotalWeight_0 (this)
    returning i64
    let this = (jI this)
    local l_weightFloat : i64 = (jd 0.0:f64)
    local l_itemArray : i64 = (jm_toArray_0 (BasketReview__uget_items this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_itemArray))
    local l_index : i64 = 0:i64
    local jfirst_N74120 : bool = true
    loop ()
        if (not (deref jfirst_N74120))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74120 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jr_aget (deref l_itemArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_weightFloat = (jd2f (jd ((jf (deref l_weightFloat)) + (jf (jm_floatValue_0 (Float__new_1 (jm_getWeight_0 (deref l_item))))))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (Float__new_1 (deref l_weightFloat)))
# jsig BasketReview__m_getNumberOfItems_0 i64 -> i64
fn BasketReview__m_getNumberOfItems_0 (this)
    returning i64
    let this = (jI this)
    return (Integer__new_1 (jm_size_0 (BasketReview__uget_items this)))
# jsig BasketReview__m_getIds_0 i64 -> i64
fn BasketReview__m_getIds_0 (this)
    returning i64
    let this = (jI this)
    local l_idSet : i64 = (HashSet__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_itemArray : i64 = (jm_toArray_0 (BasketReview__uget_items this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_itemArray))
    local l_index : i64 = 0:i64
    local jfirst_N74585 : bool = true
    loop ()
        if (not (deref jfirst_N74585))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74585 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jr_aget (deref l_itemArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_idSet) (jm_getId_0 (deref l_item)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_idSet)
# jsig BasketReview__m_getNumberOf_1__pS i64 i64 -> i64
fn BasketReview__m_getNumberOf_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_itemArray : i64 = (jm_toArray_0 (BasketReview__uget_items this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_itemArray))
    local l_index : i64 = 0:i64
    local jfirst_N74915 : bool = true
    loop ()
        if (not (deref jfirst_N74915))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74915 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jr_aget (deref l_itemArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getId_0 (deref l_item)) (deref l_id)) == 0:i64)))
            return (Integer__new_1 (jm_getNumber_0 (deref l_item)))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Integer__new_1 0:i64)
# jsig BasketReview__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasketReview__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (BasketData__sget_BASKET))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_itemArray : i64 = (jm_toArray_0 (BasketReview__uget_items this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_itemArray))
    local l_index : i64 = 0:i64
    local jfirst_N75377 : bool = true
    loop ()
        if (not (deref jfirst_N75377))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75377 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jr_aget (deref l_itemArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (ItemView__new_2 (deref l_item) (BasicArrayListD__new_0)) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

