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
# jpackage org.allbinary.logic.control.workflow.request
# jclass BasicWorkFlow extends Object
# jfield BasicWorkFlow logUtil commonStrings workFlowDoc workFlowName storeName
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
    return 0:i64
# jsig BasicWorkFlow__init_0 i64 -> i64
fn BasicWorkFlow__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__initFields this)
    (BasicWorkFlow__uset_workFlowName this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_workFlowDoc this (DomDocumentHelper__s_create_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_workFlowNode : i64 = (jm_createElement_1__hS (BasicWorkFlow__uget_workFlowDoc this) (jgetf_WORKFLOW (WorkFlowData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (BasicWorkFlow__uget_workFlowDoc this) (deref l_workFlowNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlow__new_0 -> i64
fn BasicWorkFlow__new_0 ()
    returning i64
    (BasicWorkFlow__clinit)
    local this : i64 = (jnew (deref jcid_BasicWorkFlow) (deref jsize_BasicWorkFlow))
    (BasicWorkFlow__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWorkFlow__init_2 i64 i64 i64 -> i64
fn BasicWorkFlow__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__initFields this)
    local l_weblisketSession : i64 = (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_storeName this (jm_getStoreName_0 (deref l_weblisketSession)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_requestHashMap : i64 = (jm_toHashMap_0 (RequestParams__new_1 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_workFlowName this (jm_get_1__hS (deref l_requestHashMap) (jgetf_NAME (WorkFlowData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_workFlowDoc this (DomDocumentHelper__s_create_1__hO__xString (jm_get_1__hS (deref l_requestHashMap) (jgetf_DATA (WorkFlowData__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlow__new_2 i64 i64 -> i64
fn BasicWorkFlow__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (BasicWorkFlow__clinit)
    local this : i64 = (jnew (deref jcid_BasicWorkFlow) (deref jsize_BasicWorkFlow))
    (BasicWorkFlow__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWorkFlow__init_1 i64 i64 -> i64
fn BasicWorkFlow__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__initFields this)
    (BasicWorkFlow__uset_workFlowName this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (WorkFlowData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_storeName this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWorkFlow__uset_workFlowDoc this (DomDocumentHelper__s_create_1__hO__xString (jm_get_1__hS (deref l_hashMap) (jgetf_DATA (WorkFlowData__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlow__new_1 i64 -> i64
fn BasicWorkFlow__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (BasicWorkFlow__clinit)
    local this : i64 = (jnew (deref jcid_BasicWorkFlow) (deref jsize_BasicWorkFlow))
    (BasicWorkFlow__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWorkFlow__m_getName_0 i64 -> i64
fn BasicWorkFlow__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWorkFlow__uget_workFlowName this)
# jsig BasicWorkFlow__m_getStoreName_0 i64 -> i64
fn BasicWorkFlow__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWorkFlow__uget_storeName this)
# jsig BasicWorkFlow__m_getKey_0 i64 -> i64
fn BasicWorkFlow__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)
# jsig BasicWorkFlow__m_toVector_0 i64 -> i64
fn BasicWorkFlow__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicWorkFlow__uget_workFlowName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicWorkFlow__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (XmlDocumentHelper__s_toString_1__hO (BasicWorkFlow__uget_workFlowDoc this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)
# jsig BasicWorkFlow__m_toHashMap_0 i64 -> i64
fn BasicWorkFlow__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NAME (WorkFlowData__s_getInstance_0)) (BasicWorkFlow__uget_workFlowName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (BasicWorkFlow__uget_storeName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_DATA (WorkFlowData__s_getInstance_0)) (XmlDocumentHelper__s_toString_1__hO (BasicWorkFlow__uget_workFlowDoc this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig BasicWorkFlow__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicWorkFlow__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_hashMap : i64 = (jm_toHashMap_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
        if ((deref jexc) != 0:i64)
            break;
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_WORKFLOW (WorkFlowData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_nameArray : i64 = (jm_toArray_0 (deref l_keySet))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_nameArray))
        local l_index : i64 = 0:i64
        local jfirst_N76093 : bool = true
        loop ()
            if (not (deref jfirst_N76093))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76093 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_name : i64 = (jr_aget (deref l_nameArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_name))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicWorkFlow__uget_logUtil this) (jgetf_EXCEPTION (BasicWorkFlow__uget_commonStrings this)) this (jr_str "toXmlNode()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlow__m_toXmlDoc_0 i64 -> i64
fn BasicWorkFlow__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (BasicWorkFlow__uget_workFlowDoc this)
# jsig BasicWorkFlow__m_isValid_0 i64 -> i64
fn BasicWorkFlow__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_returnBoolean : i64 = 1:i64
        if (jt (jb ((BasicWorkFlow__uget_workFlowName this) == 0:i64)))
            l_returnBoolean = 0:i64
            _;
        return (deref l_returnBoolean)
# jsig BasicWorkFlow__m_validationInfo_0 i64 -> i64
fn BasicWorkFlow__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((BasicWorkFlow__uget_workFlowName this) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "No WorkFlow name specified."))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicWorkFlow__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWorkFlow__m_toValidationInfoDoc_0 i64 -> i64
fn BasicWorkFlow__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicWorkFlow__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn BasicWorkFlow__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64

