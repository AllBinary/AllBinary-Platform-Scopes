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
# jclass BillingAddressTag extends TableTag
# jfield BillingAddressTag logUtil value
global BillingAddressTag__sinit = 0:i64
# jsig BillingAddressTag__clinit -> i64
fn BillingAddressTag__clinit ()
    returning i64
    if ((deref BillingAddressTag__sinit) != 0:i64)
        return 0:i64
    BillingAddressTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig BillingAddressTag__initFields i64 -> i64
fn BillingAddressTag__initFields (this)
    returning i64
    let this = (jI this)
    (BillingAddressTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressTag__init_0 i64 -> i64
fn BillingAddressTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xBillingAddressHelperFactory this (BillingAddressHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xBillingAddressHelperFactory this (BillingAddressHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressTag__new_0 -> i64
fn BillingAddressTag__new_0 ()
    returning i64
    (BillingAddressTag__clinit)
    local this : i64 = (jnew (deref jcid_BillingAddressTag) (deref jsize_BillingAddressTag))
    (BillingAddressTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BillingAddressTag__m_setValue_1__pS i64 i64 -> i64
fn BillingAddressTag__m_setValue_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BillingAddressTag__uset_value this (deref l_value))
    return 0:i64
# jsig BillingAddressTag__m_set_0 i64 -> i64
fn BillingAddressTag__m_set_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (BillingAddressHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (BillingAddressTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "set") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to set billing Address")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (BillingAddressTag__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressTag__uget_commonStrings this)) this (jr_str "set()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressTag__m_setToShippingAddress_0 i64 -> i64
fn BillingAddressTag__m_setToShippingAddress_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (BillingAddressHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (BillingAddressTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "setToShippingAddress") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to Set Billing address to Shipping Address")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (BillingAddressTag__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressTag__uget_commonStrings this)) this (jr_str "setToShippingAddress()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressTag__m_doStartTag_0 i64 -> i64
fn BillingAddressTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (BillingAddressData__sget_SELECT)) == 0:i64)))
                    (jm_set_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    return (BillingAddressTag__uget_EVAL_BODY_INCLUDE this)
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (BillingAddressData__sget_SETTOSHIPPINGADDRESS)) == 0:i64)))
                        (jm_setToShippingAddress_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        return (TableTag__m_doStartTag_0 this)
                    _;
                _;
            _;
        return (BillingAddressTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (BillingAddressTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (BillingAddressTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (BillingAddressTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (BillingAddressTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

