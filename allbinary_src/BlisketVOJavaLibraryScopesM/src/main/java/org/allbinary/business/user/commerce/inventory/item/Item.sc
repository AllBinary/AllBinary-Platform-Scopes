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
# jclass Item extends BasicItem implements OrderItemInterface
# jfield Item group tax shippingType shippingCost shippedDate shippingAddress special
global Item__sinit = 0:i64
# jsig Item__clinit -> i64
fn Item__clinit ()
    returning i64
    if ((deref Item__sinit) != 0:i64)
        return 0:i64
    Item__sinit = 1:i64
    (BasicItem__clinit)
    return 0:i64
# jsig Item__initFields i64 -> i64
fn Item__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Item__init_1 i64 i64 -> i64
fn Item__init_1 (this p_itemHashMap)
    returning i64
    let this = (jI this)
    let p_itemHashMap = (jI p_itemHashMap)
    local l_itemHashMap : i64 = p_itemHashMap
    (BasicItem__init_1 this (deref l_itemHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__initFields this)
    (jm_setData_1__hO__xHashMap this (deref l_itemHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Item__new_1 i64 -> i64
fn Item__new_1 (p_itemHashMap)
    returning i64
    let p_itemHashMap = (jI p_itemHashMap)
    (Item__clinit)
    local this : i64 = (jnew (deref jcid_Item) (deref jsize_Item))
    (Item__init_1 (deref this) p_itemHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Item__init_0 i64 -> i64
fn Item__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicItem__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__initFields this)
    local l_EMPTY : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__uset_group this (deref l_EMPTY))
    (Item__uset_tax this (deref l_EMPTY))
    (Item__uset_shippingType this (deref l_EMPTY))
    (Item__uset_shippingCost this (deref l_EMPTY))
    (Item__uset_shippingAddress this (StreetAddress__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Item__new_0 -> i64
fn Item__new_0 ()
    returning i64
    (Item__clinit)
    local this : i64 = (jnew (deref jcid_Item) (deref jsize_Item))
    (Item__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Item__m_setData_1__pO__xHashMap i64 i64 -> i64
fn Item__m_setData_1__pO__xHashMap (this p_itemHashMap)
    returning i64
    let this = (jI this)
    let p_itemHashMap = (jI p_itemHashMap)
    local l_itemHashMap : i64 = p_itemHashMap
    (Item__uset_group this (jm_get_1__hS (deref l_itemHashMap) (ShippingMethodData__sget_GROUP)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__uset_tax this (jm_get_1__hS (deref l_itemHashMap) (OrderHistoryData__sget_TAX)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__uset_shippingType this (jm_get_1__hS (deref l_itemHashMap) (ShippingMethodData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__uset_shippingCost this (jm_get_1__hS (deref l_itemHashMap) (ShippingMethodData__sget_COST)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__uset_shippedDate this (jm_get_1__hS (deref l_itemHashMap) (OrderHistoryData__sget_SHIPPEDDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_itemHashMap) (StreetAddressData__sget_NAME) (jm_get_1__hS (deref l_itemHashMap) (ShippingAddressData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_itemHashMap) (StreetAddressData__sget_STREET) (jm_get_1__hS (deref l_itemHashMap) (ShippingAddressData__sget_STREET)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_itemHashMap) (StreetAddressData__sget_CITY) (jm_get_1__hS (deref l_itemHashMap) (ShippingAddressData__sget_CITY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_itemHashMap) (StreetAddressData__sget_STATE) (jm_get_1__hS (deref l_itemHashMap) (ShippingAddressData__sget_STATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_itemHashMap) (StreetAddressData__sget_CODE) (jm_get_1__hS (deref l_itemHashMap) (ShippingAddressData__sget_CODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_itemHashMap) (StreetAddressData__sget_COUNTRY) (jm_get_1__hS (deref l_itemHashMap) (ShippingAddressData__sget_COUNTRY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Item__uset_shippingAddress this (StreetAddress__new_1 (deref l_itemHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Item__m_setGroup_1__pS i64 i64 -> i64
fn Item__m_setGroup_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Item__uset_group this (deref l_value))
    return 0:i64
# jsig Item__m_setTax_1__pS i64 i64 -> i64
fn Item__m_setTax_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Item__uset_tax this (deref l_value))
    return 0:i64
# jsig Item__m_setShippingType_1__pS i64 i64 -> i64
fn Item__m_setShippingType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Item__uset_shippingType this (deref l_value))
    return 0:i64
# jsig Item__m_setShippingCost_1__pS i64 i64 -> i64
fn Item__m_setShippingCost_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Item__uset_shippingCost this (deref l_value))
    return 0:i64
# jsig Item__m_setShippingAddress_1__pO__xStreetAddress i64 i64 -> i64
fn Item__m_setShippingAddress_1__pO__xStreetAddress (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Item__uset_shippingAddress this (deref l_value))
    return 0:i64
# jsig Item__m_setSpecial_1__pS i64 i64 -> i64
fn Item__m_setSpecial_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Item__uset_special this (deref l_value))
    return 0:i64
# jsig Item__m_getGroup_0 i64 -> i64
fn Item__m_getGroup_0 (this)
    returning i64
    let this = (jI this)
    return (Item__uget_group this)
# jsig Item__m_getTax_0 i64 -> i64
fn Item__m_getTax_0 (this)
    returning i64
    let this = (jI this)
    return (Item__uget_tax this)
# jsig Item__m_getShippingType_0 i64 -> i64
fn Item__m_getShippingType_0 (this)
    returning i64
    let this = (jI this)
    return (Item__uget_shippingType this)
# jsig Item__m_getShippingCost_0 i64 -> i64
fn Item__m_getShippingCost_0 (this)
    returning i64
    let this = (jI this)
    return (Item__uget_shippingCost this)
# jsig Item__m_getShippingAddress_0 i64 -> i64
fn Item__m_getShippingAddress_0 (this)
    returning i64
    let this = (jI this)
    return (Item__uget_shippingAddress this)
# jsig Item__m_getSpecial_0 i64 -> i64
fn Item__m_getSpecial_0 (this)
    returning i64
    let this = (jI this)
    return (Item__uget_special this)
# jsig Item__m_toHashMap_0 i64 -> i64
fn Item__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (BasicItem__m_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ShippingMethodData__sget_GROUP) (Item__uget_group this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_TAX) (Item__uget_tax this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ShippingMethodData__sget_NAME) (Item__uget_shippingType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ShippingMethodData__sget_COST) (Item__uget_shippingCost this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_SHIPPEDDATE) (Item__uget_shippedDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SPECIAL (EntryData__s_getInstance_0)) (Item__uget_special this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)

