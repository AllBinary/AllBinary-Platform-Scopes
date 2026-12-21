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
# jpackage org.allbinary.logic.communication.http.request
# jclass NameSpaceRequestParams extends RequestParams
# jfield NameSpaceRequestParams logUtil
global NameSpaceRequestParams__sinit = 0:i64
# jsig NameSpaceRequestParams__clinit -> i64
fn NameSpaceRequestParams__clinit ()
    returning i64
    if ((deref NameSpaceRequestParams__sinit) != 0:i64)
        return 0:i64
    NameSpaceRequestParams__sinit = 1:i64
    (RequestParams__clinit)
    return 0:i64
# jsig NameSpaceRequestParams__initFields i64 -> i64
fn NameSpaceRequestParams__initFields (this)
    returning i64
    let this = (jI this)
    (NameSpaceRequestParams__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NameSpaceRequestParams__init_0 i64 -> i64
fn NameSpaceRequestParams__init_0 (this)
    returning i64
    let this = (jI this)
    (RequestParams__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NameSpaceRequestParams__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "Constructing empty") this (jgetf_CONSTRUCTOR (NameSpaceRequestParams__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig NameSpaceRequestParams__new_0 -> i64
fn NameSpaceRequestParams__new_0 ()
    returning i64
    (NameSpaceRequestParams__clinit)
    local this : i64 = (jnew (deref jcid_NameSpaceRequestParams) (deref jsize_NameSpaceRequestParams))
    (NameSpaceRequestParams__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NameSpaceRequestParams__init_1 i64 i64 -> i64
fn NameSpaceRequestParams__init_1 (this p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_httpServletRequest : i64 = p_httpServletRequest
    (RequestParams__init_1 this (deref l_httpServletRequest))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NameSpaceRequestParams__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "Constructing from HttpServletRequest") this (jgetf_CONSTRUCTOR (NameSpaceRequestParams__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig NameSpaceRequestParams__new_1 i64 -> i64
fn NameSpaceRequestParams__new_1 (p_httpServletRequest)
    returning i64
    let p_httpServletRequest = (jI p_httpServletRequest)
    (NameSpaceRequestParams__clinit)
    local this : i64 = (jnew (deref jcid_NameSpaceRequestParams) (deref jsize_NameSpaceRequestParams))
    (NameSpaceRequestParams__init_1 (deref this) p_httpServletRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NameSpaceRequestParams__init_b_1 i64 i64 -> i64
fn NameSpaceRequestParams__init_b_1 (this p_pageContext)
    returning i64
    let this = (jI this)
    let p_pageContext = (jI p_pageContext)
    local l_pageContext : i64 = p_pageContext
    (RequestParams__init_1 this (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NameSpaceRequestParams__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "Constructing from PageContext") this (jgetf_CONSTRUCTOR (NameSpaceRequestParams__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig NameSpaceRequestParams__new_b_1 i64 -> i64
fn NameSpaceRequestParams__new_b_1 (p_pageContext)
    returning i64
    let p_pageContext = (jI p_pageContext)
    (NameSpaceRequestParams__clinit)
    local this : i64 = (jnew (deref jcid_NameSpaceRequestParams) (deref jsize_NameSpaceRequestParams))
    (NameSpaceRequestParams__init_b_1 (deref this) p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NameSpaceRequestParams__m_createPackageNode_3__pOSO__xDocument_String_HashMap i64 i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_createPackageNode_3__pOSO__xDocument_String_HashMap (this p_document p_packageName p_packagePropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    let p_packageName = (jI p_packageName)
    let p_packagePropertiesHashMap = (jI p_packagePropertiesHashMap)
    local l_document : i64 = p_document
    local l_packageName : i64 = p_packageName
    local l_packagePropertiesHashMap : i64 = p_packagePropertiesHashMap
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (deref l_packageName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertyKeySet : i64 = (jm_keySet_0 (deref l_packagePropertiesHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertyKeySetArray : i64 = (jm_toArray_0 (deref l_propertyKeySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_propertyKeySetArray))
    local l_index : i64 = 0:i64
    local jfirst_N72974 : bool = true
    loop ()
        if (not (deref jfirst_N72974))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72974 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_propertyName : i64 = (jr_aget (deref l_propertyKeySetArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_propertyValue : i64 = (jm_get_1__hS (deref l_packagePropertiesHashMap) (deref l_propertyName))
        if ((deref jexc) != 0:i64)
            break;
        local l_propertyNode : i64 = (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (deref l_propertyName) (deref l_propertyValue))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_node) (deref l_propertyNode))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig NameSpaceRequestParams__m_createPackageMultiNode_4__pOOSO__xDocument_NameSpaceRequestParam_String_HashMap i64 i64 i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_createPackageMultiNode_4__pOOSO__xDocument_NameSpaceRequestParam_String_HashMap (this p_document p_nameSpaceRequestParam p_packageName p_packagePropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    let p_nameSpaceRequestParam = (jI p_nameSpaceRequestParam)
    let p_packageName = (jI p_packageName)
    let p_packagePropertiesHashMap = (jI p_packagePropertiesHashMap)
    local l_document : i64 = p_document
    local l_nameSpaceRequestParam : i64 = p_nameSpaceRequestParam
    local l_packageName : i64 = p_packageName
    local l_packagePropertiesHashMap : i64 = p_packagePropertiesHashMap
    local l_beginIndex : i64 = (String__m_indexOfChar_1 (deref l_packageName) 91:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_indexValue : i64 = (jm_substring_2__hII (deref l_packageName) (ji ((deref l_beginIndex) + 1:i64)) (ji ((jm_length_0 (deref l_packageName)) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_multiElementPackage : i64 = (jm_substring_2__hII (deref l_packageName) 0:i64 (deref l_beginIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_selectedValue : i64 = (jm_getValue_0 (deref l_nameSpaceRequestParam))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertyValue : i64 = (jm_get_1__hS (deref l_packagePropertiesHashMap) (DomData__sget_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_1__hS (deref l_propertyValue) (NameSpaceRequestParamData__sget_VALUE)) != 0:i64)))
        l_selectedValue = (deref l_propertyValue)
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "\x0AAppending Multinode Element: ") (deref l_multiElementPackage)) (jr_str "[")) (deref l_indexValue)) (jr_str "] ")) (deref l_selectedValue)) this (jr_str "createPackageMultiNode"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_nextNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_multiElementPackage) (deref l_selectedValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_indexNode : i64 = (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (DomData__sget_INDEX) (deref l_indexValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_nextNode) (deref l_indexNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_nextNode)
# jsig NameSpaceRequestParams__m_getRootNode_3__pSOO__xString_HashMap_Document i64 i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_getRootNode_3__pSOO__xString_HashMap_Document (this p_rootElementPackage p_packagePropertiesHashMap p_document)
    returning i64
    let this = (jI this)
    let p_rootElementPackage = (jI p_rootElementPackage)
    let p_packagePropertiesHashMap = (jI p_packagePropertiesHashMap)
    let p_document = (jI p_document)
    local l_rootElementPackage : i64 = p_rootElementPackage
    local l_packagePropertiesHashMap : i64 = p_packagePropertiesHashMap
    local l_document : i64 = p_document
    local l_rootNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (deref l_rootElementPackage) (jm_getChildNodes_0 (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_rootNode) == 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "\x0AAppending Document Root: ") (jr_str "\x0AElementName: ")) (deref l_rootElementPackage)) (jr_str "\x0AProperties: ")) (jm_toString_0 (deref l_packagePropertiesHashMap))) this (jr_str "getRootNode"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_node : i64 = (jm_createPackageNode_3__hOSO__xDocument_String_HashMap this (deref l_document) (deref l_rootElementPackage) (deref l_packagePropertiesHashMap))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendChild_1__hO__xNode (deref l_document) (deref l_node))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_str "\x0AAppended Document Created: ") (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))) this (jr_str "getRootNode"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_node)
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "\x0AUsing Existing Root Node") this (jr_str "getRootNode"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_rootNode)
# jsig NameSpaceRequestParams__m_addNewProperties_3__pOOO__xDocument_Node_HashMap i64 i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_addNewProperties_3__pOOO__xDocument_Node_HashMap (this p_document p_node p_nextPackagePropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    let p_node = (jI p_node)
    let p_nextPackagePropertiesHashMap = (jI p_nextPackagePropertiesHashMap)
    local l_document : i64 = p_document
    local l_node : i64 = p_node
    local l_nextPackagePropertiesHashMap : i64 = p_nextPackagePropertiesHashMap
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jm_toString_0 (jm_append_1__hU (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "\x0AAdding Any New Properties: ")) (jm_toString_0 (deref l_nextPackagePropertiesHashMap))) (jr_str "\x0Ato node: ")) (jm_getNodeName_0 (deref l_node)))) this (jr_str "addNewProperties"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_propertyNameSet : i64 = (jm_keySet_0 (deref l_nextPackagePropertiesHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertyNameSetArray : i64 = (jm_toArray_0 (deref l_propertyNameSet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_propertyNameSetArray))
    local l_index : i64 = 0:i64
    local jfirst_N75295 : bool = true
    loop ()
        if (not (deref jfirst_N75295))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75295 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextPropertyName : i64 = (jr_aget (deref l_propertyNameSetArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_propertyValue : i64 = (jm_getNonNull_1__hO__xString (StringUtil__s_getInstance_0) (jm_get_1__hS (deref l_nextPackagePropertiesHashMap) (deref l_nextPropertyName)))
        if ((deref jexc) != 0:i64)
            break;
        local l_valueNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (deref l_nextPropertyName) (jm_getChildNodes_0 (deref l_node)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_valueNode) != 0:i64)))
            local l_existingElementNodeTextNodeValue : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_valueNode))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "\x0AIf property: \"") (deref l_nextPropertyName)) (jr_str " is the same as:\x0A")) (jr_str "Node: ")) (jr_strOf (jm_getNodeName_0 (deref l_node)))) (jr_str " then: ")) (deref l_propertyValue)) (jr_str "==")) (deref l_existingElementNodeTextNodeValue)) this (jr_str "addNewProperties"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jm_compareTo_1__hS (deref l_propertyValue) (deref l_existingElementNodeTextNodeValue)) != 0:i64)))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "At least one Property from NameSpaceRequest Package was different from Node") this (jr_str "addNewProperties"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jthrow (Exception__new_1 (jr_str "Property Modifications Should Not Occur")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Adding a new Property: ") (deref l_nextPropertyName)) (jr_str "=")) (deref l_propertyValue)) this (jr_str "addNewProperties"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_newPropertyNode : i64 = (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (deref l_nextPropertyName) (deref l_propertyValue))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_node) (deref l_newPropertyNode))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig NameSpaceRequestParams__m_isElementValueTextNodeEqual_2__pOO__xHashMap_Node i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_isElementValueTextNodeEqual_2__pOO__xHashMap_Node (this p_nextPackagePropertiesHashMap p_node)
    returning i64
    let this = (jI this)
    let p_nextPackagePropertiesHashMap = (jI p_nextPackagePropertiesHashMap)
    let p_node = (jI p_node)
    local l_nextPackagePropertiesHashMap : i64 = p_nextPackagePropertiesHashMap
    local l_node : i64 = p_node
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "\x0AComparing the value property in: ") (jm_toString_0 (deref l_nextPackagePropertiesHashMap))) (jr_str "\x0Ato node child leaves of node: ")) (jr_strOf (jm_getNodeName_0 (deref l_node)))) this (jr_str "isElementValueTextNodeEqual"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_propertyValue : i64 = (jm_get_1__hS (deref l_nextPackagePropertiesHashMap) (DomData__sget_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_valueNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_valueNode) != 0:i64)))
        local l_existingElementNodeTextNodeValue : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_valueNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_compareTo_1__hS (deref l_propertyValue) (deref l_existingElementNodeTextNodeValue)) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "Value Node is the same") this (jr_str "isElementValueTextNodeEqual"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 1:i64
        _;
    else
        return 1:i64
    return 0:i64
# jsig NameSpaceRequestParams__m_isElementValueTextNodeUnique_2__pOO__xHashMap_BasicArrayList i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_isElementValueTextNodeUnique_2__pOO__xHashMap_BasicArrayList (this p_nextPackagePropertiesHashMap p_elementNodeVector)
    returning i64
    let this = (jI this)
    let p_nextPackagePropertiesHashMap = (jI p_nextPackagePropertiesHashMap)
    let p_elementNodeVector = (jI p_elementNodeVector)
    local l_nextPackagePropertiesHashMap : i64 = p_nextPackagePropertiesHashMap
    local l_elementNodeVector : i64 = p_elementNodeVector
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_str "\x0AComparing Properties of: ") (jr_strOfLong (jm_size_0 (deref l_elementNodeVector)))) (jr_str " Nodes")) this (jr_str "isElementValueTextNodeUnique"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_size : i64 = (jm_size_0 (deref l_elementNodeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77222 : bool = true
    loop ()
        if (not (deref jfirst_N77222))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77222 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_existingElementNode : i64 = (jm_get_1__hI (deref l_elementNodeVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isElementValueTextNodeEqual_2__hOO__xHashMap_Node this (deref l_nextPackagePropertiesHashMap) (deref l_existingElementNode)))
            return (deref l_index)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return -1:i64
# jsig NameSpaceRequestParams__m_addChildren_3__pOOO__xDocument_Node_NameSpaceRequestParam i64 i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_addChildren_3__pOOO__xDocument_Node_NameSpaceRequestParam (this p_document p_rootNode p_nameSpaceRequestParam)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    let p_rootNode = (jI p_rootNode)
    let p_nameSpaceRequestParam = (jI p_nameSpaceRequestParam)
    local l_document : i64 = p_document
    local l_rootNode : i64 = p_rootNode
    local l_nameSpaceRequestParam : i64 = p_nameSpaceRequestParam
    local l_node : i64 = (deref l_rootNode)
    local l_packageVector : i64 = (jm_getPackages_0 (deref l_nameSpaceRequestParam))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_packageVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N77641 : bool = true
    loop ()
        if (not (deref jfirst_N77641))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77641 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextPackageName : i64 = (jm_get_1__hI (deref l_packageVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hU (jm_append_1__hS (StringMaker__new_0) (jr_str "\x0ATrying to Add Child to Node: ")) (jm_getNodeName_0 (deref l_node))) (jr_str "\x0Awith new PackageName: ")) (deref l_nextPackageName))) this (jr_str "addChildren"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_nextPackagePropertiesHashMap : i64 = (jm_getPackageProperties_1__hI (deref l_nameSpaceRequestParam) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_elementNodeVector : i64 = (DomSearchHelper__s_getAllNodesNoThrow_2__hSU (deref l_nextPackageName) (jm_getChildNodes_0 (deref l_node)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_str "\x0ADocument Contains ") (jr_strOfLong (jm_size_0 (deref l_elementNodeVector)))) (jr_str " Node(s) With Same Name")) this (jr_str "addChildren"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_isElementValueTextNodeUniqueIndex : i64 = (jm_isElementValueTextNodeUnique_2__hOO__xHashMap_BasicArrayList this (deref l_nextPackagePropertiesHashMap) (deref l_elementNodeVector))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jm_size_0 (deref l_elementNodeVector)) == 0:i64))) or (jt (jb ((deref l_isElementValueTextNodeUniqueIndex) == -1:i64)))))) and (jt (jnot (jm_endsWith_1__hS (deref l_nextPackageName) (jgetf_BRACKET_CLOSE (CommonSeps__s_getInstance_0))))))))
            local l_nextNode : i64 = (jm_createPackageNode_3__hOSO__xDocument_String_HashMap this (deref l_document) (deref l_nextPackageName) (deref l_nextPackagePropertiesHashMap))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_node) (deref l_nextNode))
            if ((deref jexc) != 0:i64)
                break;
            l_node = (deref l_nextNode)
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_str "\x0AAppended Package: ") (jr_strOf (jm_getNodeName_0 (deref l_node)))) this (jr_str "addChildren"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_str "\x0AAppended Document Created: ") (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))) this (jr_str "addChildren"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jm_endsWith_1__hS (deref l_nextPackageName) (jgetf_BRACKET_CLOSE (CommonSeps__s_getInstance_0))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "Package is MultiNode: just append") this (jr_str "addChildren"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                local l_nextNode : i64 = (jm_createPackageMultiNode_4__hOOSO__xDocument_NameSpaceRequestParam_String_HashMap this (deref l_document) (deref l_nameSpaceRequestParam) (deref l_nextPackageName) (deref l_nextPackagePropertiesHashMap))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hO__xNode (deref l_node) (deref l_nextNode))
                if ((deref jexc) != 0:i64)
                    break;
                l_node = (deref l_nextNode)
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_str "\x0AAppended Multinode Element: ") (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))) this (jr_str "addChildren"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            else
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "Value Node already exists: Now compare (properties to leaf nodes)") this (jr_str "addChildren"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                local l_nodeNameDuplicateNode : i64 = (jm_get_1__hI (deref l_elementNodeVector) (deref l_isElementValueTextNodeUniqueIndex))
                if ((deref jexc) != 0:i64)
                    break;
                l_node = (jm_addNewProperties_3__hOOO__xDocument_Node_HashMap this (deref l_document) (deref l_nodeNameDuplicateNode) (deref l_nextPackagePropertiesHashMap))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_str "\x0ADuplicate Node Found: Moving to next child ^") this (jr_str "addChildre"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig NameSpaceRequestParams__m_addNameSpace_3__pSSO__xString_String_Document i64 i64 i64 i64 -> i64
fn NameSpaceRequestParams__m_addNameSpace_3__pSSO__xString_String_Document (this p_key p_value p_document)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    let p_document = (jI p_document)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    local l_document : i64 = p_document
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "NameSpace key: ")) (deref l_key)) (jr_str " Value: ")) (deref l_value))) this (jr_str "addNameSpace"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_nameSpaceRequestParam : i64 = (NameSpaceRequestParam__new_2 (deref l_key) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_packageVector : i64 = (jm_getPackages_0 (deref l_nameSpaceRequestParam))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_packageVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79922 : bool = true
    loop ()
        if (not (deref jfirst_N79922))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79922 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_packageName : i64 = (jm_get_1__hI (deref l_packageVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_packagePropertiesHashMap : i64 = (jm_getPackageProperties_1__hI (deref l_nameSpaceRequestParam) (jm_indexOf_1__hS (deref l_packageVector) (deref l_packageName)))
        if ((deref jexc) != 0:i64)
            break;
        local l_rootNode : i64 = (jm_getRootNode_3__hSOO__xString_HashMap_Document this (deref l_packageName) (deref l_packagePropertiesHashMap) (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ji ((deref l_size) - 1:i64)))))
            return (jm_addChildren_3__hOOO__xDocument_Node_NameSpaceRequestParam this (deref l_document) (deref l_rootNode) (deref l_nameSpaceRequestParam))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig NameSpaceRequestParams__m_toHashMap_0 i64 -> i64
fn NameSpaceRequestParams__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (DomDocumentHelper__s_create_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keys : i64 = (jm_keySet_0 (jm_getMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keys))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySize : i64 = (jr_alen (deref l_keyArray))
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_str "NameSpace Request Size: ") (jr_strOfLong (jm_size_0 (deref l_keys)))) this (jr_str "toHashMap"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_i : i64 = 0:i64
    local jfirst_N80781 : bool = true
    loop ()
        if (not (deref jfirst_N80781))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N80781 = false
        if (not (jt (jb ((deref l_i) < (deref l_keySize)))))
            break;
        local l_key : i64 = (jr_aget (deref l_keyArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_get_1__hS (jm_getMap_0 this) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        local l_className : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_str "Request Param Class: ") (deref l_className)) this (jr_str "toHashMap"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb (jisa (jclass (jm_get_1__hS (jm_getMap_0 this) (deref l_key))) (deref jcid_String))))
            local l_value : i64 = (jm_get_1__hS (jm_getMap_0 this) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_indexOf_1__hS (deref l_key) (NameSpaceRequestParamData__sget_NAME)) < 0:i64)))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Not NameSpace key: ") (deref l_key)) (jr_str " Value: ")) (deref l_value)) this (jr_str "toHashMap()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_put_2__hOO__xString_String (deref l_hashMap) (jr_newString1 (deref l_key)) (jr_newString1 (deref l_value)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                l_document = (jm_addNameSpace_3__hOOO__xString_String_Document this (jr_newString1 (deref l_key)) (jr_newString1 (deref l_value)) (deref l_document))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jb (jisa (jclass (jm_get_1__hS (jm_getMap_0 this) (deref l_key))) (deref jcid_JArray))))
                local l_values : i64 = (jm_get_1__hS (jm_getMap_0 this) (deref l_key))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_indexOf_1__hS (deref l_key) (NameSpaceRequestParamData__sget_NAME)) < 0:i64)))
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Not NameSpace key: ") (deref l_key)) (jr_str " Value: ")) (jr_aget (deref l_values) 0:i64)) this (jr_str "toHashMap()"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    (jm_put_2__hOO__xString_String (deref l_hashMap) (jr_newString1 (deref l_key)) (jr_newString1 (jr_aget (deref l_values) 0:i64)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    l_document = (jm_addNameSpace_3__hOOO__xString_String_Document this (jr_newString1 (deref l_key)) (jr_newString1 (jr_aget (deref l_values) 0:i64)) (deref l_document))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParams__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "NameSpaceRequestParams: ") (jm_toString_0 (jm_getMap_0 this))) (jr_str "\x0AtoHashMap(): ")) (jm_toString_0 (deref l_hashMap))) (jr_str "\x0ADocument Created: ")) (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))) this (jr_str "toHashMap()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_put_2__hSO__xString_Document (deref l_hashMap) (NameSpaceRequestParamData__sget_DOCUMENT) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)

