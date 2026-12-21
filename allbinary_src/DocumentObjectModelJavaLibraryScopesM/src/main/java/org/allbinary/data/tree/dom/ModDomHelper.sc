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
# jpackage org.allbinary.data.tree.dom
# jclass ModDomHelper extends Object
global ModDomHelper__sinit = 0:i64
# jsig ModDomHelper__clinit -> i64
fn ModDomHelper__clinit ()
    returning i64
    if ((deref ModDomHelper__sinit) != 0:i64)
        return 0:i64
    ModDomHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ModDomHelper__initFields i64 -> i64
fn ModDomHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ModDomHelper__init_0 i64 -> i64
fn ModDomHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ModDomHelper__initFields this)
    return 0:i64
# jsig ModDomHelper__new_0 -> i64
fn ModDomHelper__new_0 ()
    returning i64
    (ModDomHelper__clinit)
    local this : i64 = (jnew (deref jcid_ModDomHelper) (deref jsize_ModDomHelper))
    (ModDomHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ModDomHelper__s_createTextNode_3__pOSS i64 i64 i64 -> i64
fn ModDomHelper__s_createTextNode_3__pOSS (p_document p_name p_text)
    returning i64
    let p_document = (jI p_document)
    let p_name = (jI p_name)
    let p_text = (jI p_text)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_name : i64 = p_name
    local l_text : i64 = p_text
    local l_newValueNode : i64 = (jm_createElement_1__hS (deref l_document) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newValueTextNode : i64 = (jm_createTextNode_1__hS (deref l_document) (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_newValueNode) (deref l_newValueTextNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newValueNode)
# jsig ModDomHelper__s_createValueNode_2__pOS i64 i64 -> i64
fn ModDomHelper__s_createValueNode_2__pOS (p_document p_text)
    returning i64
    let p_document = (jI p_document)
    let p_text = (jI p_text)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_text : i64 = p_text
    return (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (DomData__sget_VALUE) (deref l_text))
# jsig ModDomHelper__s_createNameNode_2__pOS i64 i64 -> i64
fn ModDomHelper__s_createNameNode_2__pOS (p_document p_text)
    returning i64
    let p_document = (jI p_document)
    let p_text = (jI p_text)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_text : i64 = p_text
    return (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (DomData__sget_NAME) (deref l_text))
# jsig ModDomHelper__s_createIndexNode_2__pOI i64 i64 -> i64
fn ModDomHelper__s_createIndexNode_2__pOI (p_document p_index)
    returning i64
    let p_document = (jI p_document)
    let p_index = (jI p_index)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_index : i64 = p_index
    return (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (DomData__sget_INDEX) (jm_toString_0 (Integer__new_1 (deref l_index))))
# jsig ModDomHelper__s_createNameValueNodes_4__pOSSS i64 i64 i64 i64 -> i64
fn ModDomHelper__s_createNameValueNodes_4__pOSSS (p_document p_elementName p_nameText p_valueText)
    returning i64
    let p_document = (jI p_document)
    let p_elementName = (jI p_elementName)
    let p_nameText = (jI p_nameText)
    let p_valueText = (jI p_valueText)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_elementName : i64 = p_elementName
    local l_nameText : i64 = p_nameText
    local l_valueText : i64 = p_valueText
    local l_newNode : i64 = (jm_createElement_1__hS (deref l_document) (deref l_elementName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_newNode) (ModDomHelper__s_createNameNode_2__hOS__xDocument_String (deref l_document) (deref l_nameText)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_newNode) (ModDomHelper__s_createValueNode_2__hOS__xDocument_String (deref l_document) (deref l_valueText)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newNode)
# jsig ModDomHelper__s_createNameValueNodes_3__pOSS i64 i64 i64 -> i64
fn ModDomHelper__s_createNameValueNodes_3__pOSS (p_document p_elementNameAndNameText p_valueText)
    returning i64
    let p_document = (jI p_document)
    let p_elementNameAndNameText = (jI p_elementNameAndNameText)
    let p_valueText = (jI p_valueText)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_elementNameAndNameText : i64 = p_elementNameAndNameText
    local l_valueText : i64 = p_valueText
    local l_newNode : i64 = (ModDomHelper__s_createNameValueNodes_4__hOSSS__xDocument_String_String_String (deref l_document) (deref l_elementNameAndNameText) (deref l_elementNameAndNameText) (deref l_valueText))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newNode)
# jsig ModDomHelper__s_createNameValueIndexNodes_4__pOSIS i64 i64 i64 i64 -> i64
fn ModDomHelper__s_createNameValueIndexNodes_4__pOSIS (p_document p_elementNameAndNameText p_index p_valueText)
    returning i64
    let p_document = (jI p_document)
    let p_elementNameAndNameText = (jI p_elementNameAndNameText)
    let p_index = (jI p_index)
    let p_valueText = (jI p_valueText)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_elementNameAndNameText : i64 = p_elementNameAndNameText
    local l_index : i64 = p_index
    local l_valueText : i64 = p_valueText
    local l_newNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_elementNameAndNameText) (deref l_valueText))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_newNode) (ModDomHelper__s_createIndexNode_2__hOI__xDocument_int (deref l_document) (deref l_index)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newNode)
