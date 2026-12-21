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
# jclass AlwaysActionScriptConditionJPanel extends JPanel
# jfield AlwaysActionScriptConditionJPanel logUtil commonStrings alwaysActionScriptConditionInterface alwaysActionJButton alwaysActionJDialog alwaysJComboBox jLabel1 jLabel2 okJButton titleJLabel
global AlwaysActionScriptConditionJPanel__sinit = 0:i64
# jsig AlwaysActionScriptConditionJPanel__clinit -> i64
fn AlwaysActionScriptConditionJPanel__clinit ()
    returning i64
    if ((deref AlwaysActionScriptConditionJPanel__sinit) != 0:i64)
        return 0:i64
    AlwaysActionScriptConditionJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__initFields i64 -> i64
fn AlwaysActionScriptConditionJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (AlwaysActionScriptConditionJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__init_1 i64 i64 -> i64
fn AlwaysActionScriptConditionJPanel__init_1 (this p_alwaysActionScriptConditionInterface)
    returning i64
    let this = (jI this)
    let p_alwaysActionScriptConditionInterface = (jI p_alwaysActionScriptConditionInterface)
    local l_alwaysActionScriptConditionInterface : i64 = p_alwaysActionScriptConditionInterface
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__initFields this)
    (jm_putF_3__hSOS (AlwaysActionScriptConditionJPanel__uget_logUtil this) (jgetf_START (AlwaysActionScriptConditionJPanel__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AlwaysActionScriptConditionJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_alwaysActionScriptConditionInterface this (deref l_alwaysActionScriptConditionInterface))
    (jm_set_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__new_1 i64 -> i64
fn AlwaysActionScriptConditionJPanel__new_1 (p_alwaysActionScriptConditionInterface)
    returning i64
    let p_alwaysActionScriptConditionInterface = (jI p_alwaysActionScriptConditionInterface)
    (AlwaysActionScriptConditionJPanel__clinit)
    local this : i64 = (jnew (deref jcid_AlwaysActionScriptConditionJPanel) (deref jsize_AlwaysActionScriptConditionJPanel))
    (AlwaysActionScriptConditionJPanel__init_1 (deref this) p_alwaysActionScriptConditionInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlwaysActionScriptConditionJPanel__m_set_0 i64 -> i64
fn AlwaysActionScriptConditionJPanel__m_set_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isIsOn_0 (AlwaysActionScriptConditionJPanel__uget_alwaysActionScriptConditionInterface this)))
        (jm_setSelectedIndex_1__hI (AlwaysActionScriptConditionJPanel__uget_alwaysJComboBox this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setSelectedIndex_1__hI (AlwaysActionScriptConditionJPanel__uget_alwaysJComboBox this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_log_0 (AlwaysActionScriptConditionJPanel__uget_alwaysActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__m_update_0 i64 -> i64
fn AlwaysActionScriptConditionJPanel__m_update_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getSelectedIndex_0 (AlwaysActionScriptConditionJPanel__uget_alwaysJComboBox this)) == 0:i64)))
        (jm_setIsOn_1__hZ (AlwaysActionScriptConditionJPanel__uget_alwaysActionScriptConditionInterface this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setIsOn_1__hZ (AlwaysActionScriptConditionJPanel__uget_alwaysActionScriptConditionInterface this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_log_0 (AlwaysActionScriptConditionJPanel__uget_alwaysActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__m_getAlwaysActionJDialog_0 i64 -> i64
fn AlwaysActionScriptConditionJPanel__m_getAlwaysActionJDialog_0 (this)
    returning i64
    let this = (jI this)
    return (AlwaysActionScriptConditionJPanel__uget_alwaysActionJDialog this)
# jsig AlwaysActionScriptConditionJPanel__m_setAlwaysActionJDialog_1__pO__xJDialog i64 i64 -> i64
fn AlwaysActionScriptConditionJPanel__m_setAlwaysActionJDialog_1__pO__xJDialog (this p_alwaysActionJDialog)
    returning i64
    let this = (jI this)
    let p_alwaysActionJDialog = (jI p_alwaysActionJDialog)
    local l_alwaysActionJDialog : i64 = p_alwaysActionJDialog
    (AlwaysActionScriptConditionJPanel__uset_alwaysActionJDialog this (deref l_alwaysActionJDialog))
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__m_initComponents_0 i64 -> i64
fn AlwaysActionScriptConditionJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (AlwaysActionScriptConditionJPanel__uset_alwaysActionJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_titleJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_okJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_alwaysJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_alwaysActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (AlwaysActionScriptConditionJPanel__uget_alwaysActionJDialog this) (Dimension__new_2 250:i64 150:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (AlwaysActionScriptConditionJPanel__uget_titleJLabel this) (jr_str "Always Condition Options"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (AlwaysActionScriptConditionJPanel__uget_okJButton this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (AlwaysActionScriptConditionJPanel__uget_okJButton this) (AlwaysActionScriptConditionJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (AlwaysActionScriptConditionJPanel__uget_jLabel2 this) (jr_str "On:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (AlwaysActionScriptConditionJPanel__uget_alwaysJComboBox this) (DefaultComboBoxModel__new_1 (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (jr_str "true")) (jr_aput ja1 1:i64 (jr_str "false")) ja1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_alwaysActionJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (AlwaysActionScriptConditionJPanel__uget_alwaysActionJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (AlwaysActionScriptConditionJPanel__uget_alwaysActionJDialog this)) (deref l_alwaysActionJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_alwaysActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_alwaysActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_alwaysActionJDialogLayout)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_alwaysActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_alwaysActionJDialogLayout)) 47:i64 47:i64 47:i64) (jm_addComponent_1__hO__xJLabel (jm_addGroup_2__hUU (jm_createParallelGroup_2__hUZ (deref l_alwaysActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment)) 0:i64) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addComponent_4__hOUUU (jm_addPreferredGap_3__hUUI (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_alwaysActionJDialogLayout)) (AlwaysActionScriptConditionJPanel__uget_jLabel2 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (AlwaysActionScriptConditionJPanel__uget_alwaysJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (AlwaysActionScriptConditionJPanel__uget_titleJLabel this)))) (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_alwaysActionJDialogLayout)) 79:i64 79:i64 79:i64) (AlwaysActionScriptConditionJPanel__uget_okJButton this)))) 45:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_alwaysActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_alwaysActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_alwaysActionJDialogLayout))) (AlwaysActionScriptConditionJPanel__uget_titleJLabel this)) 20:i64 20:i64 20:i64) (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_createParallelGroup_1__hU (deref l_alwaysActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (AlwaysActionScriptConditionJPanel__uget_alwaysJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (AlwaysActionScriptConditionJPanel__uget_jLabel2 this))) 15:i64 15:i64 15:i64) (AlwaysActionScriptConditionJPanel__uget_okJButton this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel__u_setMinimumSize_1__hO__xDimension this (Dimension__new_2 100:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (AlwaysActionScriptConditionJPanel__uget_alwaysActionJButton this) (jr_str "Edit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (AlwaysActionScriptConditionJPanel__uget_alwaysActionJButton this) (AlwaysActionScriptConditionJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (AlwaysActionScriptConditionJPanel__uget_jLabel1 this) (jr_str "Always:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (AlwaysActionScriptConditionJPanel__uget_jLabel1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 33:i64 (Short__sget_MAX_VALUE)) (AlwaysActionScriptConditionJPanel__uget_alwaysActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (AlwaysActionScriptConditionJPanel__uget_jLabel1 this)) (AlwaysActionScriptConditionJPanel__uget_alwaysActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn AlwaysActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVisible_1__hZ (jm_getAlwaysActionJDialog_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel__m_alwaysActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn AlwaysActionScriptConditionJPanel__m_alwaysActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ (jm_getAlwaysActionJDialog_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass AlwaysActionScriptConditionJPanel_1 extends ActionListener
# jfield AlwaysActionScriptConditionJPanel_1 jouter
# jouter AlwaysActionScriptConditionJPanel_1 AlwaysActionScriptConditionJPanel
# jsig AlwaysActionScriptConditionJPanel_1__clinit -> i64
fn AlwaysActionScriptConditionJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel_1__initFields i64 -> i64
fn AlwaysActionScriptConditionJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel_1__new_1 i64 -> i64
fn AlwaysActionScriptConditionJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_AlwaysActionScriptConditionJPanel_1) (deref jsize_AlwaysActionScriptConditionJPanel_1))
    (AlwaysActionScriptConditionJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlwaysActionScriptConditionJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn AlwaysActionScriptConditionJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (AlwaysActionScriptConditionJPanel_1__u_okJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass AlwaysActionScriptConditionJPanel_2 extends ActionListener
# jfield AlwaysActionScriptConditionJPanel_2 jouter
# jouter AlwaysActionScriptConditionJPanel_2 AlwaysActionScriptConditionJPanel
# jsig AlwaysActionScriptConditionJPanel_2__clinit -> i64
fn AlwaysActionScriptConditionJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel_2__initFields i64 -> i64
fn AlwaysActionScriptConditionJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AlwaysActionScriptConditionJPanel_2__new_1 i64 -> i64
fn AlwaysActionScriptConditionJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_AlwaysActionScriptConditionJPanel_2) (deref jsize_AlwaysActionScriptConditionJPanel_2))
    (AlwaysActionScriptConditionJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptConditionJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlwaysActionScriptConditionJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn AlwaysActionScriptConditionJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (AlwaysActionScriptConditionJPanel_2__u_alwaysActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

