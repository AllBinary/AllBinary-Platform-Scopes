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
# jclass QuoteRequestTag extends TableTag
# jfield QuoteRequestTag logUtil storeName
global QuoteRequestTag__sinit = 0:i64
# jsig QuoteRequestTag__clinit -> i64
fn QuoteRequestTag__clinit ()
    returning i64
    if ((deref QuoteRequestTag__sinit) != 0:i64)
        return 0:i64
    QuoteRequestTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig QuoteRequestTag__initFields i64 -> i64
fn QuoteRequestTag__initFields (this)
    returning i64
    let this = (jI this)
    (QuoteRequestTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestTag__init_0 i64 -> i64
fn QuoteRequestTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xQuoteHelperFactory this (QuoteHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xQuoteRequestHelperFactory this (QuoteRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestTag__new_0 -> i64
fn QuoteRequestTag__new_0 ()
    returning i64
    (QuoteRequestTag__clinit)
    local this : i64 = (jnew (deref jcid_QuoteRequestTag) (deref jsize_QuoteRequestTag))
    (QuoteRequestTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig QuoteRequestTag__m_setStoreName_1__pS i64 i64 -> i64
fn QuoteRequestTag__m_setStoreName_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    (QuoteRequestTag__uset_storeName this (deref l_storeName))
    return 0:i64
# jsig QuoteRequestTag__m_email_0 i64 -> i64
fn QuoteRequestTag__m_email_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (QuoteHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (QuoteRequestTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "email") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to send QuoteRequest emails")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (QuoteRequestTag__uget_logUtil this) (jgetf_EXCEPTION (QuoteRequestTag__uget_commonStrings this)) this (jr_str "sendEmail()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestTag__m_doStartTag_0 i64 -> i64
fn QuoteRequestTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (QuoteRequestTag__uget_storeName this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jr_str "EMAIL")) == 0:i64)))
                (jm_email_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                return (QuoteRequestTag__uget_EVAL_BODY_INCLUDE this)
            else
                return (TableTag__m_doStartTag_0 this)
        return (QuoteRequestTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (QuoteRequestTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (QuoteRequestTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (QuoteRequestTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (QuoteRequestTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

