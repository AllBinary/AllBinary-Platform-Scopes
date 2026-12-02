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
# jpackage tags
# jclass StoreWorkFlowTag extends HelperTag
# jfield StoreWorkFlowTag logUtil viewName viewFile
global StoreWorkFlowTag__sinit = 0:i64
# jsig StoreWorkFlowTag__clinit -> i64
fn StoreWorkFlowTag__clinit ()
    returning i64
    if ((deref StoreWorkFlowTag__sinit) != 0:i64)
        return 0:i64
    StoreWorkFlowTag__sinit = 1:i64
    (HelperTag__clinit)
    return 0:i64
# jsig StoreWorkFlowTag__initFields i64 -> i64
fn StoreWorkFlowTag__initFields (this)
    returning i64
    let this = (jI this)
    (StoreWorkFlowTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreWorkFlowTag__init_0 i64 -> i64
fn StoreWorkFlowTag__init_0 (this)
    returning i64
    let this = (jI this)
    (HelperTag__init_1 this (StoreTagWorkFlowHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreWorkFlowTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreWorkFlowTag__uget_logUtil this) (jgetf_START (StoreWorkFlowTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (StoreWorkFlowTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig StoreWorkFlowTag__new_0 -> i64
fn StoreWorkFlowTag__new_0 ()
    returning i64
    (StoreWorkFlowTag__clinit)
    local this : i64 = (jnew (deref jcid_StoreWorkFlowTag) (deref jsize_StoreWorkFlowTag))
    (StoreWorkFlowTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreWorkFlowTag__m_setName_1__pS i64 i64 -> i64
fn StoreWorkFlowTag__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreWorkFlowTag__uset_viewName this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (TransformInfoData__s_getInstance_0)) (StoreWorkFlowTag__uget_viewName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreWorkFlowTag__m_process_0 i64 -> i64
fn StoreWorkFlowTag__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreWorkFlowTag__uget_logUtil this) (jgetf_START (StoreWorkFlowTag__uget_commonStrings this)) this (jgetf_PROCESS (StoreWorkFlowTag__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_helperClass : i64 = (jr_classNameOf (jm_getHelper_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_PROCESS (StoreWorkFlowTag__uget_commonStrings this)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hUN (deref l_method) (jm_getHelper_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_intValue_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreWorkFlowTag__uget_logUtil this) (jgetf_EXCEPTION (StoreWorkFlowTag__uget_commonStrings this)) this (jgetf_PROCESS (StoreWorkFlowTag__uget_commonStrings this)) (deref l_e))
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
# jsig StoreWorkFlowTag__m_doStartTag_0 i64 -> i64
fn StoreWorkFlowTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreWorkFlowTag__uget_logUtil this) (jgetf_START (StoreWorkFlowTag__uget_commonStrings this)) this (jgetf_DO_START_TAG (StoreWorkFlowTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setHelper_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_process_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (StoreWorkFlowTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (StoreWorkFlowTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (StoreWorkFlowTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (StoreWorkFlowTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

