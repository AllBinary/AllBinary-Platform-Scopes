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
# jpackage tags.workflow.processing.basic
# jclass BasicWorkFlowTag extends StoreWorkFlowTag
# jfield BasicWorkFlowTag logUtil
global BasicWorkFlowTag__sinit = 0:i64
# jsig BasicWorkFlowTag__clinit -> i64
fn BasicWorkFlowTag__clinit ()
    returning i64
    if ((deref BasicWorkFlowTag__sinit) != 0:i64)
        return 0:i64
    BasicWorkFlowTag__sinit = 1:i64
    (StoreWorkFlowTag__clinit)
    return 0:i64
# jsig BasicWorkFlowTag__initFields i64 -> i64
fn BasicWorkFlowTag__initFields (this)
    returning i64
    let this = (jI this)
    (BasicWorkFlowTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlowTag__init_0 i64 -> i64
fn BasicWorkFlowTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreWorkFlowTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlowTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicWorkFlowTag__uget_logUtil this) (jgetf_START (BasicWorkFlowTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (BasicWorkFlowTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicWorkFlowTag__new_0 -> i64
fn BasicWorkFlowTag__new_0 ()
    returning i64
    (BasicWorkFlowTag__clinit)
    local this : i64 = (jnew (deref jcid_BasicWorkFlowTag) (deref jsize_BasicWorkFlowTag))
    (BasicWorkFlowTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWorkFlowTag__m_doStartTag_0 i64 -> i64
fn BasicWorkFlowTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicWorkFlowTag__uget_logUtil this) (jgetf_START (BasicWorkFlowTag__uget_commonStrings this)) this (jgetf_DO_START_TAG (BasicWorkFlowTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (DynamicObjectData__sget_NAME) (jr_str "workflows.template.data.BasicStoreWorkFlow"))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreWorkFlowTag__m_doStartTag_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (BasicWorkFlowTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (BasicWorkFlowTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

