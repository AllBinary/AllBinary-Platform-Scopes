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
# jpackage org.allbinary.input.automation.module.configuration
# jclass BlankModuleConfigurationJPanel extends JPanel
# jfield BlankModuleConfigurationJPanel jLabel1
global BlankModuleConfigurationJPanel__sinit = 0:i64
# jsig BlankModuleConfigurationJPanel__clinit -> i64
fn BlankModuleConfigurationJPanel__clinit ()
    returning i64
    if ((deref BlankModuleConfigurationJPanel__sinit) != 0:i64)
        return 0:i64
    BlankModuleConfigurationJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig BlankModuleConfigurationJPanel__initFields i64 -> i64
fn BlankModuleConfigurationJPanel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BlankModuleConfigurationJPanel__init_0 i64 -> i64
fn BlankModuleConfigurationJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BlankModuleConfigurationJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BlankModuleConfigurationJPanel__new_0 -> i64
fn BlankModuleConfigurationJPanel__new_0 ()
    returning i64
    (BlankModuleConfigurationJPanel__clinit)
    local this : i64 = (jnew (deref jcid_BlankModuleConfigurationJPanel) (deref jsize_BlankModuleConfigurationJPanel))
    (BlankModuleConfigurationJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BlankModuleConfigurationJPanel__m_initComponents_0 i64 -> i64
fn BlankModuleConfigurationJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (BlankModuleConfigurationJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (BlankModuleConfigurationJPanel__uget_jLabel1 this) (jr_str "No Configuration Available"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_2__hII (jm_createSequentialGroup_0 (deref l_layout)) 231:i64 (Short__sget_MAX_VALUE)) (BlankModuleConfigurationJPanel__uget_jLabel1 this)) 225:i64 225:i64 225:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (BlankModuleConfigurationJPanel__uget_jLabel1 this)) 362:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

