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
# jpackage taghelpers
# jclass ViewHelper extends Object implements TransformInterface
# jfield ViewHelper logUtil commonStrings abeClientInformation componentInterface NO_TYPE
global ViewHelper__sinit = 0:i64
# jsig ViewHelper__clinit -> i64
fn ViewHelper__clinit ()
    returning i64
    if ((deref ViewHelper__sinit) != 0:i64)
        return 0:i64
    ViewHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ViewHelper__initFields i64 -> i64
fn ViewHelper__initFields (this)
    returning i64
    let this = (jI this)
    (ViewHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewHelper__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewHelper__uset_NO_TYPE this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewHelper__init_2 i64 i64 i64 -> i64
fn ViewHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewHelper__initFields this)
    (ViewHelper__uset_componentInterface this (jm_getInstance_3__hOOO (TransformFactory__s_getInstance_0) (ViewHelper__uget_abeClientInformation this) (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewHelper__new_2 i64 i64 -> i64
fn ViewHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (ViewHelper__clinit)
    local this : i64 = (jnew (deref jcid_ViewHelper) (deref jsize_ViewHelper))
    (ViewHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewHelper__m_getTypeId_0 i64 -> i64
fn ViewHelper__m_getTypeId_0 (this)
    returning i64
    let this = (jI this)
    return (ViewHelper__uget_NO_TYPE this)
# jsig ViewHelper__m_view_0 i64 -> i64
fn ViewHelper__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_view_0 (ViewHelper__uget_componentInterface this))
# jsig ViewHelper__m_toXmlDoc_0 i64 -> i64
fn ViewHelper__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jthrow (Exception__new_1 (jr_concat (jr_str "Hmm: ") (jr_strOf (jm_getDoc_0 (jm_getTransformDocumentInterface_0 (ViewHelper__uget_componentInterface this)))))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to View: ")
        if (jt (jb ((ViewHelper__uget_componentInterface this) != 0:i64)))
            l_error = (jr_concat (deref l_error) (jr_classNameOf (ViewHelper__uget_componentInterface this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            l_error = (jr_concat (deref l_error) (jr_str "Unknown"))
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ViewHelper__uget_logUtil this) (jgetf_EXCEPTION (ViewHelper__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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
# jsig ViewHelper__m_getViewObject_0 i64 -> i64
fn ViewHelper__m_getViewObject_0 (this)
    returning i64
    let this = (jI this)
    return (ViewHelper__uget_componentInterface this)
# jsig ViewHelper__m_getTransformInfoInterface_0 i64 -> i64
fn ViewHelper__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getTransformInfoInterface_0 (ViewHelper__uget_componentInterface this))
# jsig ViewHelper__m_getTransformDocumentInterface_0 i64 -> i64
fn ViewHelper__m_getTransformDocumentInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ViewHelper__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface i64 i64 -> i64
fn ViewHelper__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface (this p_viewDocumentInterface)
    returning i64
    let this = (jI this)
    let p_viewDocumentInterface = (jI p_viewDocumentInterface)
    local l_viewDocumentInterface : i64 = p_viewDocumentInterface
    return 0:i64

