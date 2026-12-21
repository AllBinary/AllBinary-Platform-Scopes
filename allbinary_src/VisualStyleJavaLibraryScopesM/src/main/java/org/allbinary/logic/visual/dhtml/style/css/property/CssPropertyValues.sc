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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property
# jclass CssPropertyValues extends Object implements DomNodeInterface
# jfield CssPropertyValues logUtil propertyValueVector
global CssPropertyValues__sinit = 0:i64
# jsig CssPropertyValues__clinit -> i64
fn CssPropertyValues__clinit ()
    returning i64
    if ((deref CssPropertyValues__sinit) != 0:i64)
        return 0:i64
    CssPropertyValues__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CssPropertyValues__initFields i64 -> i64
fn CssPropertyValues__initFields (this)
    returning i64
    let this = (jI this)
    (CssPropertyValues__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyValues__init_0 i64 -> i64
fn CssPropertyValues__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyValues__initFields this)
    (CssPropertyValues__uset_propertyValueVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyValues__new_0 -> i64
fn CssPropertyValues__new_0 ()
    returning i64
    (CssPropertyValues__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyValues) (deref jsize_CssPropertyValues))
    (CssPropertyValues__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssPropertyValues__init_1 i64 i64 -> i64
fn CssPropertyValues__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyValues__initFields this)
    local l_indexPropertyValueHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyValues__uset_propertyValueVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cssPropertyNodeVector : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (CssPropertyValueData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_STYLE (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CssPropertyValues__uget_logUtil this) (jr_concat (jr_str "Number Of Properties: ") (jr_strOfLong (jm_size_0 (deref l_cssPropertyNodeVector)))) this (jr_str "CssProperties()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_size : i64 = (jm_size_0 (deref l_cssPropertyNodeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71927 : bool = true
    loop ()
        if (not (deref jfirst_N71927))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71927 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_cssPropertyValueNode : i64 = (jm_get_1__hI (deref l_cssPropertyNodeVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_valueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_cssPropertyValueNode)))
        if ((deref jexc) != 0:i64)
            break;
        local l_propertyValue : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_valueNode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_STYLE (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CssPropertyValues__uget_logUtil this) (jr_concat (jr_str "Property Value: ") (deref l_propertyValue)) this (jr_str "CssProperties()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_indexNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_INDEX) (jm_getChildNodes_0 (deref l_cssPropertyValueNode)))
        if ((deref jexc) != 0:i64)
            break;
        local l_indexValue : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_indexNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_indexPropertyValueHashMap) (deref l_indexValue) (deref l_propertyValue))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jm_size_0 (jm_keySet_0 (deref l_indexPropertyValueHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72536 : bool = true
    loop ()
        if (not (deref jfirst_N72536))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72536 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        local l_indexInt : i64 = (Integer__new_1 (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_propertyValue : i64 = (jm_get_1__hS (deref l_indexPropertyValueHashMap) (jm_toString_0 (deref l_indexInt)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (CssPropertyValues__uget_propertyValueVector this) (deref l_propertyValue))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyValues__new_1 i64 -> i64
fn CssPropertyValues__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (CssPropertyValues__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyValues) (deref jsize_CssPropertyValues))
    (CssPropertyValues__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssPropertyValues__m_toHashMap_0 i64 -> i64
fn CssPropertyValues__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cssPropertyValueData : i64 = (CssPropertyValueData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (CssPropertyValues__uget_propertyValueVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73074 : bool = true
    loop ()
        if (not (deref jfirst_N73074))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73074 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_value : i64 = (jm_get_1__hI (CssPropertyValues__uget_propertyValueVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (deref l_cssPropertyValueData)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BRACKET_OPEN (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BRACKET_CLOSE (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (deref l_stringBuffer)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        l_index = (ji ((deref l_index) + 1:i64))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig CssPropertyValues__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CssPropertyValues__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_hashMap : i64 = (jm_toHashMap_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (CssPropertyValues__uget_logUtil this) (jr_concat (jr_str "CssPropertyValues HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toXmlNode()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ModDomHelper__s_createNameValueIndexNodes_4__hOSSO (deref l_document) (jgetf_VALUES (CssPropertyData__s_getInstance_0)) (jgetf_NAME (CssPropertyValueData__s_getInstance_0)) (CssPropertyValues__uget_propertyValueVector this))

