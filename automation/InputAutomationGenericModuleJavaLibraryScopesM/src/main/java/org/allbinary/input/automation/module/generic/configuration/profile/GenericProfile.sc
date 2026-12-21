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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile
# jclass GenericProfile extends Object
# jfield GenericProfile logUtil name vector genericProfileActions
global GenericProfile__sinit = 0:i64
# jsig GenericProfile__clinit -> i64
fn GenericProfile__clinit ()
    returning i64
    if ((deref GenericProfile__sinit) != 0:i64)
        return 0:i64
    GenericProfile__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GenericProfile__initFields i64 -> i64
fn GenericProfile__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfile__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfile__init_1 i64 i64 -> i64
fn GenericProfile__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfile__initFields this)
    (jm_setName_1__hS this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfile__uset_vector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfile__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Name: ") (jm_getName_0 this)) (jr_str " Child Nodes: ")) (jr_strOf (jm_getLength_0 (deref l_nodeList)))) this (jr_str "Contructor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72417 : bool = true
    loop ()
        if (not (deref jfirst_N72417))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72417 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_profileNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_profileNode)) (GenericProfileDataWorkerData__sget_NAME)) == 0:i64)))
            local l_genericProfileDataWorkerType : i64 = (GenericProfileDataWorkerType__s_getInstance_1__hO__xNode (deref l_profileNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (GenericProfile__uget_logUtil this) (jr_concat (jr_str "Adding GenericProfileDataWorkerType: ") (jm_toString_0 (deref l_genericProfileDataWorkerType))) this (jr_str "Contructor"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xGenericProfileDataWorkerType (GenericProfile__uget_vector this) (deref l_genericProfileDataWorkerType))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfile__new_1 i64 -> i64
fn GenericProfile__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (GenericProfile__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfile) (deref jsize_GenericProfile))
    (GenericProfile__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfile__init_b_1 i64 i64 -> i64
fn GenericProfile__init_b_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfile__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfile__uset_vector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfile__new_b_1 i64 -> i64
fn GenericProfile__new_b_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (GenericProfile__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfile) (deref jsize_GenericProfile))
    (GenericProfile__init_b_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfile__m_getGenericProfileDataWorkerTypeVector_0 i64 -> i64
fn GenericProfile__m_getGenericProfileDataWorkerTypeVector_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfile__uget_vector this)
# jsig GenericProfile__m_add_1__pO__xGenericProfileDataWorkerType i64 i64 -> i64
fn GenericProfile__m_add_1__pO__xGenericProfileDataWorkerType (this p_genericProfileDataWorkerType)
    returning i64
    let this = (jI this)
    let p_genericProfileDataWorkerType = (jI p_genericProfileDataWorkerType)
    local l_genericProfileDataWorkerType : i64 = p_genericProfileDataWorkerType
    if (jt (jnot (jm_contains_1__hO__xGenericProfileDataWorkerType (GenericProfile__uget_vector this) (deref l_genericProfileDataWorkerType))))
        (jm_add_1__hO__xGenericProfileDataWorkerType (GenericProfile__uget_vector this) (deref l_genericProfileDataWorkerType))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericProfile__m_remove_1__pO__xGenericProfileDataWorkerType i64 i64 -> i64
fn GenericProfile__m_remove_1__pO__xGenericProfileDataWorkerType (this p_genericProfileDataWorkerType)
    returning i64
    let this = (jI this)
    let p_genericProfileDataWorkerType = (jI p_genericProfileDataWorkerType)
    local l_genericProfileDataWorkerType : i64 = p_genericProfileDataWorkerType
    (jm_remove_1__hO__xGenericProfileDataWorkerType (GenericProfile__uget_vector this) (deref l_genericProfileDataWorkerType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfile__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericProfile__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (GenericProfileData__sget_NAME) (GenericProfile__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (GenericProfile__uget_vector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73276 : bool = true
    loop ()
        if (not (deref jfirst_N73276))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73276 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_genericProfileDataWorkerType : i64 = (jm_get_1__hI (GenericProfile__uget_vector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_genericProfileDataWorkerType) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig GenericProfile__m_getName_0 i64 -> i64
fn GenericProfile__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfile__uget_name this)
# jsig GenericProfile__m_setName_1__pS i64 i64 -> i64
fn GenericProfile__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GenericProfile__uset_name this (deref l_name))
    return 0:i64
# jsig GenericProfile__m_getGenericProfileActions_0 i64 -> i64
fn GenericProfile__m_getGenericProfileActions_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfile__uget_genericProfileActions this)
# jsig GenericProfile__m_setGenericProfileActions_1__pO__xGenericProfileActions i64 i64 -> i64
fn GenericProfile__m_setGenericProfileActions_1__pO__xGenericProfileActions (this p_genericProfileActions)
    returning i64
    let this = (jI this)
    let p_genericProfileActions = (jI p_genericProfileActions)
    local l_genericProfileActions : i64 = p_genericProfileActions
    (GenericProfile__uset_genericProfileActions this (deref l_genericProfileActions))
    return 0:i64

