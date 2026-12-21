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
# jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
# jclass ImageTypes extends Object
# jfield ImageTypes vector
global ImageTypes__sinit = 0:i64
# jsig ImageTypes__clinit -> i64
fn ImageTypes__clinit ()
    returning i64
    if ((deref ImageTypes__sinit) != 0:i64)
        return 0:i64
    ImageTypes__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageTypes__initFields i64 -> i64
fn ImageTypes__initFields (this)
    returning i64
    let this = (jI this)
    (ImageTypes__uset_vector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageTypes__init_0 i64 -> i64
fn ImageTypes__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTypes__initFields this)
    return 0:i64
# jsig ImageTypes__new_0 -> i64
fn ImageTypes__new_0 ()
    returning i64
    (ImageTypes__clinit)
    local this : i64 = (jnew (deref jcid_ImageTypes) (deref jsize_ImageTypes))
    (ImageTypes__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageTypes__init_1 i64 i64 -> i64
fn ImageTypes__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTypes__initFields this)
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69802 : bool = true
    loop ()
        if (not (deref jfirst_N69802))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69802 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_childNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ImageActionScriptOutputData__sget_TYPE)) == 0:i64)))
            local l_nextImageTypeString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hU (jm_getVector_0 this) (InputImageType__s_getInstance_1__hS (deref l_nextImageTypeString)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jthrow (Exception__new_1 (jr_str "ImageTypes Unknown Node")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageTypes__new_1 i64 -> i64
fn ImageTypes__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (ImageTypes__clinit)
    local this : i64 = (jnew (deref jcid_ImageTypes) (deref jsize_ImageTypes))
    (ImageTypes__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageTypes__s_valueOf_1__pA i64 -> i64
fn ImageTypes__s_valueOf_1__pA (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (ImageTypes__clinit)
    local l_anyType : i64 = p_anyType
    local l_imageTypes : i64 = (ImageTypes__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70230 : bool = true
    loop ()
        if (not (deref jfirst_N70230))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70230 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_anyType))))))
            break;
        local l_imageType : i64 = (InputImageType__s_getInstance_1__hO__xString (jr_aget (deref l_anyType) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xInputImageType (jm_getVector_0 (deref l_imageTypes)) (deref l_imageType))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageTypes)
# jsig ImageTypes__m_getVector_0 i64 -> i64
fn ImageTypes__m_getVector_0 (this)
    returning i64
    let this = (jI this)
    return (ImageTypes__uget_vector this)
# jsig ImageTypes__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ImageTypes__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_newNode : i64 = (jm_createElement_1__hS (deref l_document) (ImageActionScriptOutputData__sget_TYPES))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (ImageTypes__uget_vector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70667 : bool = true
    loop ()
        if (not (deref jfirst_N70667))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70667 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_imageType : i64 = (jm_get_1__hI (ImageTypes__uget_vector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_newNode) (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (ImageActionScriptOutputData__sget_TYPE) (jm_getName_0 (deref l_imageType))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newNode)
# jsig ImageTypes__m_toString_0 i64 -> i64
fn ImageTypes__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "ImageTypes: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (ImageTypes__uget_vector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71087 : bool = true
    loop ()
        if (not (deref jfirst_N71087))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71087 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_imageType : i64 = (jm_get_1__hI (ImageTypes__uget_vector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_imageType)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ji ((deref l_size) - 1:i64)))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ", "))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

