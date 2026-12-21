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
# jpackage views.generic.basket.mini
# jclass MiniBasketView extends HttpStoreComponentView implements DomNodeInterface
# jfield MiniBasketView logUtil
global MiniBasketView__sinit = 0:i64
# jsig MiniBasketView__clinit -> i64
fn MiniBasketView__clinit ()
    returning i64
    if ((deref MiniBasketView__sinit) != 0:i64)
        return 0:i64
    MiniBasketView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig MiniBasketView__initFields i64 -> i64
fn MiniBasketView__initFields (this)
    returning i64
    let this = (jI this)
    (MiniBasketView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MiniBasketView__init_1 i64 i64 -> i64
fn MiniBasketView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiniBasketView__initFields this)
    return 0:i64
# jsig MiniBasketView__new_1 i64 -> i64
fn MiniBasketView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (MiniBasketView__clinit)
    local this : i64 = (jnew (deref jcid_MiniBasketView) (deref jsize_MiniBasketView))
    (MiniBasketView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MiniBasketView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn MiniBasketView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_basketInterface : i64 = (jm_getBasket_0 (jm_getOrder_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_basketNode : i64 = (jm_createElement_1__hS (deref l_document) (BasketData__sget_BASKET))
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
            (jm_put_4__hSOSU (MiniBasketView__uget_logUtil this) (jgetf_FAILURE (MiniBasketView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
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
# jsig MiniBasketView__m_addDomNodeInterfaces_0 i64 -> i64
fn MiniBasketView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MiniBasketView__m_view_0 i64 -> i64
fn MiniBasketView__m_view_0 (this)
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
            (jm_put_4__hSOSU (MiniBasketView__uget_logUtil this) (jgetf_EXCEPTION (MiniBasketView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

