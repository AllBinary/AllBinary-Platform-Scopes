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
# jpackage org.allbinary.logic.visual.dhtml.style
# jclass StylesValidationFactory extends Object
# jfield StylesValidationFactory logUtil
global StylesValidationFactory__sinit = 0:i64
global StylesValidationFactory__sv_instance = 0:i64
# jsig StylesValidationFactory__sget_instance -> i64
fn StylesValidationFactory__sget_instance ()
    returning i64
    (StylesValidationFactory__clinit)
    return (deref StylesValidationFactory__sv_instance)
# jsig StylesValidationFactory__sset_instance i64 -> i64
fn StylesValidationFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (StylesValidationFactory__clinit)
    StylesValidationFactory__sv_instance = v
    return v
# jsig StylesValidationFactory__clinit -> i64
fn StylesValidationFactory__clinit ()
    returning i64
    if ((deref StylesValidationFactory__sinit) != 0:i64)
        return 0:i64
    StylesValidationFactory__sinit = 1:i64
    (Object__clinit)
    StylesValidationFactory__sv_instance = (StylesValidationFactory__new_0)
    return 0:i64
# jsig StylesValidationFactory__initFields i64 -> i64
fn StylesValidationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StylesValidationFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StylesValidationFactory__s_getInstance_0 -> i64
fn StylesValidationFactory__s_getInstance_0 ()
    returning i64
    (StylesValidationFactory__clinit)
    return (StylesValidationFactory__sget_instance)
# jsig StylesValidationFactory__init_0 i64 -> i64
fn StylesValidationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StylesValidationFactory__initFields this)
    return 0:i64
# jsig StylesValidationFactory__new_0 -> i64
fn StylesValidationFactory__new_0 ()
    returning i64
    (StylesValidationFactory__clinit)
    local this : i64 = (jnew (deref jcid_StylesValidationFactory) (deref jsize_StylesValidationFactory))
    (StylesValidationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StylesValidationFactory__m_getInstance_1__pO__xDocument i64 i64 -> i64
fn StylesValidationFactory__m_getInstance_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (StylesData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StylesValidationFactory__uget_logUtil this) (jr_concat (jr_str "Style Present: ") (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StylesValidationFactory__uget_logUtil this) (jr_concat (jr_str "Styles Present: ") (jr_strOf (jm_getLength_0 (deref l_nodeList)))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_index : i64 = 0:i64
    local jfirst_N71223 : bool = true
    loop ()
        if (not (deref jfirst_N71223))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71223 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_stylesNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_styleNodeList : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (StyleData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_stylesNode)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StylesValidationFactory__uget_logUtil this) (jr_concat (jr_str "Number Of Style Nodes Present: ") (jr_strOfLong (jm_size_0 (deref l_styleNodeList)))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_styleNodesIndex : i64 = 0:i64
        local jfirst_N71507 : bool = true
        loop ()
            if (not (deref jfirst_N71507))
                l_styleNodesIndex = (ji ((deref l_styleNodesIndex) + 1:i64))
                _;
            jfirst_N71507 = false
            if (not (jt (jb ((deref l_styleNodesIndex) < (jm_size_0 (deref l_styleNodeList))))))
                break;
            local l_styleNode : i64 = (jm_get_1__hI (deref l_styleNodeList) (deref l_styleNodesIndex))
            if ((deref jexc) != 0:i64)
                break;
            local l_cssElementStyleNodeList : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (CssElementData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_styleNode)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (StylesValidationFactory__uget_logUtil this) (jr_concat (jr_str "Number Of Element Nodes Present: ") (jr_strOfLong (jm_size_0 (deref l_cssElementStyleNodeList)))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (CssElementsValidationFactory__s_getInstance_1__hO__xBasicArrayList (deref l_cssElementStyleNodeList))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StylesValidationFactory__uget_logUtil this) (jr_str "No Style Present") this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BasicArrayListD__new_0)
# jsig StylesValidationFactory__s_getInstance_1__pO__xHashMap i64 -> i64
fn StylesValidationFactory__s_getInstance_1__pO__xHashMap (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (StylesValidationFactory__clinit)
    local l_hashMap : i64 = p_hashMap
    local l_stylesDocument : i64 = (jm_get_1__hS (deref l_hashMap) (NameSpaceRequestParamData__sget_DOCUMENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getInstance_1__hO__xDocument (StylesValidationFactory__s_getInstance_0) (deref l_stylesDocument))

