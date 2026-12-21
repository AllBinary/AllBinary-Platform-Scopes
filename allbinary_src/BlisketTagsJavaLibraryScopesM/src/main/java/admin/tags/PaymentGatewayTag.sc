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
# jpackage admin.tags
# jclass PaymentGatewayTag extends TableTag
# jfield PaymentGatewayTag logUtil
global PaymentGatewayTag__sinit = 0:i64
# jsig PaymentGatewayTag__clinit -> i64
fn PaymentGatewayTag__clinit ()
    returning i64
    if ((deref PaymentGatewayTag__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig PaymentGatewayTag__initFields i64 -> i64
fn PaymentGatewayTag__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentGatewayTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayTag__init_0 i64 -> i64
fn PaymentGatewayTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xPaymentGatewayHelperFactory this (PaymentGatewayHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xPaymentGatewayHelperFactory this (PaymentGatewayHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayTag__new_0 -> i64
fn PaymentGatewayTag__new_0 ()
    returning i64
    (PaymentGatewayTag__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayTag) (deref jsize_PaymentGatewayTag))
    (PaymentGatewayTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayTag__m_process_0 i64 -> i64
fn PaymentGatewayTag__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (PaymentGatewayHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (PaymentGatewayTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_PROCESS (PaymentGatewayTag__uget_commonStrings this)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PaymentGatewayTag__uget_logUtil this) (jr_str "LicensingException") this (jgetf_PROCESS (PaymentGatewayTag__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (PaymentGatewayTag__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayTag__uget_commonStrings this)) this (jgetf_PROCESS (PaymentGatewayTag__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jthrow (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayTag__m_doStartTag_0 i64 -> i64
fn PaymentGatewayTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jt (jb ((jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_AUTHORIZEORDEREVALBODYONERROR)) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_AUTHORIZEORDERANDEVALBODY)) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_AUTHORIZEFORMEVALBODYONERROR)) == 0:i64))))))
                local l_output : i64 = (jm_process_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_print_1__hS (jm_getOut_0 (PaymentGatewayTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_AUTHORIZEORDEREVALBODYONERROR)) == 0:i64)))
                    return (PaymentGatewayTag__uget_SKIP_BODY this)
                else
                    return (PaymentGatewayTag__uget_EVAL_BODY_INCLUDE this)
            else
                return (TableTag__m_doStartTag_0 this)
        return (PaymentGatewayTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (PaymentGatewayTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (PaymentGatewayTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

