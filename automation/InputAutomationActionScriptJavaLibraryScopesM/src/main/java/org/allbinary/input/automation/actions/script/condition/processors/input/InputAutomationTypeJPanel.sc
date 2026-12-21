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
# jpackage org.allbinary.input.automation.actions.script.condition.processors.input
# jclass InputAutomationTypeJPanel extends JPanel
# jfield InputAutomationTypeJPanel inputAutomationTypeJComboBox jLabel1
global InputAutomationTypeJPanel__sinit = 0:i64
# jsig InputAutomationTypeJPanel__clinit -> i64
fn InputAutomationTypeJPanel__clinit ()
    returning i64
    if ((deref InputAutomationTypeJPanel__sinit) != 0:i64)
        return 0:i64
    InputAutomationTypeJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig InputAutomationTypeJPanel__initFields i64 -> i64
fn InputAutomationTypeJPanel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationTypeJPanel__init_0 i64 -> i64
fn InputAutomationTypeJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationTypeJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationTypeJPanel__new_0 -> i64
fn InputAutomationTypeJPanel__new_0 ()
    returning i64
    (InputAutomationTypeJPanel__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationTypeJPanel) (deref jsize_InputAutomationTypeJPanel))
    (InputAutomationTypeJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationTypeJPanel__m_getInputAutomationTypeJComboBox_0 i64 -> i64
fn InputAutomationTypeJPanel__m_getInputAutomationTypeJComboBox_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox this)
# jsig InputAutomationTypeJPanel__m_setInputAutomationTypeJComboBox_1__pO__xJComboBox i64 i64 -> i64
fn InputAutomationTypeJPanel__m_setInputAutomationTypeJComboBox_1__pO__xJComboBox (this p_inputAutomationTypeJComboBox)
    returning i64
    let this = (jI this)
    let p_inputAutomationTypeJComboBox = (jI p_inputAutomationTypeJComboBox)
    local l_inputAutomationTypeJComboBox : i64 = p_inputAutomationTypeJComboBox
    (InputAutomationTypeJPanel__uset_inputAutomationTypeJComboBox this (deref l_inputAutomationTypeJComboBox))
    return 0:i64
# jsig InputAutomationTypeJPanel__m_initComponents_0 i64 -> i64
fn InputAutomationTypeJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (InputAutomationTypeJPanel__uset_inputAutomationTypeJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationTypeJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox this) (DefaultComboBoxModel__new_1 (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (jr_str "DirectX")) (jr_aput ja1 1:i64 (jr_str "DirectX 8")) (jr_aput ja1 2:i64 (jr_str "Low Level")) (jr_aput ja1 3:i64 (jr_str "Java Robot")) ja1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationTypeJPanel__uget_jLabel1 this) (jr_str "Input Type:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOIII__xJComboBox_int_int_short (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (InputAutomationTypeJPanel__uget_jLabel1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox this) 0:i64 98:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (InputAutomationTypeJPanel__uget_jLabel1 this)) (InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

