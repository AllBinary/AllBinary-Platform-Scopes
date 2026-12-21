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
# jpackage views.admin.payment.gateway
# jclass GatewayView extends PaymentGatewayViewAbstract
# jfield GatewayView logUtil
global GatewayView__sinit = 0:i64
# jsig GatewayView__clinit -> i64
fn GatewayView__clinit ()
    returning i64
    if ((deref GatewayView__sinit) != 0:i64)
        return 0:i64
    GatewayView__sinit = 1:i64
    (PaymentGatewayViewAbstract__clinit)
    return 0:i64
# jsig GatewayView__initFields i64 -> i64
fn GatewayView__initFields (this)
    returning i64
    let this = (jI this)
    (GatewayView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GatewayView__init_1 i64 i64 -> i64
fn GatewayView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (PaymentGatewayViewAbstract__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GatewayView__initFields this)
    return 0:i64
# jsig GatewayView__new_1 i64 -> i64
fn GatewayView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (GatewayView__clinit)
    local this : i64 = (jnew (deref jcid_GatewayView) (deref jsize_GatewayView))
    (GatewayView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GatewayView__m_getFormData_1__pO__xHttpServletRequest i64 i64 -> i64
fn GatewayView__m_getFormData_1__pO__xHttpServletRequest (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (PaymentGatewayViewAbstract__m_getFormData_1__hO__xHttpServletRequest this (deref l_request))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (jm_getName_0 (jm_getPaymentGatewayPrimaryKey_0 this))))
        (jm_setName_1__hS (jm_getPaymentGatewayPrimaryKey_0 this) (jm_getPaymentMethod_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GatewayView__m_view_0 i64 -> i64
fn GatewayView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentGatewayInterface : i64 = (jm_getPaymentGatewayInterface_2__hSU (PaymentGatewayEntityFactory__s_getInstance_0) (jm_getStoreName_0 (jm_getPaymentGatewayPrimaryKey_0 this)) (jm_get_1__hS (BasicPaymentTypeUtil__s_getInstance_0) (jm_getName_0 (jm_getPaymentGatewayPrimaryKey_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_view_0 (PaymentGatewayComponent__new_2 (jm_getTransformInfoInterface_0 this) (deref l_paymentGatewayInterface)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (GatewayView__uget_logUtil this) (jgetf_EXCEPTION (GatewayView__uget_commonStrings this)) this (jr_str "edit()") (deref l_e))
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

