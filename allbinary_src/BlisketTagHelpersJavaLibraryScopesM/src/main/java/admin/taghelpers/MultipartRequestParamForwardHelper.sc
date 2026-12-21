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
# jpackage admin.taghelpers
# jclass MultipartRequestParamForwardHelper extends Object
# jfield MultipartRequestParamForwardHelper logUtil pageContext requestMapInterface page command paramVector
global MultipartRequestParamForwardHelper__sinit = 0:i64
# jsig MultipartRequestParamForwardHelper__clinit -> i64
fn MultipartRequestParamForwardHelper__clinit ()
    returning i64
    if ((deref MultipartRequestParamForwardHelper__sinit) != 0:i64)
        return 0:i64
    MultipartRequestParamForwardHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MultipartRequestParamForwardHelper__initFields i64 -> i64
fn MultipartRequestParamForwardHelper__initFields (this)
    returning i64
    let this = (jI this)
    (MultipartRequestParamForwardHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipartRequestParamForwardHelper__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn MultipartRequestParamForwardHelper__init_5 (this p_parentHelperTag p_page p_command p_paramVector p_pageContext)
    returning i64
    let this = (jI this)
    let p_parentHelperTag = (jI p_parentHelperTag)
    let p_page = (jI p_page)
    let p_command = (jI p_command)
    let p_paramVector = (jI p_paramVector)
    let p_pageContext = (jI p_pageContext)
    local l_parentHelperTag : i64 = p_parentHelperTag
    local l_page : i64 = p_page
    local l_command : i64 = p_command
    local l_paramVector : i64 = p_paramVector
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipartRequestParamForwardHelper__initFields this)
    (MultipartRequestParamForwardHelper__uset_pageContext this (deref l_pageContext))
    (MultipartRequestParamForwardHelper__uset_page this (deref l_page))
    (MultipartRequestParamForwardHelper__uset_command this (deref l_command))
    (MultipartRequestParamForwardHelper__uset_paramVector this (deref l_paramVector))
    (MultipartRequestParamForwardHelper__uset_requestMapInterface this (jm_getRequestMapInterface_1__hO__xHelperTag (InventoryItemViewParentTagHelper__s_getInstance_0) (deref l_parentHelperTag)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipartRequestParamForwardHelper__new_5 i64 i64 i64 i64 i64 -> i64
fn MultipartRequestParamForwardHelper__new_5 (p_parentHelperTag p_page p_command p_paramVector p_pageContext)
    returning i64
    let p_parentHelperTag = (jI p_parentHelperTag)
    let p_page = (jI p_page)
    let p_command = (jI p_command)
    let p_paramVector = (jI p_paramVector)
    let p_pageContext = (jI p_pageContext)
    (MultipartRequestParamForwardHelper__clinit)
    local this : i64 = (jnew (deref jcid_MultipartRequestParamForwardHelper) (deref jsize_MultipartRequestParamForwardHelper))
    (MultipartRequestParamForwardHelper__init_5 (deref this) p_parentHelperTag p_page p_command p_paramVector p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipartRequestParamForwardHelper__m_forward_0 i64 -> i64
fn MultipartRequestParamForwardHelper__m_forward_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_shouldForward_0 this))
            local l_params : i64 = (jm_getParams_0 this)
            if ((deref jexc) != 0:i64)
                break;
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (MultipartRequestParamForwardHelper__uget_page this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_params))
            if ((deref jexc) != 0:i64)
                break;
            (jm_forward_1__hS (MultipartRequestParamForwardHelper__uget_pageContext this) (jm_toString_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (MultipartRequestParamForwardHelper__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "forward()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipartRequestParamForwardHelper__m_getParams_0 i64 -> i64
fn MultipartRequestParamForwardHelper__m_getParams_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_AMP : i64 = (jgetf_AMPERSAND (deref l_commonSeps))
    local l_QUESTION : i64 = (jgetf_QUESTION (deref l_commonSeps))
    local l_EQUALS : i64 = (jgetf_EQUALS (deref l_commonSeps))
    local l_hashMap : i64 = (jm_getRequestHashMap_0 (MultipartRequestParamForwardHelper__uget_requestMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (MultipartRequestParamForwardHelper__uget_paramVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71143 : bool = true
    loop ()
        if (not (deref jfirst_N71143))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71143 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_key : i64 = (jm_get_1__hI (MultipartRequestParamForwardHelper__uget_paramVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (deref l_AMP))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (deref l_QUESTION))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_EQUALS))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig MultipartRequestParamForwardHelper__m_shouldForward_0 i64 -> i64
fn MultipartRequestParamForwardHelper__m_shouldForward_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_getRequestHashMap_0 (MultipartRequestParamForwardHelper__uget_requestMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_requestCommand : i64 = (jm_get_1__hS (deref l_hashMap) (GLOBALS2__sget_ADMINCOMMAND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (MultipartRequestParamForwardHelper__uget_command this))) or (jt (jb ((jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_requestCommand)))) and (jt (jb ((jm_compareTo_1__hS (MultipartRequestParamForwardHelper__uget_command this) (deref l_requestCommand)) == 0:i64)))))))))
        return 1:i64
    return 0:i64

