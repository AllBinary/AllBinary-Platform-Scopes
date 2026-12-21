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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
# jclass GenericProfileAction extends Object implements DomNodeInterface
# jfield GenericProfileAction logUtil name genericProfileActionScript genericProfileActionJPanel
global GenericProfileAction__sinit = 0:i64
# jsig GenericProfileAction__clinit -> i64
fn GenericProfileAction__clinit ()
    returning i64
    if ((deref GenericProfileAction__sinit) != 0:i64)
        return 0:i64
    GenericProfileAction__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GenericProfileAction__initFields i64 -> i64
fn GenericProfileAction__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfileAction__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileAction__init_2 i64 i64 i64 -> i64
fn GenericProfileAction__init_2 (this p_genericProfileActionJPanel p_node)
    returning i64
    let this = (jI this)
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    let p_node = (jI p_node)
    local l_genericProfileActionJPanel : i64 = p_genericProfileActionJPanel
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileAction__initFields this)
    local l_actionNameNode : i64 = (DomSearchHelper__s_getNode_2__hSU (GenericProfileActionData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionNameNode) != 0:i64)))
        (GenericProfileAction__uset_name this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_actionNameNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Profile Action Name Node Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setGenericProfileActionScript_1__hO__xGenericProfileActionScript this (GenericProfileActionScript__new_2 (GenericProfileAction__uget_genericProfileActionJPanel this) (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileAction__new_2 i64 i64 -> i64
fn GenericProfileAction__new_2 (p_genericProfileActionJPanel p_node)
    returning i64
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    let p_node = (jI p_node)
    (GenericProfileAction__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileAction) (deref jsize_GenericProfileAction))
    (GenericProfileAction__init_2 (deref this) p_genericProfileActionJPanel p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileAction__init_1 i64 i64 -> i64
fn GenericProfileAction__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileAction__initFields this)
    (GenericProfileAction__uset_name this (deref l_name))
    (jm_setGenericProfileActionScript_1__hO__xGenericProfileActionScript this (GenericProfileActionScript__new_1 (GenericProfileAction__uget_genericProfileActionJPanel this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileAction__new_1 i64 -> i64
fn GenericProfileAction__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (GenericProfileAction__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileAction) (deref jsize_GenericProfileAction))
    (GenericProfileAction__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileAction__m_getName_0 i64 -> i64
fn GenericProfileAction__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileAction__uget_name this)
# jsig GenericProfileAction__m_setName_1__pS i64 i64 -> i64
fn GenericProfileAction__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GenericProfileAction__uset_name this (deref l_name))
    return 0:i64
# jsig GenericProfileAction__m_toHashMap_0 i64 -> i64
fn GenericProfileAction__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (GenericProfileActionData__sget_NAME) (GenericProfileAction__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfileAction__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig GenericProfileAction__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericProfileAction__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (GenericProfileActionData__sget_NAME) (jm_toHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (GenericProfileAction__u_getGenericProfileActionScript_0 this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig GenericProfileAction__m_getGenericProfileActionScript_0 i64 -> i64
fn GenericProfileAction__m_getGenericProfileActionScript_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileAction__uget_genericProfileActionScript this)
# jsig GenericProfileAction__m_setGenericProfileActionScript_1__pO__xGenericProfileActionScript i64 i64 -> i64
fn GenericProfileAction__m_setGenericProfileActionScript_1__pO__xGenericProfileActionScript (this p_genericProfileActionScript)
    returning i64
    let this = (jI this)
    let p_genericProfileActionScript = (jI p_genericProfileActionScript)
    local l_genericProfileActionScript : i64 = p_genericProfileActionScript
    (GenericProfileAction__uset_genericProfileActionScript this (deref l_genericProfileActionScript))
    return 0:i64

