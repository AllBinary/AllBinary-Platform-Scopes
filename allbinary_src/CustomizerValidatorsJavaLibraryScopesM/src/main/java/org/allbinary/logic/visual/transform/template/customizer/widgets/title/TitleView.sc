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
# jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.title
# jclass TitleView extends Object implements DomNodeInterface
# jfield TitleView logUtil commonStrings title
global TitleView__sinit = 0:i64
global TitleView__sv_NAME = 0:i64
# jsig TitleView__sget_NAME -> i64
fn TitleView__sget_NAME ()
    returning i64
    (TitleView__clinit)
    return (deref TitleView__sv_NAME)
# jsig TitleView__sset_NAME i64 -> i64
fn TitleView__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TitleView__clinit)
    TitleView__sv_NAME = v
    return v
# jsig TitleView__clinit -> i64
fn TitleView__clinit ()
    returning i64
    if ((deref TitleView__sinit) != 0:i64)
        return 0:i64
    TitleView__sinit = 1:i64
    (Object__clinit)
    TitleView__sv_NAME = (jr_str "None")
    return 0:i64
# jsig TitleView__initFields i64 -> i64
fn TitleView__initFields (this)
    returning i64
    let this = (jI this)
    (TitleView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleView__init_0 i64 -> i64
fn TitleView__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleView__initFields this)
    (TitleView__uset_title this (TitleView__sget_NAME))
    return 0:i64
# jsig TitleView__new_0 -> i64
fn TitleView__new_0 ()
    returning i64
    (TitleView__clinit)
    local this : i64 = (jnew (deref jcid_TitleView) (deref jsize_TitleView))
    (TitleView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleView__init_1 i64 i64 -> i64
fn TitleView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleView__initFields this)
    local l_titleTextNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_TEXT (TitleData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_valueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_titleTextNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleView__uset_title this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_valueNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (TitleView__uget_title this)))
        (TitleView__uset_title this (TitleView__sget_NAME))
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TitleView__uget_logUtil this) (jr_concat (jr_str "Title: ") (jr_strOf (jm_getTitle_0 this))) this (jr_str "Consructor()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TitleView__new_1 i64 -> i64
fn TitleView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TitleView__clinit)
    local this : i64 = (jnew (deref jcid_TitleView) (deref jsize_TitleView))
    (TitleView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleView__init_b_1 i64 i64 -> i64
fn TitleView__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TitleView__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jgetf_CONSTRUCTOR (TitleView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleView__new_b_1 i64 -> i64
fn TitleView__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (TitleView__clinit)
    local this : i64 = (jnew (deref jcid_TitleView) (deref jsize_TitleView))
    (TitleView__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleView__m_getTitle_0 i64 -> i64
fn TitleView__m_getTitle_0 (this)
    returning i64
    let this = (jI this)
    return (TitleView__uget_title this)
# jsig TitleView__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn TitleView__m_getFormData_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (TitleView__uset_title this (jm_get_1__hS (deref l_hashMap) (jgetf_TEXT (TitleData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (TitleView__uget_title this)))
        (TitleView__uset_title this (TitleView__sget_NAME))
        _;
    return 0:i64
# jsig TitleView__m_toHashMap_0 i64 -> i64
fn TitleView__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (jgetf_TEXT (TitleData__s_getInstance_0)) (jm_getTitle_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig TitleView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TitleView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TitleView__uget_logUtil this) (jr_concat (jr_str "TitleView HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toXmlNode()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (TitleData__s_getInstance_0)) (deref l_hashMap))

