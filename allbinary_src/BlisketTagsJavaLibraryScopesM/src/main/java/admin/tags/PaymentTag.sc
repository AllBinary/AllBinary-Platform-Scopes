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
# jclass PaymentTag extends TableTag
# jfield PaymentTag logUtil storeName propertiesHashMap
global PaymentTag__sinit = 0:i64
# jsig PaymentTag__clinit -> i64
fn PaymentTag__clinit ()
    returning i64
    if ((deref PaymentTag__sinit) != 0:i64)
        return 0:i64
    PaymentTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig PaymentTag__initFields i64 -> i64
fn PaymentTag__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTag__init_0 i64 -> i64
fn PaymentTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xPaymentHelperFactory this (PaymentHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xPaymentHelperFactory this (PaymentHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTag__new_0 -> i64
fn PaymentTag__new_0 ()
    returning i64
    (PaymentTag__clinit)
    local this : i64 = (jnew (deref jcid_PaymentTag) (deref jsize_PaymentTag))
    (PaymentTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentTag__m_setStoreName_1__pS i64 i64 -> i64
fn PaymentTag__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (PaymentTag__uset_storeName this (deref l_value))
    return 0:i64
# jsig PaymentTag__m_select_0 i64 -> i64
fn PaymentTag__m_select_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (PaymentHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (PaymentTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "select") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to select Payment")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (PaymentTag__uget_logUtil this) (jgetf_EXCEPTION (PaymentTag__uget_commonStrings this)) this (jr_str "selectPayment()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTag__m_doStartTag_0 i64 -> i64
fn PaymentTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            (PaymentTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSS (PaymentTag__uget_propertiesHashMap this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (PaymentTag__uget_storeName this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (PaymentData__sget_SELECT)) == 0:i64)))
                    local l_output : i64 = (jm_select_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_print_1__hS (jm_getOut_0 (PaymentTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    return (PaymentTag__uget_EVAL_BODY_INCLUDE this)
                else
                    return (TableTag__m_doStartTag_0 this)
            _;
        return (PaymentTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (PaymentTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (PaymentTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (PaymentTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (PaymentTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

