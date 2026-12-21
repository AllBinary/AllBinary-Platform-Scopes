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
# jclass BasicProfileActionScriptOutputNode extends Object
global BasicProfileActionScriptOutputNode__sinit = 0:i64
# jsig BasicProfileActionScriptOutputNode__clinit -> i64
fn BasicProfileActionScriptOutputNode__clinit ()
    returning i64
    if ((deref BasicProfileActionScriptOutputNode__sinit) != 0:i64)
        return 0:i64
    BasicProfileActionScriptOutputNode__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicProfileActionScriptOutputNode__initFields i64 -> i64
fn BasicProfileActionScriptOutputNode__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicProfileActionScriptOutputNode__init_1 i64 i64 -> i64
fn BasicProfileActionScriptOutputNode__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptOutputNode__initFields this)
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (GenericProfileActionScriptOutputData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptOutputNode__new_1 i64 -> i64
fn BasicProfileActionScriptOutputNode__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (BasicProfileActionScriptOutputNode__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptOutputNode) (deref jsize_BasicProfileActionScriptOutputNode))
    (BasicProfileActionScriptOutputNode__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptOutputNode__init_0 i64 -> i64
fn BasicProfileActionScriptOutputNode__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptOutputNode__initFields this)
    return 0:i64
# jsig BasicProfileActionScriptOutputNode__new_0 -> i64
fn BasicProfileActionScriptOutputNode__new_0 ()
    returning i64
    (BasicProfileActionScriptOutputNode__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptOutputNode) (deref jsize_BasicProfileActionScriptOutputNode))
    (BasicProfileActionScriptOutputNode__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptOutputNode__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicProfileActionScriptOutputNode__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GenericProfileActionScriptOutputData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

