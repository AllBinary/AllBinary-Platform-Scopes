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
# jclass BasicProfileActionScriptOutput extends BasicProfileActionScriptProcessor implements ProfileActionScriptOutputInterface
global BasicProfileActionScriptOutput__sinit = 0:i64
# jsig BasicProfileActionScriptOutput__clinit -> i64
fn BasicProfileActionScriptOutput__clinit ()
    returning i64
    if ((deref BasicProfileActionScriptOutput__sinit) != 0:i64)
        return 0:i64
    BasicProfileActionScriptOutput__sinit = 1:i64
    (BasicProfileActionScriptProcessor__clinit)
    return 0:i64
# jsig BasicProfileActionScriptOutput__initFields i64 -> i64
fn BasicProfileActionScriptOutput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicProfileActionScriptOutput__init_2 i64 i64 i64 -> i64
fn BasicProfileActionScriptOutput__init_2 (this p_label p_node)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    local l_label : i64 = p_label
    local l_node : i64 = p_node
    (BasicProfileActionScriptProcessor__init_2 this (deref l_label) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptOutput__initFields this)
    return 0:i64
# jsig BasicProfileActionScriptOutput__new_2 i64 i64 -> i64
fn BasicProfileActionScriptOutput__new_2 (p_label p_node)
    returning i64
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    (BasicProfileActionScriptOutput__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptOutput) (deref jsize_BasicProfileActionScriptOutput))
    (BasicProfileActionScriptOutput__init_2 (deref this) p_label p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptOutput__init_1 i64 i64 -> i64
fn BasicProfileActionScriptOutput__init_1 (this p_label)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    local l_label : i64 = p_label
    (BasicProfileActionScriptProcessor__init_1 this (deref l_label))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptOutput__initFields this)
    return 0:i64
# jsig BasicProfileActionScriptOutput__new_1 i64 -> i64
fn BasicProfileActionScriptOutput__new_1 (p_label)
    returning i64
    let p_label = (jI p_label)
    (BasicProfileActionScriptOutput__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptOutput) (deref jsize_BasicProfileActionScriptOutput))
    (BasicProfileActionScriptOutput__init_1 (deref this) p_label)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptOutput__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicProfileActionScriptOutput__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GenericProfileActionScriptOutputData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

