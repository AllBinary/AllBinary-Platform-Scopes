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
# jpackage org.allbinary.business.user.commerce.inventory.item
# jclass ItemView extends Object
# jfield ItemView itemInterface vector
global ItemView__sinit = 0:i64
# jsig ItemView__clinit -> i64
fn ItemView__clinit ()
    returning i64
    if ((deref ItemView__sinit) != 0:i64)
        return 0:i64
    ItemView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ItemView__initFields i64 -> i64
fn ItemView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemView__init_2 i64 i64 i64 -> i64
fn ItemView__init_2 (this p_itemInterface p_vector)
    returning i64
    let this = (jI this)
    let p_itemInterface = (jI p_itemInterface)
    let p_vector = (jI p_vector)
    local l_itemInterface : i64 = p_itemInterface
    local l_vector : i64 = p_vector
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ItemView__initFields this)
    (ItemView__uset_itemInterface this (deref l_itemInterface))
    (ItemView__uset_vector this (deref l_vector))
    return 0:i64
# jsig ItemView__new_2 i64 i64 -> i64
fn ItemView__new_2 (p_itemInterface p_vector)
    returning i64
    let p_itemInterface = (jI p_itemInterface)
    let p_vector = (jI p_vector)
    (ItemView__clinit)
    local this : i64 = (jnew (deref jcid_ItemView) (deref jsize_ItemView))
    (ItemView__init_2 (deref this) p_itemInterface p_vector)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ItemView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ItemView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 (ItemView__uget_itemInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (ItemData__sget_ITEM))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicItemView : i64 = (BasicItemView__new_2 (ItemView__uget_itemInterface this) (ItemView__uget_vector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_basicItemView) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_nameArray))
    local l_index : i64 = 0:i64
    local jfirst_N70714 : bool = true
    loop ()
        if (not (deref jfirst_N70714))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70714 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_name : i64 = (jr_aget (deref l_nameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jm_getNonNull_1__hS (deref l_stringUtil) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_shippingAddressNode : i64 = (jm_createElement_1__hS (deref l_document) (StreetAddressData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_shippingAddressNode) (jm_toXmlNode_1__hO__xDocument (jm_getShippingAddress_0 (ItemView__uget_itemInterface this)) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

