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
# jclass OrderHistoryTag extends TableTag
# jfield OrderHistoryTag logUtil status
global OrderHistoryTag__sinit = 0:i64
# jsig OrderHistoryTag__clinit -> i64
fn OrderHistoryTag__clinit ()
    returning i64
    if ((deref OrderHistoryTag__sinit) != 0:i64)
        return 0:i64
    OrderHistoryTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig OrderHistoryTag__initFields i64 -> i64
fn OrderHistoryTag__initFields (this)
    returning i64
    let this = (jI this)
    (OrderHistoryTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryTag__init_0 i64 -> i64
fn OrderHistoryTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xOrderHistoryHelperFactory this (OrderHistoryHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xOrderHistoryRequestHelperFactory this (OrderHistoryRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryTag__new_0 -> i64
fn OrderHistoryTag__new_0 ()
    returning i64
    (OrderHistoryTag__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistoryTag) (deref jsize_OrderHistoryTag))
    (OrderHistoryTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistoryTag__m_setStatus_1__pS i64 i64 -> i64
fn OrderHistoryTag__m_setStatus_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistoryTag__uset_status this (deref l_value))
    return 0:i64
# jsig OrderHistoryTag__m_setOrderStatus_0 i64 -> i64
fn OrderHistoryTag__m_setOrderStatus_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_request : i64 = (jm_getRequest_0 (OrderHistoryTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_getInstance_2__hUU (OrderHistoryRequestHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (OrderHistoryTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((OrderHistoryTag__uget_status this) == 0:i64)))
            local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
            if ((deref jexc) != 0:i64)
                break;
            local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "setOrderStatus") 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_result)
        else
            local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
            if ((deref jexc) != 0:i64)
                break;
            local l_methodParams : i64 = (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (jr_classNameOf (OrderHistoryTag__uget_status this))) ja1)
            if ((deref jexc) != 0:i64)
                break;
            local l_method : i64 = (jm_getMethod_2__hSA__xString_ClassA (deref l_helperClass) (jr_str "setOrderStatus") (deref l_methodParams))
            if ((deref jexc) != 0:i64)
                break;
            local l_methodArgs : i64 = (do (let ja2 = (jr_newArray 1:i64)) (jr_aput ja2 0:i64 (OrderHistoryTag__uget_status this)) ja2)
            local l_result : i64 = (jm_invoke_2__hOA__xAny_AnyA (deref l_method) (deref l_anyType) (deref l_methodArgs))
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
            local l_error : i64 = (jr_str "Failed to set Order Status")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (OrderHistoryTag__uget_logUtil this) (jgetf_EXCEPTION (OrderHistoryTag__uget_commonStrings this)) this (jr_str "setOrderStatus()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryTag__m_doStartTag_0 i64 -> i64
fn OrderHistoryTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (OrderHistoryData__sget_STATUS) (OrderHistoryTag__uget_status this))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (OrderHistoryData__sget_SETSTATUS)) == 0:i64)))
                    (jm_setOrderStatus_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    return (TableTag__m_doStartTag_0 this)
                _;
            _;
        return (OrderHistoryTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (OrderHistoryTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (OrderHistoryTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (OrderHistoryTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (OrderHistoryTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

