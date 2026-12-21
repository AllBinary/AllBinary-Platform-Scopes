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
# jclass OrderHelper extends TagHelper
# jfield OrderHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext request
global OrderHelper__sinit = 0:i64
# jsig OrderHelper__clinit -> i64
fn OrderHelper__clinit ()
    returning i64
    if ((deref OrderHelper__sinit) != 0:i64)
        return 0:i64
    OrderHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig OrderHelper__initFields i64 -> i64
fn OrderHelper__initFields (this)
    returning i64
    let this = (jI this)
    (OrderHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHelper__init_2 i64 i64 i64 -> i64
fn OrderHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHelper__initFields this)
    (OrderHelper__uset_propertiesHashMap this (deref l_propertiesHashMap))
    (OrderHelper__uset_pageContext this (deref l_pageContext))
    (OrderHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_storeName))))
        (OrderHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (OrderHelper__uset_weblisketSession this (WeblisketSession__new_2 (OrderHelper__uget_propertiesHashMap this) (OrderHelper__uget_pageContext this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHelper__new_2 i64 i64 -> i64
fn OrderHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (OrderHelper__clinit)
    local this : i64 = (jnew (deref jcid_OrderHelper) (deref jsize_OrderHelper))
    (OrderHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHelper__m_setPaymentGateway_0 i64 -> i64
fn OrderHelper__m_setPaymentGateway_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentGatewayBoolean : i64 = 0:i64
        local l_orderInterface : i64 = (jm_getOrder_0 (OrderHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        local l_requestPaymentGateway : i64 = (jm_getParameter_1__hS (OrderHelper__uget_request this) (jm_toString_0 (PaymentGatewayData__sget_NAME)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_requestPaymentGateway))))
            (jm_setPaymentMethod_1__hS (OrderHelper__uget_weblisketSession this) (deref l_requestPaymentGateway))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPaymentMethod_1__hS (deref l_orderInterface) (deref l_requestPaymentGateway))
            if ((deref jexc) != 0:i64)
                break;
            l_paymentGatewayBoolean = 1:i64
            _;
        local l_paymentGatewayEntityInterface : i64 = (PaymentGatewayEntityFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentTypeVector : i64 = (jm_findPaymentTypeVectorByStore_1__hS (deref l_paymentGatewayEntityInterface) (jm_getStoreName_0 (OrderHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_paymentTypeVector)) == 1:i64)))
            local l_paymentType : i64 = (jm_get_1__hI (deref l_paymentTypeVector) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_paymentGatewayInterface : i64 = (jm_getPaymentGatewayInterface_2__hSO__xString_BasicPaymentType (deref l_paymentGatewayEntityInterface) (jm_getStoreName_0 (OrderHelper__uget_weblisketSession this)) (deref l_paymentType))
            if ((deref jexc) != 0:i64)
                break;
            local l_paymentGateway : i64 = (jm_getName_0 (deref l_paymentGatewayInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPaymentMethod_1__hS (OrderHelper__uget_weblisketSession this) (deref l_paymentGateway))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPaymentMethod_1__hS (deref l_orderInterface) (deref l_paymentGateway))
            if ((deref jexc) != 0:i64)
                break;
            l_paymentGatewayBoolean = 1:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Successfully set PaymentGateway Order: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (deref l_orderInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPaymentMethod_0 (deref l_orderInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (OrderHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "setPaymentGateway()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_paymentGatewayBoolean)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Failed to set PaymentGateway for Order: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            loop ()
                local l_orderInterface : i64 = (jm_getOrder_0 (OrderHelper__uget_weblisketSession this))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_orderInterface) != 0:i64)))
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (deref l_orderInterface)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPaymentMethod_0 (deref l_orderInterface)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_ex : i64 = (deref jexc)
                jexc = 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " Exception Getting"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (OrderHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "setPaymentGateway()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHelper__m_process_0 i64 -> i64
fn OrderHelper__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_order : i64 = (jm_getOrder_0 (OrderHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setStoreName_1__hS (deref l_order) (jm_getName_0 (OrderHelper__uget_storeFrontInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_process_2__hSO__xString_Order (OrderProcessorUtil__s_getInstance_0) (jm_getUserName_0 (OrderHelper__uget_weblisketSession this)) (deref l_order))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderHelper__uget_logUtil this) (jr_concat (jr_str "Successfully Processed Order: ") (deref l_result)) this (jr_str "processOrder()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Failed to Process Order: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (jm_getOrder_0 (OrderHelper__uget_weblisketSession this))))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_ex : i64 = (deref jexc)
            jexc = 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Exception Getting Id"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_error : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderHelper__uget_logUtil this) (jgetf_EXCEPTION (OrderHelper__uget_commonStrings this)) this (jgetf_PROCESS (OrderHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

