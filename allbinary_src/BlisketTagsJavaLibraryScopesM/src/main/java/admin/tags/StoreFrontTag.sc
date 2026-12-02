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
# jclass StoreFrontTag extends CustomTagSupport
# jfield StoreFrontTag logUtil command storeName propertiesHashMap
global StoreFrontTag__sinit = 0:i64
# jsig StoreFrontTag__clinit -> i64
fn StoreFrontTag__clinit ()
    returning i64
    if ((deref StoreFrontTag__sinit) != 0:i64)
        return 0:i64
    StoreFrontTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig StoreFrontTag__initFields i64 -> i64
fn StoreFrontTag__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontTag__init_0 i64 -> i64
fn StoreFrontTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontTag__initFields this)
    return 0:i64
# jsig StoreFrontTag__new_0 -> i64
fn StoreFrontTag__new_0 ()
    returning i64
    (StoreFrontTag__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontTag) (deref jsize_StoreFrontTag))
    (StoreFrontTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontTag__m_setCommand_1__pS i64 i64 -> i64
fn StoreFrontTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (StoreFrontTag__uset_command this (deref l_command))
    return 0:i64
# jsig StoreFrontTag__m_setStoreName_1__pS i64 i64 -> i64
fn StoreFrontTag__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFrontTag__uset_storeName this (deref l_value))
    return 0:i64
# jsig StoreFrontTag__m_getCurrentLocation_0 i64 -> i64
fn StoreFrontTag__m_getCurrentLocation_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (StoreFrontHelperFactory__new_0) (StoreFrontTag__uget_propertiesHashMap this) (StoreFrontTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "getCurrentLocation") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to retrieve current location")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (StoreFrontTag__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontTag__uget_commonStrings this)) this (jr_str "getCurrentLocation()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontTag__m_getCurrentHomeLocation_0 i64 -> i64
fn StoreFrontTag__m_getCurrentHomeLocation_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (StoreFrontHelperFactory__new_0) (StoreFrontTag__uget_propertiesHashMap this) (StoreFrontTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "getCurrentHomeLocation") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to retrieve current home location")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (StoreFrontTag__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontTag__uget_commonStrings this)) this (jr_str "getCurrentHomeLocation()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontTag__m_doStartTag_0 i64 -> i64
fn StoreFrontTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((StoreFrontTag__uget_command this) != 0:i64)))
            (StoreFrontTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSS (StoreFrontTag__uget_propertiesHashMap this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (StoreFrontTag__uget_storeName this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (StoreFrontTag__uget_command this) (GLOBALS2__sget_GETCURRENTLOCATION)) == 0:i64)))
                (jm_print_1 (jm_getOut_0 (StoreFrontTag__uget_pageContext this)) (jr_strOf (jm_getCurrentLocation_0 this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (StoreFrontTag__uget_command this) (GLOBALS2__sget_GETCURRENTHOMELOCATION)) == 0:i64)))
                    (jm_print_1 (jm_getOut_0 (StoreFrontTag__uget_pageContext this)) (jr_strOf (jm_getCurrentHomeLocation_0 this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        return (StoreFrontTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (StoreFrontTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (StoreFrontTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (StoreFrontTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (StoreFrontTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

