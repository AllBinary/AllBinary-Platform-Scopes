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
# jclass MultipartRequestParamForwardTag extends CustomTagSupport
# jfield MultipartRequestParamForwardTag page command paramVector
global MultipartRequestParamForwardTag__sinit = 0:i64
# jsig MultipartRequestParamForwardTag__clinit -> i64
fn MultipartRequestParamForwardTag__clinit ()
    returning i64
    if ((deref MultipartRequestParamForwardTag__sinit) != 0:i64)
        return 0:i64
    MultipartRequestParamForwardTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig MultipartRequestParamForwardTag__initFields i64 -> i64
fn MultipartRequestParamForwardTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipartRequestParamForwardTag__init_0 i64 -> i64
fn MultipartRequestParamForwardTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MultipartRequestParamForwardTag__initFields this)
# jsig MultipartRequestParamForwardTag__new_0 -> i64
fn MultipartRequestParamForwardTag__new_0 ()
    returning i64
    (MultipartRequestParamForwardTag__clinit)
    local this : i64 = (jnew (deref jcid_MultipartRequestParamForwardTag) (deref jsize_MultipartRequestParamForwardTag))
    (MultipartRequestParamForwardTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipartRequestParamForwardTag__m_setPage_1__pS i64 i64 -> i64
fn MultipartRequestParamForwardTag__m_setPage_1__pS (this p_page)
    returning i64
    let this = (jI this)
    let p_page = (jI p_page)
    local l_page : i64 = p_page
    (MultipartRequestParamForwardTag__uset_page this (deref l_page))
    return 0:i64
# jsig MultipartRequestParamForwardTag__m_setCommand_1__pS i64 i64 -> i64
fn MultipartRequestParamForwardTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (MultipartRequestParamForwardTag__uset_command this (deref l_command))
    return 0:i64
# jsig MultipartRequestParamForwardTag__m_setParamVector_1__pO__xBasicArrayList i64 i64 -> i64
fn MultipartRequestParamForwardTag__m_setParamVector_1__pO__xBasicArrayList (this p_paramVector)
    returning i64
    let this = (jI this)
    let p_paramVector = (jI p_paramVector)
    local l_paramVector : i64 = p_paramVector
    (MultipartRequestParamForwardTag__uset_paramVector this (deref l_paramVector))
    return 0:i64
# jsig MultipartRequestParamForwardTag__m_doStartTag_0 i64 -> i64
fn MultipartRequestParamForwardTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_parentTag : i64 = (jm_getParent_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_isValid_2__hOO (ParentInventoryTagHelper__s_getInstance_0) this (deref l_parentTag))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSO__xString_HelperTag (deref l_hashMap) (AbTagData__sget_PARENT) (deref l_parentTag))
        if ((deref jexc) != 0:i64)
            break;
        local l_multipartRequestParamForwardHelper : i64 = (MultipartRequestParamForwardHelper__new_5 (deref l_parentTag) (MultipartRequestParamForwardTag__uget_page this) (MultipartRequestParamForwardTag__uget_command this) (MultipartRequestParamForwardTag__uget_paramVector this) (MultipartRequestParamForwardTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_forward_0 (deref l_multipartRequestParamForwardHelper))
        if ((deref jexc) != 0:i64)
            break;
        return (Tag__sget_SKIP_BODY)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (MultipartRequestParamForwardTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (Tag__sget_SKIP_BODY)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (MultipartRequestParamForwardTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (Tag__sget_SKIP_BODY)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

