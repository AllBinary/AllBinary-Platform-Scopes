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
# jpackage org.allbinary.logic.visual.dhtml.style.css
# jclass CssElementView extends Object implements DomNodeInterface
# jfield CssElementView logUtil commonStrings TITLE DESCRIPTION value title description cssElementVector cssPropertyVector
global CssElementView__sinit = 0:i64
# jsig CssElementView__clinit -> i64
fn CssElementView__clinit ()
    returning i64
    if ((deref CssElementView__sinit) != 0:i64)
        return 0:i64
    CssElementView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CssElementView__initFields i64 -> i64
fn CssElementView__initFields (this)
    returning i64
    let this = (jI this)
    (CssElementView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementView__uset_TITLE this (jr_str "title"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementView__uset_DESCRIPTION this (jr_str "description"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssElementView__init_0 i64 -> i64
fn CssElementView__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementView__initFields this)
    (CssElementView__uset_cssPropertyVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementView__uset_title this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    (CssElementView__uset_description this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    (CssElementView__uset_value this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    return 0:i64
# jsig CssElementView__new_0 -> i64
fn CssElementView__new_0 ()
    returning i64
    (CssElementView__clinit)
    local this : i64 = (jnew (deref jcid_CssElementView) (deref jsize_CssElementView))
    (CssElementView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssElementView__init_1 i64 i64 -> i64
fn CssElementView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementView__initFields this)
    loop ()
        local l_valueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_node)))
        if ((deref jexc) != 0:i64)
            break;
        (CssElementView__uset_value this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_valueNode)))
        if ((deref jexc) != 0:i64)
            break;
        local l_titleValueNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (CssElementView__uget_TITLE this) (jm_getChildNodes_0 (deref l_node)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_titleValueNode) != 0:i64)))
            (CssElementView__uset_title this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_titleValueNode)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (CssElementView__uset_title this (jgetf_EMPTY_STRING (deref l_stringUtil)))
            _;
        local l_descriptionValueNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (CssElementView__uget_DESCRIPTION this) (jm_getChildNodes_0 (deref l_node)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_descriptionValueNode) != 0:i64)))
            (CssElementView__uset_description this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_descriptionValueNode)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (CssElementView__uset_description this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CssElementView__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Value: ")) (CssElementView__uget_value this)) (jr_str "\x0ATitle: ")) (CssElementView__uget_title this)) (jr_str "\x0ADescription: ")) (CssElementView__uget_description this))) this (jgetf_CONSTRUCTOR (CssElementView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_cssElementStyleNodeVector : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (CssElementData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CssElementView__uget_logUtil this) (jr_concat (jr_str "Child Css Elements: ") (jr_strOfLong (jm_size_0 (deref l_cssElementStyleNodeVector)))) this (jr_str "CssElementView()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (CssElementView__uset_cssElementVector this (CssElementsValidationFactory__s_getInstance_1__hO__xBasicArrayList (deref l_cssElementStyleNodeVector)))
        if ((deref jexc) != 0:i64)
            break;
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        (CssElementView__uset_cssPropertyVector this (CssPropertiesValidationFactory__s_getInstance_1__hO__xNodeList (deref l_nodeList)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CssElementView__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Value: ")) (CssElementView__uget_value this)) (jr_str "\x0ATitle: ")) (CssElementView__uget_title this)) (jr_str "\x0ADescription: ")) (CssElementView__uget_description this))) this (jgetf_CONSTRUCTOR (CssElementView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (Exception__new_1 (jr_str "CssElementView")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssElementView__new_1 i64 -> i64
fn CssElementView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (CssElementView__clinit)
    local this : i64 = (jnew (deref jcid_CssElementView) (deref jsize_CssElementView))
    (CssElementView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssElementView__m_getValue_0 i64 -> i64
fn CssElementView__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (CssElementView__uget_value this)
# jsig CssElementView__m_toHashMap_0 i64 -> i64
fn CssElementView__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (DomData__sget_VALUE) (CssElementView__uget_value this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (CssElementView__uget_TITLE this) (CssElementView__uget_title this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (CssElementView__uget_DESCRIPTION this) (CssElementView__uget_description this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig CssElementView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CssElementView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CssElementView__uget_logUtil this) (jr_concat (jr_str "CssView HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toXmlNode"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_node : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (CssElementData__s_getInstance_0)) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (CssElementView__uget_cssPropertyVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74494 : bool = true
    loop ()
        if (not (deref jfirst_N74494))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74494 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_cssPropertyDomNodeInterface : i64 = (jm_get_1__hI (CssElementView__uget_cssPropertyVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_cssPropertyDomNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jm_size_0 (CssElementView__uget_cssElementVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74736 : bool = true
    loop ()
        if (not (deref jfirst_N74736))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74736 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        local l_cssElementDomNodeInterface : i64 = (jm_get_1__hI (CssElementView__uget_cssElementVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_cssElementDomNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

