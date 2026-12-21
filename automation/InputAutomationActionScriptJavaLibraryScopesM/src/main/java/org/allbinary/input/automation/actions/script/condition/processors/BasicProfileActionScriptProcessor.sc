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
# jpackage org.allbinary.input.automation.actions.script.condition.processors
# jclass BasicProfileActionScriptProcessor extends ProfileActionScriptItem implements ProfileActionScriptProcessorInterface
global BasicProfileActionScriptProcessor__sinit = 0:i64
# jsig BasicProfileActionScriptProcessor__clinit -> i64
fn BasicProfileActionScriptProcessor__clinit ()
    returning i64
    if ((deref BasicProfileActionScriptProcessor__sinit) != 0:i64)
        return 0:i64
    BasicProfileActionScriptProcessor__sinit = 1:i64
    (ProfileActionScriptItem__clinit)
    return 0:i64
# jsig BasicProfileActionScriptProcessor__initFields i64 -> i64
fn BasicProfileActionScriptProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicProfileActionScriptProcessor__init_2 i64 i64 i64 -> i64
fn BasicProfileActionScriptProcessor__init_2 (this p_label p_node)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    local l_label : i64 = p_label
    local l_node : i64 = p_node
    (ProfileActionScriptItem__init_2 this (deref l_label) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptProcessor__initFields this)
    return 0:i64
# jsig BasicProfileActionScriptProcessor__new_2 i64 i64 -> i64
fn BasicProfileActionScriptProcessor__new_2 (p_label p_node)
    returning i64
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    (BasicProfileActionScriptProcessor__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptProcessor) (deref jsize_BasicProfileActionScriptProcessor))
    (BasicProfileActionScriptProcessor__init_2 (deref this) p_label p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptProcessor__init_1 i64 i64 -> i64
fn BasicProfileActionScriptProcessor__init_1 (this p_label)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    local l_label : i64 = p_label
    (ProfileActionScriptItem__init_1 this (deref l_label))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptProcessor__initFields this)
    return 0:i64
# jsig BasicProfileActionScriptProcessor__new_1 i64 -> i64
fn BasicProfileActionScriptProcessor__new_1 (p_label)
    returning i64
    let p_label = (jI p_label)
    (BasicProfileActionScriptProcessor__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptProcessor) (deref jsize_BasicProfileActionScriptProcessor))
    (BasicProfileActionScriptProcessor__init_1 (deref this) p_label)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptProcessor__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn BasicProfileActionScriptProcessor__m_actionPerformed_1__pO__xActionEvent (this p_actionEvent)
    returning i64
    let this = (jI this)
    let p_actionEvent = (jI p_actionEvent)
    local l_actionEvent : i64 = p_actionEvent
    (ProfileActionScriptItem__m_actionPerformed_1__hO__xActionEvent this (deref l_actionEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptProcessor__uget_DELETE this)) == 0:i64)))
        if (jt (jb (jisa (jclass (jm_getParent_0 this)) (deref jcid_ProfileActionScriptConditionInterface))))
            local l_profileActionScriptConditionInterface : i64 = (jm_getParent_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_removeProcessor_1__hO__xProfileActionScriptProcessorInterface (deref l_profileActionScriptConditionInterface) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_updateJTree_0 (jm_getJTreeInterface_0 (JTreeInterfaceFactory__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig BasicProfileActionScriptProcessor__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicProfileActionScriptProcessor__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GenericProfileActionScriptProcessorData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

