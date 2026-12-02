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
# jpackage tags.generic.order.history
# jclass OrderHistoryTag extends StoreValidationTransformTag
# jfield OrderHistoryTag logUtil status
global OrderHistoryTag__sinit = 0:i64
# jsig OrderHistoryTag__clinit -> i64
fn OrderHistoryTag__clinit ()
    returning i64
    if ((deref OrderHistoryTag__sinit) != 0:i64)
        return 0:i64
    OrderHistoryTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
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
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryTag__initFields this)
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
        local l_anyType : i64 = (jm_getInstance_2__hUU (OrderHistoryHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (OrderHistoryTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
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
            local l_error : i64 = (jr_str "Failed to view order table")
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
        (jm_setName_1__hS this (jr_str "Basic Order History View"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setObjectFile_1__hS this (jr_str "views.generic.order.history.ValidationView"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (OrderHistoryData__sget_SETSTATUS)) == 0:i64)))
                (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (OrderHistoryData__sget_STATUS) (OrderHistoryTag__uget_status this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_print_1 (jm_getOut_0 (OrderHistoryTag__uget_pageContext this)) (jr_strOf (jm_setOrderStatus_0 this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hU (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                    _;
                else
                    (jthrow (Exception__new_1 (jr_concat (jr_str "No Such View Command: ") (jr_strOf (jm_getCommand_0 this)))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            return (StoreValidationTransformTag__m_doStartTag_0 this)
        (jthrow (Exception__new_1 (jr_str "Command Null")))
        if ((deref jexc) != 0:i64)
            break;
        break;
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

