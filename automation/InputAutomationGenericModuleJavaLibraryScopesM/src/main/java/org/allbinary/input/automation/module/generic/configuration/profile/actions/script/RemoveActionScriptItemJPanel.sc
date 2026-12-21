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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions.script
# jclass RemoveActionScriptItemJPanel extends Panel
# jfield RemoveActionScriptItemJPanel logUtil genericProfileActionJPanel profileActionScriptConditionInterface removeJButton
global RemoveActionScriptItemJPanel__sinit = 0:i64
# jsig RemoveActionScriptItemJPanel__clinit -> i64
fn RemoveActionScriptItemJPanel__clinit ()
    returning i64
    if ((deref RemoveActionScriptItemJPanel__sinit) != 0:i64)
        return 0:i64
    RemoveActionScriptItemJPanel__sinit = 1:i64
    (Panel__clinit)
    return 0:i64
# jsig RemoveActionScriptItemJPanel__initFields i64 -> i64
fn RemoveActionScriptItemJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (RemoveActionScriptItemJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoveActionScriptItemJPanel__init_2 i64 i64 i64 -> i64
fn RemoveActionScriptItemJPanel__init_2 (this p_genericProfileActionJPanel p_profileActionScriptConditionInterface)
    returning i64
    let this = (jI this)
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    let p_profileActionScriptConditionInterface = (jI p_profileActionScriptConditionInterface)
    local l_genericProfileActionJPanel : i64 = p_genericProfileActionJPanel
    local l_profileActionScriptConditionInterface : i64 = p_profileActionScriptConditionInterface
    (Panel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoveActionScriptItemJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoveActionScriptItemJPanel__uset_genericProfileActionJPanel this (deref l_genericProfileActionJPanel))
    (RemoveActionScriptItemJPanel__uset_profileActionScriptConditionInterface this (deref l_profileActionScriptConditionInterface))
    return 0:i64
# jsig RemoveActionScriptItemJPanel__new_2 i64 i64 -> i64
fn RemoveActionScriptItemJPanel__new_2 (p_genericProfileActionJPanel p_profileActionScriptConditionInterface)
    returning i64
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    let p_profileActionScriptConditionInterface = (jI p_profileActionScriptConditionInterface)
    (RemoveActionScriptItemJPanel__clinit)
    local this : i64 = (jnew (deref jcid_RemoveActionScriptItemJPanel) (deref jsize_RemoveActionScriptItemJPanel))
    (RemoveActionScriptItemJPanel__init_2 (deref this) p_genericProfileActionJPanel p_profileActionScriptConditionInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoveActionScriptItemJPanel__m_initComponents_0 i64 -> i64
fn RemoveActionScriptItemJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (RemoveActionScriptItemJPanel__uset_removeJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoveActionScriptItemJPanel__u_setLayout_1__hO__xGridLayout this (GridLayout__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RemoveActionScriptItemJPanel__uget_removeJButton this) (jr_str "Remove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (RemoveActionScriptItemJPanel__uget_removeJButton this) (RemoveActionScriptItemJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoveActionScriptItemJPanel__u_add_1__hO this (RemoveActionScriptItemJPanel__uget_removeJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoveActionScriptItemJPanel__m_removeJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RemoveActionScriptItemJPanel__m_removeJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_genericProfileAction : i64 = (jm_getGenericProfileAction_0 (RemoveActionScriptItemJPanel__uget_genericProfileActionJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_genericProfileAction) == 0:i64)))
        (jm_putF_3__hSOS (RemoveActionScriptItemJPanel__uget_logUtil this) (jr_str "GenericProfileAction was null") this (jr_str "removeJButtonActionPerformed"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    (jm_removeCondition_1__hO (jm_getGenericProfileActionScript_0 (deref l_genericProfileAction)) (RemoveActionScriptItemJPanel__uget_profileActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateProfileActionUI_0 (RemoveActionScriptItemJPanel__uget_genericProfileActionJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RemoveActionScriptItemJPanel_1 extends ActionListener
# jfield RemoveActionScriptItemJPanel_1 jouter
# jouter RemoveActionScriptItemJPanel_1 RemoveActionScriptItemJPanel
# jsig RemoveActionScriptItemJPanel_1__clinit -> i64
fn RemoveActionScriptItemJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig RemoveActionScriptItemJPanel_1__initFields i64 -> i64
fn RemoveActionScriptItemJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RemoveActionScriptItemJPanel_1__new_1 i64 -> i64
fn RemoveActionScriptItemJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RemoveActionScriptItemJPanel_1) (deref jsize_RemoveActionScriptItemJPanel_1))
    (RemoveActionScriptItemJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoveActionScriptItemJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoveActionScriptItemJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RemoveActionScriptItemJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (RemoveActionScriptItemJPanel_1__u_removeJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

