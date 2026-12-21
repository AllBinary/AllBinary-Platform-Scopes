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
# jpackage org.allbinary.business.user.commerce.inventory.order
# jclass Order extends Object implements OrderInterface Serializable
# jfield Order basket paymentMethod shippingType storeName special id userComment userCancelComment storeComment storeCancelComment
global Order__sinit = 0:i64
# jsig Order__clinit -> i64
fn Order__clinit ()
    returning i64
    if ((deref Order__sinit) != 0:i64)
        return 0:i64
    Order__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Order__initFields i64 -> i64
fn Order__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Order__init_1 i64 i64 -> i64
fn Order__init_1 (this p_basket)
    returning i64
    let this = (jI this)
    let p_basket = (jI p_basket)
    local l_basket : i64 = p_basket
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__initFields this)
    (Order__uset_basket this (deref l_basket))
    (Order__uset_id this 0:i64)
    (Order__uset_shippingType this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Order__new_1 i64 -> i64
fn Order__new_1 (p_basket)
    returning i64
    let p_basket = (jI p_basket)
    (Order__clinit)
    local this : i64 = (jnew (deref jcid_Order) (deref jsize_Order))
    (Order__init_1 (deref this) p_basket)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Order__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn Order__init_6 (this p_storeName p_basket p_id p_shippingType p_special p_paymentMethod)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    let p_basket = (jI p_basket)
    let p_id = (jI p_id)
    let p_shippingType = (jI p_shippingType)
    let p_special = (jI p_special)
    let p_paymentMethod = (jI p_paymentMethod)
    local l_storeName : i64 = p_storeName
    local l_basket : i64 = p_basket
    local l_id : i64 = p_id
    local l_shippingType : i64 = p_shippingType
    local l_special : i64 = p_special
    local l_paymentMethod : i64 = p_paymentMethod
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__initFields this)
    (Order__uset_storeName this (deref l_storeName))
    (Order__uset_basket this (deref l_basket))
    (Order__uset_id this (deref l_id))
    (Order__uset_shippingType this (deref l_shippingType))
    (Order__uset_special this (deref l_special))
    (Order__uset_paymentMethod this (deref l_paymentMethod))
    return 0:i64
# jsig Order__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn Order__new_6 (p_storeName p_basket p_id p_shippingType p_special p_paymentMethod)
    returning i64
    let p_storeName = (jI p_storeName)
    let p_basket = (jI p_basket)
    let p_id = (jI p_id)
    let p_shippingType = (jI p_shippingType)
    let p_special = (jI p_special)
    let p_paymentMethod = (jI p_paymentMethod)
    (Order__clinit)
    local this : i64 = (jnew (deref jcid_Order) (deref jsize_Order))
    (Order__init_6 (deref this) p_storeName p_basket p_id p_shippingType p_special p_paymentMethod)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Order__m_isIdValid_0 i64 -> i64
fn Order__m_isIdValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getId_0 this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (jm_getId_0 this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) == 0:i64)))))) or (jt (jb ((jm_length_0 (jm_getId_0 this)) > (OrderHistoryData__sget_MAXIDLEN))))))) or (jt (jnot (jm_isNumber_1__hO (StringValidationUtil__s_getInstance_0) (jm_getId_0 this)))))))
        return 0:i64
    return 1:i64
# jsig Order__m_isValid_0 i64 -> i64
fn Order__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig Order__m_getIdValidationInfo_0 i64 -> i64
fn Order__m_getIdValidationInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getId_0 this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (jm_getId_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) or (jt (jb ((jm_length_0 (jm_getId_0 this)) > (OrderHistoryData__sget_MAXIDLEN))))))) or (jt (jnot (jm_isNumber_1__hO (StringValidationUtil__s_getInstance_0) (jm_getId_0 this)))))))
        return (jr_concat (jr_concat (jr_str "Please enter a valid order Id < ") (jr_strOfLong (OrderHistoryData__sget_MAXIDLEN))) (jr_str " digits in length.<br>"))
    return (deref l_EMPTY_STRING)
# jsig Order__m_setShippingMethod_1__pS i64 i64 -> i64
fn Order__m_setShippingMethod_1__pS (this p_shippingType)
    returning i64
    let this = (jI this)
    let p_shippingType = (jI p_shippingType)
    local l_shippingType : i64 = p_shippingType
    (Order__uset_shippingType this (deref l_shippingType))
    return 0:i64
# jsig Order__m_setPaymentMethod_1__pS i64 i64 -> i64
fn Order__m_setPaymentMethod_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Order__uset_paymentMethod this (deref l_value))
    return 0:i64