# jsig ModDomHelper__s_createNameValueNodes_3__pOSO i64 i64 i64 -> i64
fn ModDomHelper__s_createNameValueNodes_3__pOSO (p_document p_rootNode p_hashMap)
    returning i64
    let p_document = (jI p_document)
    let p_rootNode = (jI p_rootNode)
    let p_hashMap = (jI p_hashMap)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_rootNode : i64 = p_rootNode
    local l_hashMap : i64 = p_hashMap
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (deref l_rootNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModDomHelper__s_createNameValueNodes_3__hOOO__xDocument_Node_HashMap (deref l_document) (deref l_node) (deref l_hashMap))
# jsig ModDomHelper__s_createNameValueNodes_3__pOOO i64 i64 i64 -> i64
fn ModDomHelper__s_createNameValueNodes_3__pOOO (p_document p_node p_hashMap)
    returning i64
    let p_document = (jI p_document)
    let p_node = (jI p_node)
    let p_hashMap = (jI p_hashMap)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_node : i64 = p_node
    local l_hashMap : i64 = p_hashMap
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_i : i64 = 0:i64
    local jfirst_N70728 : bool = true
    loop ()
        if (not (deref jfirst_N70728))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N70728 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_objectKey : i64 = (jr_aget (deref l_keyArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_name : i64 = (deref l_objectKey)
        local l_anyType : i64 = (jm_get_1__hO__xAny (deref l_hashMap) (deref l_objectKey))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_anyType) == 0:i64)))
            local l_value : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
            (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb (jisa (jclass (deref l_anyType)) (deref jcid_String))))
                local l_value : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (deref l_anyType))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb (jisa (jclass (deref l_anyType)) (deref jcid_HashMap))))
                    (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (deref l_name) (deref l_hashMap)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jthrow (Exception__new_1 (jr_concat (jr_str "HashMap value is the wrong instance and is: ") (ClassUtil__s_viewAll_2__hOS__xAny_String (deref l_anyType) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig ModDomHelper__s_createNameValueNodes_4__pOSSO i64 i64 i64 i64 -> i64
fn ModDomHelper__s_createNameValueNodes_4__pOSSO (p_document p_rootNodeName p_duplicateNodeName p_valueVector)
    returning i64
    let p_document = (jI p_document)
    let p_rootNodeName = (jI p_rootNodeName)
    let p_duplicateNodeName = (jI p_duplicateNodeName)
    let p_valueVector = (jI p_valueVector)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_rootNodeName : i64 = p_rootNodeName
    local l_duplicateNodeName : i64 = p_duplicateNodeName
    local l_valueVector : i64 = p_valueVector
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (deref l_rootNodeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_valueVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N71707 : bool = true
    loop ()
        if (not (deref jfirst_N71707))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N71707 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_value : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hI (deref l_valueVector) (deref l_i)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_duplicateNodeName) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig ModDomHelper__s_createNameValueIndexNodes_4__pOSSO i64 i64 i64 i64 -> i64
fn ModDomHelper__s_createNameValueIndexNodes_4__pOSSO (p_document p_rootNodeName p_duplicateNodeName p_valueVector)
    returning i64
    let p_document = (jI p_document)
    let p_rootNodeName = (jI p_rootNodeName)
    let p_duplicateNodeName = (jI p_duplicateNodeName)
    let p_valueVector = (jI p_valueVector)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_rootNodeName : i64 = p_rootNodeName
    local l_duplicateNodeName : i64 = p_duplicateNodeName
    local l_valueVector : i64 = p_valueVector
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (deref l_rootNodeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_valueVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72200 : bool = true
    loop ()
        if (not (deref jfirst_N72200))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72200 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_value : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hI (deref l_valueVector) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueIndexNodes_4__hOSIS__xDocument_String_int_String (deref l_document) (deref l_duplicateNodeName) (deref l_index) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig ModDomHelper__s_createNodeWithValueNodes_3__pOSO i64 i64 i64 -> i64
fn ModDomHelper__s_createNodeWithValueNodes_3__pOSO (p_document p_rootNode p_hashMap)
    returning i64
    let p_document = (jI p_document)
    let p_rootNode = (jI p_rootNode)
    let p_hashMap = (jI p_hashMap)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_rootNode : i64 = p_rootNode
    local l_hashMap : i64 = p_hashMap
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (deref l_rootNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModDomHelper__s_createNodeWithValueNodes_3__hOOO__xDocument_Node_HashMap (deref l_document) (deref l_node) (deref l_hashMap))
# jsig ModDomHelper__s_createNodeWithValueNodes_3__pOOO i64 i64 i64 -> i64
fn ModDomHelper__s_createNodeWithValueNodes_3__pOOO (p_document p_node p_hashMap)
    returning i64
    let p_document = (jI p_document)
    let p_node = (jI p_node)
    let p_hashMap = (jI p_hashMap)
    (ModDomHelper__clinit)
    local l_document : i64 = p_document
    local l_node : i64 = p_node
    local l_hashMap : i64 = p_hashMap
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_i : i64 = 0:i64
    local jfirst_N72938 : bool = true
    loop ()
        if (not (deref jfirst_N72938))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N72938 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_name : i64 = (jr_aget (deref l_keyArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

