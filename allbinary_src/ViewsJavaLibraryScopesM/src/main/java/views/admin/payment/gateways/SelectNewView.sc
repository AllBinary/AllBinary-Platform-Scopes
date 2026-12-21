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
# jpackage views.admin.payment.gateways
# jclass SelectNewView extends PaymentGatewayViewAbstract
# jfield SelectNewView logUtil
global SelectNewView__sinit = 0:i64
# jsig SelectNewView__clinit -> i64
fn SelectNewView__clinit ()
    returning i64
    if ((deref SelectNewView__sinit) != 0:i64)
        return 0:i64
    SelectNewView__sinit = 1:i64
    (PaymentGatewayViewAbstract__clinit)
    return 0:i64
# jsig SelectNewView__initFields i64 -> i64
fn SelectNewView__initFields (this)
    returning i64
    let this = (jI this)
    (SelectNewView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectNewView__init_1 i64 i64 -> i64
fn SelectNewView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (PaymentGatewayViewAbstract__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectNewView__initFields this)
    return 0:i64
# jsig SelectNewView__new_1 i64 -> i64
fn SelectNewView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (SelectNewView__clinit)
    local this : i64 = (jnew (deref jcid_SelectNewView) (deref jsize_SelectNewView))
    (SelectNewView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectNewView__m_view_0 i64 -> i64
fn SelectNewView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentGatewayEntityInterface : i64 = (PaymentGatewayEntityFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_existingGateways : i64 = (jm_findPaymentTypeVectorByStore_1__hS (deref l_paymentGatewayEntityInterface) (jm_getStoreName_0 (jm_getPaymentGatewayPrimaryKey_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_allGatewaysLessExisting : i64 = (jm_difference_1__hO__xBasicArrayList (BasicPaymentTypeUtil__s_getInstance_0) (deref l_existingGateways))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_view_0 (PaymentGatewaysView__new_2 (jm_getTransformInfoInterface_0 this) (deref l_allGatewaysLessExisting)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (SelectNewView__uget_logUtil this) (jgetf_EXCEPTION (SelectNewView__uget_commonStrings this)) this (jr_str "view") (deref l_e))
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