# jsig Order__m_setSpecial_1__pS i64 i64 -> i64
fn Order__m_setSpecial_1__pS (this p_special)
    returning i64
    let this = (jI this)
    let p_special = (jI p_special)
    local l_special : i64 = p_special
    (Order__uset_special this (deref l_special))
    return 0:i64
# jsig Order__m_setId_1__pS i64 i64 -> i64
fn Order__m_setId_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Order__uset_id this (deref l_value))
    return 0:i64
# jsig Order__m_setStoreName_1__pS i64 i64 -> i64
fn Order__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Order__uset_storeName this (deref l_value))
    return 0:i64
# jsig Order__m_setUserComments_1__pS i64 i64 -> i64
fn Order__m_setUserComments_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Order__uset_userComment this (deref l_value))
    return 0:i64
# jsig Order__m_setUserCancelComments_1__pS i64 i64 -> i64
fn Order__m_setUserCancelComments_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Order__uset_userCancelComment this (deref l_value))
    return 0:i64
# jsig Order__m_setStoreComments_1__pS i64 i64 -> i64
fn Order__m_setStoreComments_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Order__uset_storeComment this (deref l_value))
    return 0:i64
# jsig Order__m_setStoreCancelComments_1__pS i64 i64 -> i64
fn Order__m_setStoreCancelComments_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Order__uset_storeCancelComment this (deref l_value))
    return 0:i64
# jsig Order__m_getBasket_0 i64 -> i64
fn Order__m_getBasket_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_basket this)
# jsig Order__m_getShippingMethod_0 i64 -> i64
fn Order__m_getShippingMethod_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_shippingType this)
# jsig Order__m_getPaymentMethod_0 i64 -> i64
fn Order__m_getPaymentMethod_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_paymentMethod this)
# jsig Order__m_getSpecial_0 i64 -> i64
fn Order__m_getSpecial_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_special this)
# jsig Order__m_getId_0 i64 -> i64
fn Order__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_id this)
# jsig Order__m_getStoreName_0 i64 -> i64
fn Order__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_storeName this)
# jsig Order__m_getUserComments_0 i64 -> i64
fn Order__m_getUserComments_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_userComment this)
# jsig Order__m_getUserCancelComments_0 i64 -> i64
fn Order__m_getUserCancelComments_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_userCancelComment this)
# jsig Order__m_getStoreComments_0 i64 -> i64
fn Order__m_getStoreComments_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_storeComment this)
# jsig Order__m_getStoreCancelComments_0 i64 -> i64
fn Order__m_getStoreCancelComments_0 (this)
    returning i64
    let this = (jI this)
    return (Order__uget_storeCancelComment this)
# jsig Order__m_reviewOrder_1__pS i64 i64 -> i64
fn Order__m_reviewOrder_1__pS (this p_paymentMethod)
    returning i64
    let this = (jI this)
    let p_paymentMethod = (jI p_paymentMethod)
    local l_paymentMethod : i64 = p_paymentMethod
    return (jr_str "Create your own Order.reviewOrder")
# jsig Order__m_viewOrder_1__pS i64 i64 -> i64
fn Order__m_viewOrder_1__pS (this p_paymentMethod)
    returning i64
    let this = (jI this)
    let p_paymentMethod = (jI p_paymentMethod)
    local l_paymentMethod : i64 = p_paymentMethod
    return (jr_str "Create your own Order.viewOrder")
# jsig Order__m_emailOrder_3__pSSO__xString_String_StoreFrontInterface i64 i64 i64 i64 -> i64
fn Order__m_emailOrder_3__pSSO__xString_String_StoreFrontInterface (this p_userName p_paymentMethod p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_paymentMethod = (jI p_paymentMethod)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_userName : i64 = p_userName
    local l_paymentMethod : i64 = p_paymentMethod
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    return (jr_str "Create your own Order.emailOrder")
# jsig Order__m_toHashMapOrder_0 i64 -> i64
fn Order__m_toHashMapOrder_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_METHOD) (Order__uget_paymentMethod this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ShippingMethodData__sget_NAME) (Order__uget_shippingType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (Order__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SPECIAL (EntryData__s_getInstance_0)) (Order__uget_special this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderData__sget_ID) (Order__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderData__sget_CUSTOMERCOMMENT) (Order__uget_userComment this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderData__sget_CUSTOMERCANCELCOMMENT) (Order__uget_userCancelComment this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderData__sget_STORECOMMENT) (Order__uget_storeComment this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderData__sget_STORECANCELCOMMENT) (Order__uget_storeCancelComment this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig Order__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn Order__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMapOrder_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (OrderData__sget_ORDER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N75109 : bool = true
    loop ()
        if (not (deref jfirst_N75109))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N75109 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_name : i64 = (jr_aget (deref l_keyArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jm_getNonNull_1__hS (StringUtil__s_getInstance_0) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

