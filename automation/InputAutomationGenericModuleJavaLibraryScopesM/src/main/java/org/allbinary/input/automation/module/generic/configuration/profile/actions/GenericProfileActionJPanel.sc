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
# jclass GenericProfileActionJPanel extends JPanel
# jfield GenericProfileActionJPanel logUtil genericProfileAction genericProfileActionScriptJPanel blankProfileActionScriptJPanel genericProfileActionScriptJScrollPane ifJLabel newAlwaysJButton newColorAtJButton newTimeIntervalJButton
global GenericProfileActionJPanel__sinit = 0:i64
# jsig GenericProfileActionJPanel__clinit -> i64
fn GenericProfileActionJPanel__clinit ()
    returning i64
    if ((deref GenericProfileActionJPanel__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig GenericProfileActionJPanel__initFields i64 -> i64
fn GenericProfileActionJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfileActionJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionJPanel__init_0 i64 -> i64
fn GenericProfileActionJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionJPanel__new_0 -> i64
fn GenericProfileActionJPanel__new_0 ()
    returning i64
    (GenericProfileActionJPanel__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionJPanel) (deref jsize_GenericProfileActionJPanel))
    (GenericProfileActionJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionJPanel__m_updateProfileActionUI_0 i64 -> i64
fn GenericProfileActionJPanel__m_updateProfileActionUI_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeAll_0 (GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_genericProfileActionScriptJPanel : i64 = (GenericProfileActionScriptJPanel__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_1__hO__xGenericProfileActionScriptJPanel (JTreeInterfaceFactory__s_getInstance_0) (deref l_genericProfileActionScriptJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGenericProfileActionScriptJPanel_1__hO__xGenericProfileActionScriptJPanel this (deref l_genericProfileActionScriptJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGenericProfileActionScript_1__hU (jm_getGenericProfileActionScriptJPanel_0 this) (jm_getGenericProfileActionScript_0 (jm_getGenericProfileAction_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateJTree_0 (jm_getGenericProfileActionScriptJPanel_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (jm_getLayout_0 (GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addComponent_4__hOUUU (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 395:i64 (Short__sget_MAX_VALUE)) (jm_getGenericProfileActionScriptJPanel_0 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addComponent_4__hOUUU (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 256:i64 (Short__sget_MAX_VALUE)) (jm_getGenericProfileActionScriptJPanel_0 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfileActionJPanel__uget_logUtil this) (jr_str "Updated UI") this (jr_str "updateUI"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionJPanel__m_getGenericProfileAction_0 i64 -> i64
fn GenericProfileActionJPanel__m_getGenericProfileAction_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActionJPanel__uget_genericProfileAction this)
# jsig GenericProfileActionJPanel__m_setGenericProfileAction_1__pO__xGenericProfileAction i64 i64 -> i64
fn GenericProfileActionJPanel__m_setGenericProfileAction_1__pO__xGenericProfileAction (this p_genericProfileAction)
    returning i64
    let this = (jI this)
    let p_genericProfileAction = (jI p_genericProfileAction)
    local l_genericProfileAction : i64 = p_genericProfileAction
    (GenericProfileActionJPanel__uset_genericProfileAction this (deref l_genericProfileAction))
    return 0:i64
# jsig GenericProfileActionJPanel__m_getGenericProfileActionScriptJPanel_0 i64 -> i64
fn GenericProfileActionJPanel__m_getGenericProfileActionScriptJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActionJPanel__uget_genericProfileActionScriptJPanel this)
# jsig GenericProfileActionJPanel__m_setGenericProfileActionScriptJPanel_1__pO__xGenericProfileActionScriptJPanel i64 i64 -> i64
fn GenericProfileActionJPanel__m_setGenericProfileActionScriptJPanel_1__pO__xGenericProfileActionScriptJPanel (this p_genericProfileActionScriptJPanel)
    returning i64
    let this = (jI this)
    let p_genericProfileActionScriptJPanel = (jI p_genericProfileActionScriptJPanel)
    local l_genericProfileActionScriptJPanel : i64 = p_genericProfileActionScriptJPanel
    (GenericProfileActionJPanel__uset_genericProfileActionScriptJPanel this (deref l_genericProfileActionScriptJPanel))
    return 0:i64
# jsig GenericProfileActionJPanel__m_initComponents_0 i64 -> i64
fn GenericProfileActionJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (GenericProfileActionJPanel__uset_genericProfileActionScriptJScrollPane this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__uset_blankProfileActionScriptJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__uset_ifJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__uset_newColorAtJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__uset_newTimeIntervalJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__uset_newAlwaysJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__u_setMinimumSize_1__hO__xDimension this (Dimension__new_2 440:i64 275:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel__u_setPreferredSize_1__hO__xDimension this (Dimension__new_2 440:i64 275:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreferredSize_1__hO__xDimension (GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane this) (Dimension__new_2 474:i64 270:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel this) (Dimension__new_2 400:i64 200:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_blankProfileActionScriptJPanelLayout : i64 = (GroupLayout__new_1 (GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel this) (deref l_blankProfileActionScriptJPanelLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_blankProfileActionScriptJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_blankProfileActionScriptJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 9996:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_blankProfileActionScriptJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_blankProfileActionScriptJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 9967:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setViewportView_1__hO (GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane this) (GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionJPanel__uget_ifJLabel this) (jr_str "Conditions:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionJPanel__uget_newColorAtJButton this) (jr_str "Color Range At"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (GenericProfileActionJPanel__uget_newColorAtJButton this) (GenericProfileActionJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionJPanel__uget_newTimeIntervalJButton this) (jr_str "Time Interval"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (GenericProfileActionJPanel__uget_newTimeIntervalJButton this) (GenericProfileActionJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionJPanel__uget_newAlwaysJButton this) (jr_str "Always On/Off"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (GenericProfileActionJPanel__uget_newAlwaysJButton this) (GenericProfileActionJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addComponent_4__hOUII (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (GenericProfileActionJPanel__uget_ifJLabel this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (GenericProfileActionJPanel__uget_newColorAtJButton this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (GenericProfileActionJPanel__uget_newTimeIntervalJButton this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (GenericProfileActionJPanel__uget_newAlwaysJButton this)) 61:i64 (Short__sget_MAX_VALUE))) (GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane this) (GroupLayout__sget_DEFAULT_SIZE) 440:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUII (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJButton (jm_addComponent_4__hOUIU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (GenericProfileActionJPanel__uget_ifJLabel this) (GroupLayout__sget_PREFERRED_SIZE) 14:i64 (GroupLayout__sget_PREFERRED_SIZE)) (GenericProfileActionJPanel__uget_newColorAtJButton this)) (GenericProfileActionJPanel__uget_newTimeIntervalJButton this)) (GenericProfileActionJPanel__uget_newAlwaysJButton this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane this) (GroupLayout__sget_DEFAULT_SIZE) 246:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionJPanel__m_newTimeIntervalJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionJPanel__m_newTimeIntervalJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_putF_3__hSOS (GenericProfileActionJPanel__uget_logUtil this) (jr_str "New Time Interval Action Condition") this (jr_str "newTimeIntervalJButtonActionPerformed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCondition_1__hO__xProfileActionScriptConditionInterface (jm_getGenericProfileActionScript_0 (jm_getGenericProfileAction_0 this)) (TimeIntervalActionScriptCondition__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateProfileActionUI_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionJPanel__m_newAlwaysJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionJPanel__m_newAlwaysJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_putF_3__hSOS (GenericProfileActionJPanel__uget_logUtil this) (jr_str "New EveryTime Action Condition") this (jr_str "newEveryTimeJButtonActionPerformed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCondition_1__hO__xProfileActionScriptConditionInterface (jm_getGenericProfileActionScript_0 (jm_getGenericProfileAction_0 this)) (AlwaysActionScriptCondition__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateProfileActionUI_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionJPanel__m_newColorAtJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionJPanel__m_newColorAtJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_putF_3__hSOS (GenericProfileActionJPanel__uget_logUtil this) (jr_str "New Color At Action Condition") this (jr_str "newColorAtJButtonActionPerformed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCondition_1__hO__xProfileActionScriptConditionInterface (jm_getGenericProfileActionScript_0 (jm_getGenericProfileAction_0 this)) (ColorAtActionScriptCondition__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateProfileActionUI_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionJPanel_1 extends ActionListener
# jfield GenericProfileActionJPanel_1 jouter
# jouter GenericProfileActionJPanel_1 GenericProfileActionJPanel
# jsig GenericProfileActionJPanel_1__clinit -> i64
fn GenericProfileActionJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionJPanel_1__initFields i64 -> i64
fn GenericProfileActionJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionJPanel_1__new_1 i64 -> i64
fn GenericProfileActionJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionJPanel_1) (deref jsize_GenericProfileActionJPanel_1))
    (GenericProfileActionJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionJPanel_1__u_newColorAtJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionJPanel_2 extends ActionListener
# jfield GenericProfileActionJPanel_2 jouter
# jouter GenericProfileActionJPanel_2 GenericProfileActionJPanel
# jsig GenericProfileActionJPanel_2__clinit -> i64
fn GenericProfileActionJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionJPanel_2__initFields i64 -> i64
fn GenericProfileActionJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionJPanel_2__new_1 i64 -> i64
fn GenericProfileActionJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionJPanel_2) (deref jsize_GenericProfileActionJPanel_2))
    (GenericProfileActionJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionJPanel_2__u_newTimeIntervalJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionJPanel_3 extends ActionListener
# jfield GenericProfileActionJPanel_3 jouter
# jouter GenericProfileActionJPanel_3 GenericProfileActionJPanel
# jsig GenericProfileActionJPanel_3__clinit -> i64
fn GenericProfileActionJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionJPanel_3__initFields i64 -> i64
fn GenericProfileActionJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionJPanel_3__new_1 i64 -> i64
fn GenericProfileActionJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionJPanel_3) (deref jsize_GenericProfileActionJPanel_3))
    (GenericProfileActionJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionJPanel_3__u_newAlwaysJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

