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
# jclass ActionScriptItemJPanel extends JPanel
# jfield ActionScriptItemJPanel childActionScriptConditionJPanel newActionScriptConditionJPanel newActionScriptInputJPanel removeJPanel scriptItemJPanel
global ActionScriptItemJPanel__sinit = 0:i64
# jsig ActionScriptItemJPanel__clinit -> i64
fn ActionScriptItemJPanel__clinit ()
    returning i64
    if ((deref ActionScriptItemJPanel__sinit) != 0:i64)
        return 0:i64
    ActionScriptItemJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ActionScriptItemJPanel__initFields i64 -> i64
fn ActionScriptItemJPanel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActionScriptItemJPanel__init_0 i64 -> i64
fn ActionScriptItemJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActionScriptItemJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ActionScriptItemJPanel__new_0 -> i64
fn ActionScriptItemJPanel__new_0 ()
    returning i64
    (ActionScriptItemJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ActionScriptItemJPanel) (deref jsize_ActionScriptItemJPanel))
    (ActionScriptItemJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActionScriptItemJPanel__m_getNewActionScriptInputJPanel_0 i64 -> i64
fn ActionScriptItemJPanel__m_getNewActionScriptInputJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (ActionScriptItemJPanel__uget_newActionScriptInputJPanel this)
# jsig ActionScriptItemJPanel__m_setNewActionScriptInputJPanel_1__pO__xJPanel i64 i64 -> i64
fn ActionScriptItemJPanel__m_setNewActionScriptInputJPanel_1__pO__xJPanel (this p_newActionScriptInputJPanel)
    returning i64
    let this = (jI this)
    let p_newActionScriptInputJPanel = (jI p_newActionScriptInputJPanel)
    local l_newActionScriptInputJPanel : i64 = p_newActionScriptInputJPanel
    (ActionScriptItemJPanel__uset_newActionScriptInputJPanel this (deref l_newActionScriptInputJPanel))
    return 0:i64
# jsig ActionScriptItemJPanel__m_getRemoveJPanel_0 i64 -> i64
fn ActionScriptItemJPanel__m_getRemoveJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (ActionScriptItemJPanel__uget_removeJPanel this)
# jsig ActionScriptItemJPanel__m_setRemoveJPanel_1__pO__xJPanel i64 i64 -> i64
fn ActionScriptItemJPanel__m_setRemoveJPanel_1__pO__xJPanel (this p_removeJPanel)
    returning i64
    let this = (jI this)
    let p_removeJPanel = (jI p_removeJPanel)
    local l_removeJPanel : i64 = p_removeJPanel
    (ActionScriptItemJPanel__uset_removeJPanel this (deref l_removeJPanel))
    return 0:i64
# jsig ActionScriptItemJPanel__m_getScriptItemJPanel_0 i64 -> i64
fn ActionScriptItemJPanel__m_getScriptItemJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (ActionScriptItemJPanel__uget_scriptItemJPanel this)
# jsig ActionScriptItemJPanel__m_setScriptItemJPanel_1__pO__xJPanel i64 i64 -> i64
fn ActionScriptItemJPanel__m_setScriptItemJPanel_1__pO__xJPanel (this p_scriptItemJPanel)
    returning i64
    let this = (jI this)
    let p_scriptItemJPanel = (jI p_scriptItemJPanel)
    local l_scriptItemJPanel : i64 = p_scriptItemJPanel
    (ActionScriptItemJPanel__uset_scriptItemJPanel this (deref l_scriptItemJPanel))
    return 0:i64
# jsig ActionScriptItemJPanel__m_getNewActionScriptConditionJPanel_0 i64 -> i64
fn ActionScriptItemJPanel__m_getNewActionScriptConditionJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (ActionScriptItemJPanel__uget_newActionScriptConditionJPanel this)
# jsig ActionScriptItemJPanel__m_setNewActionScriptConditionJPanel_1__pO__xJPanel i64 i64 -> i64
fn ActionScriptItemJPanel__m_setNewActionScriptConditionJPanel_1__pO__xJPanel (this p_newActionScriptConditionJPanel)
    returning i64
    let this = (jI this)
    let p_newActionScriptConditionJPanel = (jI p_newActionScriptConditionJPanel)
    local l_newActionScriptConditionJPanel : i64 = p_newActionScriptConditionJPanel
    (ActionScriptItemJPanel__uset_newActionScriptConditionJPanel this (deref l_newActionScriptConditionJPanel))
    return 0:i64
# jsig ActionScriptItemJPanel__m_getChildActionScriptConditionJPanel_0 i64 -> i64
fn ActionScriptItemJPanel__m_getChildActionScriptConditionJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (ActionScriptItemJPanel__uget_childActionScriptConditionJPanel this)
# jsig ActionScriptItemJPanel__m_setChildActionScriptConditionJPanel_1__pO__xJPanel i64 i64 -> i64
fn ActionScriptItemJPanel__m_setChildActionScriptConditionJPanel_1__pO__xJPanel (this p_childActionScriptConditionJPanel)
    returning i64
    let this = (jI this)
    let p_childActionScriptConditionJPanel = (jI p_childActionScriptConditionJPanel)
    local l_childActionScriptConditionJPanel : i64 = p_childActionScriptConditionJPanel
    (ActionScriptItemJPanel__uset_childActionScriptConditionJPanel this (deref l_childActionScriptConditionJPanel))
    return 0:i64
# jsig ActionScriptItemJPanel__m_initComponents_0 i64 -> i64
fn ActionScriptItemJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ActionScriptItemJPanel__uset_newActionScriptInputJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActionScriptItemJPanel__uset_childActionScriptConditionJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActionScriptItemJPanel__uset_newActionScriptConditionJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActionScriptItemJPanel__uset_scriptItemJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActionScriptItemJPanel__uset_removeJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (ActionScriptItemJPanel__uget_newActionScriptInputJPanel this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_childActionScriptConditionJPanelLayout : i64 = (GroupLayout__new_1 (ActionScriptItemJPanel__uget_childActionScriptConditionJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (ActionScriptItemJPanel__uget_childActionScriptConditionJPanel this) (deref l_childActionScriptConditionJPanelLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_childActionScriptConditionJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_childActionScriptConditionJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 229:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_childActionScriptConditionJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_childActionScriptConditionJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 8:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (ActionScriptItemJPanel__uget_newActionScriptConditionJPanel this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (ActionScriptItemJPanel__uget_scriptItemJPanel this) (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (ActionScriptItemJPanel__uget_removeJPanel this) (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (ActionScriptItemJPanel__uget_removeJPanel this) (Dimension__new_2 30:i64 20:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addComponent_4__hOUUI (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUII (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_createSequentialGroup_0 (deref l_layout)) (ActionScriptItemJPanel__uget_scriptItemJPanel this) (GroupLayout__sget_PREFERRED_SIZE) 167:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ActionScriptItemJPanel__uget_removeJPanel this) (GroupLayout__sget_DEFAULT_SIZE) 56:i64 (Short__sget_MAX_VALUE))) (ActionScriptItemJPanel__uget_newActionScriptInputJPanel this) (GroupLayout__sget_DEFAULT_SIZE) 229:i64 (Short__sget_MAX_VALUE)) (ActionScriptItemJPanel__uget_newActionScriptConditionJPanel this) (GroupLayout__sget_DEFAULT_SIZE) 229:i64 (Short__sget_MAX_VALUE)) (ActionScriptItemJPanel__uget_childActionScriptConditionJPanel this) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addComponent_5__hOUUII (jm_addComponent_4__hOUII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ActionScriptItemJPanel__uget_scriptItemJPanel this) (GroupLayout__sget_DEFAULT_SIZE) 31:i64 (Short__sget_MAX_VALUE)) (ActionScriptItemJPanel__uget_removeJPanel this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 31:i64 (Short__sget_MAX_VALUE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ActionScriptItemJPanel__uget_childActionScriptConditionJPanel this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ActionScriptItemJPanel__uget_newActionScriptConditionJPanel this) (GroupLayout__sget_PREFERRED_SIZE) 28:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ActionScriptItemJPanel__uget_newActionScriptInputJPanel this) (GroupLayout__sget_PREFERRED_SIZE) 30:i64 (GroupLayout__sget_PREFERRED_SIZE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

