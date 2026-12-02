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
# jpackage workflows.template.data
# jclass BasicWorkFlow extends Object implements WorkFlowInterface
# jfield BasicWorkFlow logUtil commonStrings abeClientInformation validationDomNodeInterface propertiesHashMap pageContext
global BasicWorkFlow__sinit = 0:i64
# jsig BasicWorkFlow__clinit -> i64
fn BasicWorkFlow__clinit ()
    returning i64
    if ((deref BasicWorkFlow__sinit) != 0:i64)
        return 0:i64
    BasicWorkFlow__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicWorkFlow__initFields i64 -> i64
fn BasicWorkFlow__initFields (this)
    returning i64
    let this = (jI this)
    (BasicWorkFlow__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlow__init_2 i64 i64 i64 -> i64
fn BasicWorkFlow__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_WORKFLOW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicWorkFlow__uget_logUtil this) (jr_concat (jr_str "Properties: ") (jm_toString_0 (deref l_propertiesHashMap))) this (jr_str "BasicWorkFlow()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasicWorkFlow__uset_propertiesHashMap this (deref l_propertiesHashMap))
    (BasicWorkFlow__uset_pageContext this (deref l_pageContext))
    (BasicWorkFlow__uset_validationDomNodeInterface this (jm_getInstance_3__hOOO (TransformFactory__s_getInstance_0) (BasicWorkFlow__uget_abeClientInformation this) (deref l_propertiesHashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlow__new_2 i64 i64 -> i64
fn BasicWorkFlow__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (BasicWorkFlow__clinit)
    local this : i64 = (jnew (deref jcid_BasicWorkFlow) (deref jsize_BasicWorkFlow))
    (BasicWorkFlow__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWorkFlow__m_getName_0 i64 -> i64
fn BasicWorkFlow__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (WorkFlowData__s_getInstance_0)))
# jsig BasicWorkFlow__m_getPropertiesHashMap_0 i64 -> i64
fn BasicWorkFlow__m_getPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWorkFlow__uget_propertiesHashMap this)
# jsig BasicWorkFlow__m_getPageContext_0 i64 -> i64
fn BasicWorkFlow__m_getPageContext_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWorkFlow__uget_pageContext this)
# jsig BasicWorkFlow__m_process_0 i64 -> i64
fn BasicWorkFlow__m_process_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_WORKFLOW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicWorkFlow__uget_logUtil this) (jgetf_START (BasicWorkFlow__uget_commonStrings this)) this (jgetf_PROCESS (BasicWorkFlow__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_booleanValue_0 (jm_isValid_0 (BasicWorkFlow__uget_validationDomNodeInterface this))))
        (jm_print_1__hS (jm_getOut_0 (BasicWorkFlow__uget_pageContext this)) (jm_view_0 (BasicWorkFlow__uget_validationDomNodeInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (Integer__s_valueOf_1__hU (TagSupport__sget_EVAL_BODY_INCLUDE))
    else
        (jm_print_1__hS (jm_getOut_0 (BasicWorkFlow__uget_pageContext this)) (jm_validationInfo_0 (BasicWorkFlow__uget_validationDomNodeInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (Integer__s_valueOf_1__hU (TagSupport__sget_SKIP_BODY))

