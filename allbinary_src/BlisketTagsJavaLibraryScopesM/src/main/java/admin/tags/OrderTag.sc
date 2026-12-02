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
# jclass OrderTag extends CustomTagSupport
# jfield OrderTag logUtil command storeName propertiesHashMap
global OrderTag__sinit = 0:i64
# jsig OrderTag__clinit -> i64
fn OrderTag__clinit ()
    returning i64
    if ((deref OrderTag__sinit) != 0:i64)
        return 0:i64
    OrderTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig OrderTag__initFields i64 -> i64
fn OrderTag__initFields (this)
    returning i64
    let this = (jI this)
    (OrderTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderTag__init_0 i64 -> i64
fn OrderTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderTag__initFields this)
    return 0:i64
# jsig OrderTag__new_0 -> i64
fn OrderTag__new_0 ()
    returning i64
    (OrderTag__clinit)
    local this : i64 = (jnew (deref jcid_OrderTag) (deref jsize_OrderTag))
    (OrderTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderTag__m_setCommand_1__pS i64 i64 -> i64
fn OrderTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (OrderTag__uset_command this (deref l_command))
    return 0:i64
# jsig OrderTag__m_setStoreName_1__pS i64 i64 -> i64
fn OrderTag__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderTag__uset_storeName this (deref l_value))
    return 0:i64
# jsig OrderTag__m_process_0 i64 -> i64
fn OrderTag__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (OrderHelperFactory__new_0) (OrderTag__uget_propertiesHashMap this) (OrderTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_PROCESS (OrderTag__uget_commonStrings this)) 0:i64)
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
            local l_error : i64 = (jr_str "Failed to Process Order: ")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (OrderTag__uget_logUtil this) (jgetf_EXCEPTION (OrderTag__uget_commonStrings this)) this (jgetf_PROCESS (OrderTag__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderTag__m_setPaymentGateway_0 i64 -> i64
fn OrderTag__m_setPaymentGateway_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (OrderHelperFactory__new_0) (OrderTag__uget_propertiesHashMap this) (OrderTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "setPaymentGateway") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to setPaymentGateway for Order")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (OrderTag__uget_logUtil this) (jgetf_EXCEPTION (OrderTag__uget_commonStrings this)) this (jr_str "setPaymentGateway()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderTag__m_doStartTag_0 i64 -> i64
fn OrderTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((OrderTag__uget_command this) != 0:i64)))
            (OrderTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hUS (OrderTag__uget_propertiesHashMap this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (OrderTag__uget_storeName this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (OrderTag__uget_command this) (GLOBALS2__sget_PROCESS)) == 0:i64)))
                (jm_process_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (OrderTag__uget_command this) (jm_toString_0 (PaymentGatewayData__sget_NAME))) == 0:i64)))
                    if (jt (jb ((jm_setPaymentGateway_0 this) == 1:i64)))
                        return (TagSupport__sget_EVAL_BODY_INCLUDE)
                    _;
                _;
            _;
        return (TagSupport__sget_SKIP_BODY)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (OrderTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (OrderTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (OrderTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (OrderTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

