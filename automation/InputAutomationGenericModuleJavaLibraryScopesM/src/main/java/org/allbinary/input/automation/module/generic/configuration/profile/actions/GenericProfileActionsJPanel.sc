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
# jclass GenericProfileActionsJPanel extends JPanel
# jfield GenericProfileActionsJPanel logUtil commonStrings genericProfileActions genericProfileActionJPanel blankGenericProfileActionJPanel deleteActionJButton genericProfileActionsJList genericProfileActionsJPanel genericProfileActionsJScrollPane newActionJButton newProfileActionJDialog newProfileActionJLabel newProfileActionJTextField okNewProfileActionJButton saveJButton
global GenericProfileActionsJPanel__sinit = 0:i64
# jsig GenericProfileActionsJPanel__clinit -> i64
fn GenericProfileActionsJPanel__clinit ()
    returning i64
    if ((deref GenericProfileActionsJPanel__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionsJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig GenericProfileActionsJPanel__initFields i64 -> i64
fn GenericProfileActionsJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfileActionsJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionsJPanel__init_0 i64 -> i64
fn GenericProfileActionsJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionsJPanel__new_0 -> i64
fn GenericProfileActionsJPanel__new_0 ()
    returning i64
    (GenericProfileActionsJPanel__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionsJPanel) (deref jsize_GenericProfileActionsJPanel))
    (GenericProfileActionsJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionsJPanel__m_initComponents_0 i64 -> i64
fn GenericProfileActionsJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (GenericProfileActionsJPanel__uset_newProfileActionJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_newProfileActionJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_okNewProfileActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_newProfileActionJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_genericProfileActionsJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_genericProfileActionsJScrollPane this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_genericProfileActionsJList this (JList__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_newActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_deleteActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_saveJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel__uset_blankGenericProfileActionJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (GenericProfileActionsJPanel__uget_newProfileActionJDialog this) (Dimension__new_2 250:i64 150:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setResizable_1__hZ (GenericProfileActionsJPanel__uget_newProfileActionJDialog this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionsJPanel__uget_newProfileActionJLabel this) (jr_str "New Action Name"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionsJPanel__uget_okNewProfileActionJButton this) (jr_str "Ok"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (GenericProfileActionsJPanel__uget_okNewProfileActionJButton this) (GenericProfileActionsJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newProfileActionJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (GenericProfileActionsJPanel__uget_newProfileActionJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (GenericProfileActionsJPanel__uget_newProfileActionJDialog this)) (deref l_newProfileActionJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_newProfileActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_newProfileActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_newProfileActionJDialogLayout)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_newProfileActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_newProfileActionJDialogLayout)) 93:i64 93:i64 93:i64) (GenericProfileActionsJPanel__uget_okNewProfileActionJButton this))) (jm_addComponent_1__hO__xJLabel (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_newProfileActionJDialogLayout)) 75:i64 75:i64 75:i64) (GenericProfileActionsJPanel__uget_newProfileActionJLabel this))) (jm_addComponent_4__hOUIU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_newProfileActionJDialogLayout)) 29:i64 29:i64 29:i64) (GenericProfileActionsJPanel__uget_newProfileActionJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 178:i64 (GroupLayout__sget_PREFERRED_SIZE)))) 34:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_newProfileActionJDialogLayout) (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_newProfileActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addContainerGap_0 (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUII (jm_addComponent_4__hOUUU (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_newProfileActionJDialogLayout))) (GenericProfileActionsJPanel__uget_newProfileActionJLabel this)) 21:i64 21:i64 21:i64) (GenericProfileActionsJPanel__uget_newProfileActionJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 20:i64 (Short__sget_MAX_VALUE)) (GenericProfileActionsJPanel__uget_okNewProfileActionJButton this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreferredSize_1__hO__xDimension (GenericProfileActionsJPanel__uget_genericProfileActionsJPanel this) (Dimension__new_2 10000:i64 10000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListSelectionListener_1__hO__xListSelectionListener (GenericProfileActionsJPanel__uget_genericProfileActionsJList this) (GenericProfileActionsJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setViewportView_1__hO (GenericProfileActionsJPanel__uget_genericProfileActionsJScrollPane this) (GenericProfileActionsJPanel__uget_genericProfileActionsJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionsJPanel__uget_newActionJButton this) (jr_str "New"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (GenericProfileActionsJPanel__uget_newActionJButton this) (GenericProfileActionsJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionsJPanel__uget_deleteActionJButton this) (jr_str "Delete"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (GenericProfileActionsJPanel__uget_deleteActionJButton this) (GenericProfileActionsJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (GenericProfileActionsJPanel__uget_saveJButton this) (jr_str "Save"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (GenericProfileActionsJPanel__uget_saveJButton this) (GenericProfileActionsJPanel_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this) (Dimension__new_2 500:i64 300:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_blankGenericProfileActionJPanelLayout : i64 = (GroupLayout__new_1 (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this) (deref l_blankGenericProfileActionJPanelLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_blankGenericProfileActionJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_blankGenericProfileActionJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 500:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_blankGenericProfileActionJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_blankGenericProfileActionJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 296:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_genericProfileActionsJPanelLayout : i64 = (GroupLayout__new_1 (GenericProfileActionsJPanel__uget_genericProfileActionsJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (GenericProfileActionsJPanel__uget_genericProfileActionsJPanel this) (deref l_genericProfileActionsJPanelLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_genericProfileActionsJPanelLayout) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_genericProfileActionsJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUUI (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_createSequentialGroup_0 (deref l_genericProfileActionsJPanelLayout)) (GenericProfileActionsJPanel__uget_genericProfileActionsJScrollPane this) (GroupLayout__sget_PREFERRED_SIZE) 95:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))) (jm_addContainerGap_0 (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_createSequentialGroup_0 (deref l_genericProfileActionsJPanelLayout)) (GenericProfileActionsJPanel__uget_newActionJButton this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (GenericProfileActionsJPanel__uget_deleteActionJButton this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (GenericProfileActionsJPanel__uget_saveJButton this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_genericProfileActionsJPanelLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_genericProfileActionsJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hUI (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_genericProfileActionsJPanelLayout)) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJButton (jm_createParallelGroup_1__hU (deref l_genericProfileActionsJPanelLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (GenericProfileActionsJPanel__uget_newActionJButton this)) (GenericProfileActionsJPanel__uget_deleteActionJButton this)) (GenericProfileActionsJPanel__uget_saveJButton this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUII (jm_addComponent_4__hOIII__xJPanel_int_int_short (jm_createParallelGroup_2__hUZ (deref l_genericProfileActionsJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment)) 0:i64) (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this) 0:i64 296:i64 (Short__sget_MAX_VALUE)) (GenericProfileActionsJPanel__uget_genericProfileActionsJScrollPane this) (GroupLayout__sget_DEFAULT_SIZE) 296:i64 (Short__sget_MAX_VALUE))) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hUI (jm_addComponent_4__hOUIU (jm_createSequentialGroup_0 (deref l_layout)) (GenericProfileActionsJPanel__uget_genericProfileActionsJPanel this) (GroupLayout__sget_PREFERRED_SIZE) 596:i64 (GroupLayout__sget_PREFERRED_SIZE)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addComponent_4__hOUIU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (GenericProfileActionsJPanel__uget_genericProfileActionsJPanel this) (GroupLayout__sget_PREFERRED_SIZE) 336:i64 (GroupLayout__sget_PREFERRED_SIZE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionsJPanel__m_setModel_0 i64 -> i64
fn GenericProfileActionsJPanel__m_setModel_0 (this)
    returning i64
    let this = (jI this)
    local l_defaultListModelHelper : i64 = (jm_getDefaultListModelHelper_0 (jm_getGenericProfileActions_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getSize_0 (jm_getListModel_0 (deref l_defaultListModelHelper))) > 0:i64)))
        (jm_setModel_1__hU (GenericProfileActionsJPanel__uget_genericProfileActionsJList this) (jm_getListModel_0 (deref l_defaultListModelHelper)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericProfileActionsJPanel__m_saveJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel__m_saveJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_save_0 (jm_getGenericProfileActions_0 this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GenericProfileActionsJPanel__uget_logUtil this) (jgetf_EXCEPTION (GenericProfileActionsJPanel__uget_commonStrings this)) this (jr_str "saveJButtonActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionsJPanel__m_updateProfileActionUI_1__pS i64 i64 -> i64
fn GenericProfileActionsJPanel__m_updateProfileActionUI_1__pS (this p_profileActionNameString)
    returning i64
    let this = (jI this)
    let p_profileActionNameString = (jI p_profileActionNameString)
    local l_profileActionNameString : i64 = p_profileActionNameString
    (jm_removeAll_0 (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_profileActionNameString) != 0:i64)))
        local l_genericProfileAction : i64 = (jm_getAction_1__hS (jm_getGenericProfileActions_0 this) (deref l_profileActionNameString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setGenericProfileActionJPanel_1__hO__xGenericProfileActionJPanel this (GenericProfileActionJPanel__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setGenericProfileAction_1__hO__xGenericProfileAction (jm_getGenericProfileActionJPanel_0 this) (deref l_genericProfileAction))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateProfileActionUI_0 (jm_getGenericProfileActionJPanel_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_layout : i64 = (jm_getLayout_0 (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addComponent_4__hOUUU (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 395:i64 (Short__sget_MAX_VALUE)) (jm_getGenericProfileActionJPanel_0 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addComponent_4__hOUUU (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 256:i64 (Short__sget_MAX_VALUE)) (jm_getGenericProfileActionJPanel_0 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (GenericProfileActionsJPanel__uget_logUtil this) (jr_str "Setting Configuration Profile Actions JPanel") this (jr_str "genericProfileActionsJListValueChanged"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericProfileActionsJPanel__m_genericProfileActionsJListValueChanged_1__pO__xListSelectionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel__m_genericProfileActionsJListValueChanged_1__pO__xListSelectionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_profileActionNameString : i64 = (jm_getSelectedValue_0 (GenericProfileActionsJPanel__uget_genericProfileActionsJList this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateProfileActionUI_1__hS this (deref l_profileActionNameString))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GenericProfileActionsJPanel__uget_logUtil this) (jgetf_EXCEPTION (GenericProfileActionsJPanel__uget_commonStrings this)) this (jr_str "genericProfileActionsJListValueChanged") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionsJPanel__m_okNewProfileActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel__m_okNewProfileActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_newActionName : i64 = (jm_getText_0 (GenericProfileActionsJPanel__uget_newProfileActionJTextField this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (jm_getGenericProfileActions_0 this) (deref l_newActionName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setModel_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setSelectedValue_2__hSZ (GenericProfileActionsJPanel__uget_genericProfileActionsJList this) (deref l_newActionName) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (GenericProfileActionsJPanel__uget_newProfileActionJDialog this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateProfileActionUI_1__hS this (deref l_newActionName))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GenericProfileActionsJPanel__uget_logUtil this) (jgetf_EXCEPTION (GenericProfileActionsJPanel__uget_commonStrings this)) this (jr_str "okNewProfileActionJButtonActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionsJPanel__m_deleteActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel__m_deleteActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_anyType : i64 = (jm_getSelectedValues_0 (GenericProfileActionsJPanel__uget_genericProfileActionsJList this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N75775 : bool = true
        loop ()
            if (not (deref jfirst_N75775))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75775 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_anyType))))))
                break;
            local l_nextSelectedValueString : i64 = (jr_aget (deref l_anyType) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_remove_1__hS (jm_getGenericProfileActions_0 this) (deref l_nextSelectedValueString))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_selectFirstElement_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GenericProfileActionsJPanel__uget_logUtil this) (jgetf_EXCEPTION (GenericProfileActionsJPanel__uget_commonStrings this)) this (jr_str "deleteActionJButtonActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionsJPanel__m_selectFirstElement_0 i64 -> i64
fn GenericProfileActionsJPanel__m_selectFirstElement_0 (this)
    returning i64
    let this = (jI this)
    (jm_setModel_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getSize_0 (jm_getModel_0 (GenericProfileActionsJPanel__uget_genericProfileActionsJList this))) > 0:i64)))
        (jm_setSelectedValue_2__hUZ (GenericProfileActionsJPanel__uget_genericProfileActionsJList this) (jm_getElementAt_1__hI (jm_getModel_0 (GenericProfileActionsJPanel__uget_genericProfileActionsJList this)) 0:i64) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateProfileActionUI_1__hO__xString this (jm_getElementAt_1__hI (jm_getModel_0 (GenericProfileActionsJPanel__uget_genericProfileActionsJList this)) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_removeAll_0 (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_repaint_0 (GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericProfileActionsJPanel__m_getGenericProfileActionJPanel_0 i64 -> i64
fn GenericProfileActionsJPanel__m_getGenericProfileActionJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActionsJPanel__uget_genericProfileActionJPanel this)
# jsig GenericProfileActionsJPanel__m_setGenericProfileActionJPanel_1__pO__xGenericProfileActionJPanel i64 i64 -> i64
fn GenericProfileActionsJPanel__m_setGenericProfileActionJPanel_1__pO__xGenericProfileActionJPanel (this p_genericProfileActionJPanel)
    returning i64
    let this = (jI this)
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    local l_genericProfileActionJPanel : i64 = p_genericProfileActionJPanel
    (GenericProfileActionsJPanel__uset_genericProfileActionJPanel this (deref l_genericProfileActionJPanel))
    return 0:i64
# jsig GenericProfileActionsJPanel__m_getGenericProfileActions_0 i64 -> i64
fn GenericProfileActionsJPanel__m_getGenericProfileActions_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActionsJPanel__uget_genericProfileActions this)
# jsig GenericProfileActionsJPanel__m_setGenericProfileActions_1__pO__xGenericProfileActions i64 i64 -> i64
fn GenericProfileActionsJPanel__m_setGenericProfileActions_1__pO__xGenericProfileActions (this p_genericProfileActions)
    returning i64
    let this = (jI this)
    let p_genericProfileActions = (jI p_genericProfileActions)
    local l_genericProfileActions : i64 = p_genericProfileActions
    (GenericProfileActionsJPanel__uset_genericProfileActions this (deref l_genericProfileActions))
    return 0:i64
# jsig GenericProfileActionsJPanel__m_newActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel__m_newActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ (GenericProfileActionsJPanel__uget_newProfileActionJDialog this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionsJPanel_1 extends ActionListener
# jfield GenericProfileActionsJPanel_1 jouter
# jouter GenericProfileActionsJPanel_1 GenericProfileActionsJPanel
# jsig GenericProfileActionsJPanel_1__clinit -> i64
fn GenericProfileActionsJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionsJPanel_1__initFields i64 -> i64
fn GenericProfileActionsJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionsJPanel_1__new_1 i64 -> i64
fn GenericProfileActionsJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionsJPanel_1) (deref jsize_GenericProfileActionsJPanel_1))
    (GenericProfileActionsJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionsJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionsJPanel_1__u_okNewProfileActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionsJPanel_2 extends ListSelectionListener
# jfield GenericProfileActionsJPanel_2 jouter
# jouter GenericProfileActionsJPanel_2 GenericProfileActionsJPanel
# jsig GenericProfileActionsJPanel_2__clinit -> i64
fn GenericProfileActionsJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionsJPanel_2__initFields i64 -> i64
fn GenericProfileActionsJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionsJPanel_2__new_1 i64 -> i64
fn GenericProfileActionsJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionsJPanel_2) (deref jsize_GenericProfileActionsJPanel_2))
    (GenericProfileActionsJPanel_2__uset_jouter (deref this) p_jouter)
    (ListSelectionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionsJPanel_2__m_valueChanged_1__pO__xListSelectionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel_2__m_valueChanged_1__pO__xListSelectionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionsJPanel_2__u_genericProfileActionsJListValueChanged_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionsJPanel_3 extends ActionListener
# jfield GenericProfileActionsJPanel_3 jouter
# jouter GenericProfileActionsJPanel_3 GenericProfileActionsJPanel
# jsig GenericProfileActionsJPanel_3__clinit -> i64
fn GenericProfileActionsJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionsJPanel_3__initFields i64 -> i64
fn GenericProfileActionsJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionsJPanel_3__new_1 i64 -> i64
fn GenericProfileActionsJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionsJPanel_3) (deref jsize_GenericProfileActionsJPanel_3))
    (GenericProfileActionsJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionsJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionsJPanel_3__u_newActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionsJPanel_4 extends ActionListener
# jfield GenericProfileActionsJPanel_4 jouter
# jouter GenericProfileActionsJPanel_4 GenericProfileActionsJPanel
# jsig GenericProfileActionsJPanel_4__clinit -> i64
fn GenericProfileActionsJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionsJPanel_4__initFields i64 -> i64
fn GenericProfileActionsJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionsJPanel_4__new_1 i64 -> i64
fn GenericProfileActionsJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionsJPanel_4) (deref jsize_GenericProfileActionsJPanel_4))
    (GenericProfileActionsJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionsJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionsJPanel_4__u_deleteActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass GenericProfileActionsJPanel_5 extends ActionListener
# jfield GenericProfileActionsJPanel_5 jouter
# jouter GenericProfileActionsJPanel_5 GenericProfileActionsJPanel
# jsig GenericProfileActionsJPanel_5__clinit -> i64
fn GenericProfileActionsJPanel_5__clinit ()
    returning i64
    return 0:i64
# jsig GenericProfileActionsJPanel_5__initFields i64 -> i64
fn GenericProfileActionsJPanel_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionsJPanel_5__new_1 i64 -> i64
fn GenericProfileActionsJPanel_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_GenericProfileActionsJPanel_5) (deref jsize_GenericProfileActionsJPanel_5))
    (GenericProfileActionsJPanel_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsJPanel_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionsJPanel_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn GenericProfileActionsJPanel_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (GenericProfileActionsJPanel_5__u_saveJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

