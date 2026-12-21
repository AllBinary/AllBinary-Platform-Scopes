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
# jpackage views.generic.basket
# jclass BasketView extends HttpStoreComponentView implements DomNodeInterface
# jfield BasketView logUtil request
global BasketView__sinit = 0:i64
# jsig BasketView__clinit -> i64
fn BasketView__clinit ()
    returning i64
    if ((deref BasketView__sinit) != 0:i64)
        return 0:i64
    BasketView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig BasketView__initFields i64 -> i64
fn BasketView__initFields (this)
    returning i64
    let this = (jI this)
    (BasketView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketView__init_1 i64 i64 -> i64
fn BasketView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketView__initFields this)
    (BasketView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketView__new_1 i64 -> i64
fn BasketView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (BasketView__clinit)
    local this : i64 = (jnew (deref jcid_BasketView) (deref jsize_BasketView))
    (BasketView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasketView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasketView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_inventoryEntity : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_basketInterface : i64 = (jm_getBasket_0 (jm_getOrder_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_basketNode : i64 = (jm_createElement_1__hS (deref l_document) (BasketData__sget_BASKET))
        if ((deref jexc) != 0:i64)
            break;
        local l_itemsAndNumberInBasket : i64 = (jm_getItems_0 (deref l_basketInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_numberOfResults : i64 = 1:i64
        local l_items : i64 = (jm_keySet_0 (deref l_itemsAndNumberInBasket))
        if ((deref jexc) != 0:i64)
            break;
        local l_productArray : i64 = (jm_toArray_0 (deref l_items))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_productArray))
        local l_index : i64 = 0:i64
        local jfirst_N76447 : bool = true
        loop ()
            if (not (deref jfirst_N76447))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76447 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_product : i64 = (jr_newString1 (jr_aget (deref l_productArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_itemInterface : i64 = (jm_getItem_1__hS (deref l_inventoryEntity) (deref l_product))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_itemInterface) != 0:i64)))
                local l_basicItemView : i64 = (BasicItemView__new_2 (deref l_itemInterface) (BasicArrayListD__new_0))
                if ((deref jexc) != 0:i64)
                    break;
                local l_node : i64 = (jm_toXmlNode_1__hO__xDocument (deref l_basicItemView) (deref l_document))
                if ((deref jexc) != 0:i64)
                    break;
                local l_numberInBasket : i64 = (jm_toString_0 (jm_getNumberOf_1__hS (deref l_basketInterface) (deref l_product)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (BasketData__sget_ITEMTOTALINBASKET) (deref l_numberInBasket)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_itemPrice : i64 = (jm_getPrice_0 (deref l_itemInterface))
                if ((deref jexc) != 0:i64)
                    break;
                local l_itemTotal : i64 = (Money__new_1 (deref l_itemPrice))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_multiply_1__hI (deref l_itemTotal) (jm_intValue_0 (jm_getNumberOf_1__hS (deref l_basketInterface) (deref l_product))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (BasketData__sget_ITEMTOTAL) (jm_toString_0 (deref l_itemTotal))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hO__xNode (deref l_basketNode) (deref l_node))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_putF_3__hSOS (BasketView__uget_logUtil this) (jr_concat (jr_str "Product Failed: ") (deref l_product)) this (jr_str "toXmlNode"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_numberOfResults = (ji ((deref l_numberOfResults) + 1:i64))
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_totalNumberNode : i64 = (jm_createElement_1__hS (deref l_document) (SearchData__sget_TOTAL_NUMBER_ITEMS))
        if ((deref jexc) != 0:i64)
            break;
        local l_totalNumberTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jm_toString_0 (jm_getNumberOfItems_0 (deref l_basketInterface))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_totalNumberNode) (deref l_totalNumberTextNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_totalWeightNode : i64 = (jm_createElement_1__hS (deref l_document) (BasketData__sget_TOTALWEIGHT))
        if ((deref jexc) != 0:i64)
            break;
        local l_totalWeightTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jm_toString_0 (jm_getTotalWeight_0 (deref l_basketInterface))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_totalWeightNode) (deref l_totalWeightTextNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_subTotalNode : i64 = (jm_createElement_1__hS (deref l_document) (BasketData__sget_SUBTOTAL))
        if ((deref jexc) != 0:i64)
            break;
        local l_subTotalTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (jm_toString_0 (jm_getSubTotal_0 (deref l_basketInterface))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_subTotalNode) (deref l_subTotalTextNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_basketNode) (deref l_totalNumberNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_basketNode) (deref l_totalWeightNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_basketNode) (deref l_subTotalNode))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_basketNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasketView__uget_logUtil this) (jgetf_FAILURE (BasketView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketView__m_addDomNodeInterfaces_0 i64 -> i64
fn BasketView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketView__m_view_0 i64 -> i64
fn BasketView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addDomNodeInterfaces_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (HttpStoreComponentView__m_view_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasketView__uget_logUtil this) (jgetf_EXCEPTION (BasketView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

