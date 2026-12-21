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
# jclass CustomLoaderTag extends CustomTagSupport
# jfield CustomLoaderTag logUtil command webappPath propertiesHashMap
global CustomLoaderTag__sinit = 0:i64
# jsig CustomLoaderTag__clinit -> i64
fn CustomLoaderTag__clinit ()
    returning i64
    if ((deref CustomLoaderTag__sinit) != 0:i64)
        return 0:i64
    CustomLoaderTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig CustomLoaderTag__initFields i64 -> i64
fn CustomLoaderTag__initFields (this)
    returning i64
    let this = (jI this)
    (CustomLoaderTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomLoaderTag__init_0 i64 -> i64
fn CustomLoaderTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomLoaderTag__initFields this)
    return 0:i64
# jsig CustomLoaderTag__new_0 -> i64
fn CustomLoaderTag__new_0 ()
    returning i64
    (CustomLoaderTag__clinit)
    local this : i64 = (jnew (deref jcid_CustomLoaderTag) (deref jsize_CustomLoaderTag))
    (CustomLoaderTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomLoaderTag__m_setCommand_1__pS i64 i64 -> i64
fn CustomLoaderTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (CustomLoaderTag__uset_command this (deref l_command))
    return 0:i64
# jsig CustomLoaderTag__m_setWebappPath_1__pS i64 i64 -> i64
fn CustomLoaderTag__m_setWebappPath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (CustomLoaderTag__uset_webappPath this (deref l_value))
    return 0:i64
# jsig CustomLoaderTag__m_setCustomLoaderWebappPath_0 i64 -> i64
fn CustomLoaderTag__m_setCustomLoaderWebappPath_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (CustomLoaderHelperFactory__new_0) (CustomLoaderTag__uget_propertiesHashMap this) (CustomLoaderTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_methodParams : i64 = (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (jr_classNameOf (CustomLoaderTag__uget_webappPath this))) ja1)
        if ((deref jexc) != 0:i64)
            break;
        local l_methodArgs : i64 = (do (let ja2 = (jr_newArray 1:i64)) (jr_aput ja2 0:i64 (CustomLoaderTag__uget_webappPath this)) ja2)
        local l_setMethod : i64 = (jm_getMethod_2__hSA__xString_ClassA (deref l_helperClass) (jr_str "setWebappPath") (deref l_methodParams))
        if ((deref jexc) != 0:i64)
            break;
        (jm_invoke_2__hOA__xAny_AnyA (deref l_setMethod) (deref l_anyType) (deref l_methodArgs))
        if ((deref jexc) != 0:i64)
            break;
        break;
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
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (CustomLoaderTag__uget_logUtil this) (jgetf_EXCEPTION (CustomLoaderTag__uget_commonStrings this)) this (jr_str "setCustomLoaderWebappPath()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomLoaderTag__m_doStartTag_0 i64 -> i64
fn CustomLoaderTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CustomLoaderTag__uget_logUtil this) (jgetf_START (CustomLoaderTag__uget_commonStrings this)) this (jgetf_DO_START_TAG (CustomLoaderTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((CustomLoaderTag__uget_command this) != 0:i64)))
            (CustomLoaderTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (CustomLoaderTag__uget_command this) (GLOBALS2__sget_SET)) == 0:i64)))
                (jm_setCustomLoaderWebappPath_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        return (CustomLoaderTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (CustomLoaderTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (CustomLoaderTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (CustomLoaderTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (CustomLoaderTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

