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
# jpackage org.allbinary.input.automation.actions.script.condition
# jclass TimeIntervalActionScriptConditionJPanel extends JPanel
# jfield TimeIntervalActionScriptConditionJPanel logUtil commonStrings timeIntervalActionScriptConditionInterface jLabel1 jLabel2 okJButton timeIntervalActionJButton timeIntervalActionJDialog timeIntervalJTextField titleJLabel
global TimeIntervalActionScriptConditionJPanel__sinit = 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__clinit -> i64
fn TimeIntervalActionScriptConditionJPanel__clinit ()
    returning i64
    if ((deref TimeIntervalActionScriptConditionJPanel__sinit) != 0:i64)
        return 0:i64
    TimeIntervalActionScriptConditionJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__initFields i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (TimeIntervalActionScriptConditionJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__init_1 i64 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__init_1 (this p_timeIntervalActionScriptConditionInterface)
    returning i64
    let this = (jI this)
    let p_timeIntervalActionScriptConditionInterface = (jI p_timeIntervalActionScriptConditionInterface)
    local l_timeIntervalActionScriptConditionInterface : i64 = p_timeIntervalActionScriptConditionInterface
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__initFields this)
    (jm_putF_3__hSOS (TimeIntervalActionScriptConditionJPanel__uget_logUtil this) (jgetf_START (TimeIntervalActionScriptConditionJPanel__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TimeIntervalActionScriptConditionJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionScriptConditionInterface this (deref l_timeIntervalActionScriptConditionInterface))
    (jm_set_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__new_1 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__new_1 (p_timeIntervalActionScriptConditionInterface)
    returning i64
    let p_timeIntervalActionScriptConditionInterface = (jI p_timeIntervalActionScriptConditionInterface)
    (TimeIntervalActionScriptConditionJPanel__clinit)
    local this : i64 = (jnew (deref jcid_TimeIntervalActionScriptConditionJPanel) (deref jsize_TimeIntervalActionScriptConditionJPanel))
    (TimeIntervalActionScriptConditionJPanel__init_1 (deref this) p_timeIntervalActionScriptConditionInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeIntervalActionScriptConditionJPanel__m_set_0 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_set_0 (this)
    returning i64
    let this = (jI this)
    (jm_setText_1__hS (jm_getTimeIntervalJTextField_0 this) (jr_strOfLong (jgetf_delay (jm_getTimeDelayHelper_0 (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__m_update_0 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jsetf_delay (jm_getTimeDelayHelper_0 (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface this)) (Integer__s_valueOf_1__hU (jm_getText_0 (jm_getTimeIntervalJTextField_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__m_getTimeIntervalJTextField_0 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_getTimeIntervalJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalJTextField this)
# jsig TimeIntervalActionScriptConditionJPanel__m_setTimeIntervalJTextField_1__pO__xJTextField i64 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_setTimeIntervalJTextField_1__pO__xJTextField (this p_timeIntervalJTextField)
    returning i64
    let this = (jI this)
    let p_timeIntervalJTextField = (jI p_timeIntervalJTextField)
    local l_timeIntervalJTextField : i64 = p_timeIntervalJTextField
    (TimeIntervalActionScriptConditionJPanel__uset_timeIntervalJTextField this (deref l_timeIntervalJTextField))
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__m_getTimeIntervalActionJDialog_0 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_getTimeIntervalActionJDialog_0 (this)
    returning i64
    let this = (jI this)
    return (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog this)
# jsig TimeIntervalActionScriptConditionJPanel__m_setTimeIntervalActionJDialog_1__pO__xJDialog i64 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_setTimeIntervalActionJDialog_1__pO__xJDialog (this p_timeIntervalActionJDialog)
    returning i64
    let this = (jI this)
    let p_timeIntervalActionJDialog = (jI p_timeIntervalActionJDialog)
    local l_timeIntervalActionJDialog : i64 = p_timeIntervalActionJDialog
    (TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionJDialog this (deref l_timeIntervalActionJDialog))
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__m_initComponents_0 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_titleJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_okJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_timeIntervalJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog this) (Dimension__new_2 250:i64 150:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (TimeIntervalActionScriptConditionJPanel__uget_titleJLabel this) (jr_str "Time Interval Condition Options"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (TimeIntervalActionScriptConditionJPanel__uget_okJButton this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (TimeIntervalActionScriptConditionJPanel__uget_okJButton this) (TimeIntervalActionScriptConditionJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (TimeIntervalActionScriptConditionJPanel__uget_jLabel2 this) (jr_str "Time (ms):"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeIntervalActionJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog this)) (deref l_timeIntervalActionJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_timeIntervalActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_timeIntervalActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_timeIntervalActionJDialogLayout)) (jm_addGroup_2__hUU (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_timeIntervalActionJDialogLayout) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (jgetf_LEADING (GroupLayout__sget_Alignment)) (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_timeIntervalActionJDialogLayout)) 82:i64 82:i64 82:i64) (TimeIntervalActionScriptConditionJPanel__uget_okJButton this))) (jgetf_LEADING (GroupLayout__sget_Alignment)) (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_timeIntervalActionJDialogLayout)) 32:i64 32:i64 32:i64) (jm_addComponent_1__hO__xJLabel (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_timeIntervalActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUII (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_timeIntervalActionJDialogLayout)) (TimeIntervalActionScriptConditionJPanel__uget_jLabel2 this)) 16:i64 16:i64 16:i64) (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 85:i64 (Short__sget_MAX_VALUE))) (TimeIntervalActionScriptConditionJPanel__uget_titleJLabel this))))) 36:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_timeIntervalActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_timeIntervalActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_timeIntervalActionJDialogLayout))) (TimeIntervalActionScriptConditionJPanel__uget_titleJLabel this)) 20:i64 20:i64 20:i64) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_timeIntervalActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (TimeIntervalActionScriptConditionJPanel__uget_jLabel2 this)) (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) 15:i64 15:i64 15:i64) (TimeIntervalActionScriptConditionJPanel__uget_okJButton this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel__u_setMinimumSize_1__hO__xDimension this (Dimension__new_2 100:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton this) (jr_str "Edit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton this) (TimeIntervalActionScriptConditionJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (TimeIntervalActionScriptConditionJPanel__uget_jLabel1 this) (jr_str "Time Interval:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUUI (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (TimeIntervalActionScriptConditionJPanel__uget_jLabel1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (TimeIntervalActionScriptConditionJPanel__uget_jLabel1 this)) (TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVisible_1__hZ (jm_getTimeIntervalActionJDialog_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel__m_timeIntervalActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel__m_timeIntervalActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ (jm_getTimeIntervalActionJDialog_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TimeIntervalActionScriptConditionJPanel_1 extends ActionListener
# jfield TimeIntervalActionScriptConditionJPanel_1 jouter
# jouter TimeIntervalActionScriptConditionJPanel_1 TimeIntervalActionScriptConditionJPanel
# jsig TimeIntervalActionScriptConditionJPanel_1__clinit -> i64
fn TimeIntervalActionScriptConditionJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel_1__initFields i64 -> i64
fn TimeIntervalActionScriptConditionJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel_1__new_1 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_TimeIntervalActionScriptConditionJPanel_1) (deref jsize_TimeIntervalActionScriptConditionJPanel_1))
    (TimeIntervalActionScriptConditionJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeIntervalActionScriptConditionJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (TimeIntervalActionScriptConditionJPanel_1__u_okJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TimeIntervalActionScriptConditionJPanel_2 extends ActionListener
# jfield TimeIntervalActionScriptConditionJPanel_2 jouter
# jouter TimeIntervalActionScriptConditionJPanel_2 TimeIntervalActionScriptConditionJPanel
# jsig TimeIntervalActionScriptConditionJPanel_2__clinit -> i64
fn TimeIntervalActionScriptConditionJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel_2__initFields i64 -> i64
fn TimeIntervalActionScriptConditionJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeIntervalActionScriptConditionJPanel_2__new_1 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_TimeIntervalActionScriptConditionJPanel_2) (deref jsize_TimeIntervalActionScriptConditionJPanel_2))
    (TimeIntervalActionScriptConditionJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeIntervalActionScriptConditionJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn TimeIntervalActionScriptConditionJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (TimeIntervalActionScriptConditionJPanel_2__u_timeIntervalActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

