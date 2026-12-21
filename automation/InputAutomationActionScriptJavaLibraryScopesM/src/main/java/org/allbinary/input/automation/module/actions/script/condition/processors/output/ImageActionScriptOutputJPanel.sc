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
# jclass ImageActionScriptOutputJPanel extends JPanel
# jfield ImageActionScriptOutputJPanel logUtil commonStrings capturedImageActionScriptOutputInterface capturedImageActionJButton capturedImageActionJDialog displayJCheckBox itemTypesJList jLabel1 jScrollPane1 okJButton saveJCheckBox titleJLabel
global ImageActionScriptOutputJPanel__sinit = 0:i64
# jsig ImageActionScriptOutputJPanel__clinit -> i64
fn ImageActionScriptOutputJPanel__clinit ()
    returning i64
    if ((deref ImageActionScriptOutputJPanel__sinit) != 0:i64)
        return 0:i64
    ImageActionScriptOutputJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ImageActionScriptOutputJPanel__initFields i64 -> i64
fn ImageActionScriptOutputJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (ImageActionScriptOutputJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel__init_1 i64 i64 -> i64
fn ImageActionScriptOutputJPanel__init_1 (this p_capturedImageActionScriptOutputInterface)
    returning i64
    let this = (jI this)
    let p_capturedImageActionScriptOutputInterface = (jI p_capturedImageActionScriptOutputInterface)
    local l_capturedImageActionScriptOutputInterface : i64 = p_capturedImageActionScriptOutputInterface
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__initFields this)
    (jm_putF_3__hSOS (ImageActionScriptOutputJPanel__uget_logUtil this) (jgetf_START (ImageActionScriptOutputJPanel__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ImageActionScriptOutputJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_capturedImageActionScriptOutputInterface this (deref l_capturedImageActionScriptOutputInterface))
    (jm_set_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel__new_1 i64 -> i64
fn ImageActionScriptOutputJPanel__new_1 (p_capturedImageActionScriptOutputInterface)
    returning i64
    let p_capturedImageActionScriptOutputInterface = (jI p_capturedImageActionScriptOutputInterface)
    (ImageActionScriptOutputJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutputJPanel) (deref jsize_ImageActionScriptOutputJPanel))
    (ImageActionScriptOutputJPanel__init_1 (deref this) p_capturedImageActionScriptOutputInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutputJPanel__m_set_0 i64 -> i64
fn ImageActionScriptOutputJPanel__m_set_0 (this)
    returning i64
    let this = (jI this)
    (jm_setImageTypeJlistModel_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageTypes : i64 = (jm_getImageTypes_0 (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_getVector_0 (deref l_imageTypes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_selectedArray : i64 = (jr_newArray (jm_size_0 (deref l_vector)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69316 : bool = true
    loop ()
        if (not (deref jfirst_N69316))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69316 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_imageType : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_selectedArray) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1) (jm_getIndex_0 (deref l_imageType)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedIndices_1__hA__xintA (ImageActionScriptOutputJPanel__uget_itemTypesJList this) (deref l_selectedArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isSaved_0 (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this)))
        (jm_setSelected_1__hZ (ImageActionScriptOutputJPanel__uget_saveJCheckBox this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isSaved_0 (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this)))
        (jm_setSelected_1__hZ (ImageActionScriptOutputJPanel__uget_displayJCheckBox this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_log_0 (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel__m_update_0 i64 -> i64
fn ImageActionScriptOutputJPanel__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_anyType : i64 = (jm_getSelectedValues_0 (ImageActionScriptOutputJPanel__uget_itemTypesJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageTypes : i64 = (ImageTypes__s_valueOf_1__hA__xAnyA (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setImageTypes_1__hO__xImageTypes (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this) (deref l_imageTypes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isSelected_0 (ImageActionScriptOutputJPanel__uget_saveJCheckBox this)))
        (jm_setSaved_1__hZ (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setSaved_1__hZ (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isSelected_0 (ImageActionScriptOutputJPanel__uget_displayJCheckBox this)))
        (jm_setDisplay_1__hZ (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setDisplay_1__hZ (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_log_0 (ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel__m_setImageTypeJlistModel_0 i64 -> i64
fn ImageActionScriptOutputJPanel__m_setImageTypeJlistModel_0 (this)
    returning i64
    let this = (jI this)
    local l_defaultListModel : i64 = (DefaultListModel__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (InputImageType__s_getAllAsVector_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70217 : bool = true
    loop ()
        if (not (deref jfirst_N70217))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70217 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_imageType : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addElement_1__hS (deref l_defaultListModel) (jm_getName_0 (deref l_imageType)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultListModel (ImageActionScriptOutputJPanel__uget_itemTypesJList this) (deref l_defaultListModel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel__m_getCapturedImageActionJDialog_0 i64 -> i64
fn ImageActionScriptOutputJPanel__m_getCapturedImageActionJDialog_0 (this)
    returning i64
    let this = (jI this)
    return (ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog this)
# jsig ImageActionScriptOutputJPanel__m_setCapturedImageActionJDialog_1__pO__xJDialog i64 i64 -> i64
fn ImageActionScriptOutputJPanel__m_setCapturedImageActionJDialog_1__pO__xJDialog (this p_capturedImageActionJDialog)
    returning i64
    let this = (jI this)
    let p_capturedImageActionJDialog = (jI p_capturedImageActionJDialog)
    local l_capturedImageActionJDialog : i64 = p_capturedImageActionJDialog
    (ImageActionScriptOutputJPanel__uset_capturedImageActionJDialog this (deref l_capturedImageActionJDialog))
    return 0:i64
# jsig ImageActionScriptOutputJPanel__m_initComponents_0 i64 -> i64
fn ImageActionScriptOutputJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ImageActionScriptOutputJPanel__uset_capturedImageActionJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_titleJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_okJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_saveJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_displayJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_jScrollPane1 this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_itemTypesJList this (JList__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_capturedImageActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog this) (Dimension__new_2 250:i64 250:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageActionScriptOutputJPanel__uget_titleJLabel this) (jr_str "Image Output Options"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageActionScriptOutputJPanel__uget_okJButton this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageActionScriptOutputJPanel__uget_okJButton this) (ImageActionScriptOutputJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageActionScriptOutputJPanel__uget_saveJCheckBox this) (jr_str "Save To File"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBorder_1__hU (ImageActionScriptOutputJPanel__uget_saveJCheckBox this) (BorderFactory__s_createEmptyBorder_4__hIIII 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMargin_1__hO__xInsets (ImageActionScriptOutputJPanel__uget_saveJCheckBox this) (Insets__new_4 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageActionScriptOutputJPanel__uget_displayJCheckBox this) (jr_str "Display"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBorder_1__hU (ImageActionScriptOutputJPanel__uget_displayJCheckBox this) (BorderFactory__s_createEmptyBorder_4__hIIII 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMargin_1__hO__xInsets (ImageActionScriptOutputJPanel__uget_displayJCheckBox this) (Insets__new_4 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageActionScriptOutputJPanel__uget_displayJCheckBox this) (ImageActionScriptOutputJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xAbstractListModel (ImageActionScriptOutputJPanel__uget_itemTypesJList this) (ImageActionScriptOutputJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setViewportView_1__hO (ImageActionScriptOutputJPanel__uget_jScrollPane1 this) (ImageActionScriptOutputJPanel__uget_itemTypesJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_capturedImageActionJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog this)) (deref l_capturedImageActionJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_capturedImageActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_capturedImageActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_capturedImageActionJDialogLayout)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_capturedImageActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJLabel (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_capturedImageActionJDialogLayout)) 61:i64 61:i64 61:i64) (ImageActionScriptOutputJPanel__uget_titleJLabel this))) (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_capturedImageActionJDialogLayout))) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_capturedImageActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_2__hOU (jm_addComponent_1__hO__xJCheckBox (jm_createParallelGroup_1__hU (deref l_capturedImageActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ImageActionScriptOutputJPanel__uget_displayJCheckBox this)) (ImageActionScriptOutputJPanel__uget_saveJCheckBox this) (jgetf_TRAILING (GroupLayout__sget_Alignment)))) (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_capturedImageActionJDialogLayout)) 84:i64 84:i64 84:i64) (ImageActionScriptOutputJPanel__uget_okJButton this))))) (jm_addComponent_4__hOUII (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_capturedImageActionJDialogLayout))) (ImageActionScriptOutputJPanel__uget_jScrollPane1 this) (GroupLayout__sget_DEFAULT_SIZE) 216:i64 (Short__sget_MAX_VALUE)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_capturedImageActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_capturedImageActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_addComponent_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUII (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_capturedImageActionJDialogLayout)) (ImageActionScriptOutputJPanel__uget_titleJLabel this)) 5:i64 5:i64 5:i64) (ImageActionScriptOutputJPanel__uget_jScrollPane1 this) (GroupLayout__sget_DEFAULT_SIZE) 105:i64 (Short__sget_MAX_VALUE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageActionScriptOutputJPanel__uget_saveJCheckBox this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageActionScriptOutputJPanel__uget_displayJCheckBox this)) 9:i64 9:i64 9:i64) (ImageActionScriptOutputJPanel__uget_okJButton this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel__u_setMinimumSize_1__hO__xDimension this (Dimension__new_2 100:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageActionScriptOutputJPanel__uget_capturedImageActionJButton this) (jr_str "Edit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageActionScriptOutputJPanel__uget_capturedImageActionJButton this) (ImageActionScriptOutputJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageActionScriptOutputJPanel__uget_jLabel1 this) (jr_str "Capture Image:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUUI (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (ImageActionScriptOutputJPanel__uget_jLabel1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (ImageActionScriptOutputJPanel__uget_capturedImageActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageActionScriptOutputJPanel__uget_jLabel1 this)) (ImageActionScriptOutputJPanel__uget_capturedImageActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel__m_displayJCheckBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageActionScriptOutputJPanel__m_displayJCheckBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig ImageActionScriptOutputJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageActionScriptOutputJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVisible_1__hZ (jm_getCapturedImageActionJDialog_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel__m_capturedImageActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageActionScriptOutputJPanel__m_capturedImageActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ (jm_getCapturedImageActionJDialog_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageActionScriptOutputJPanel_1 extends ActionListener
# jfield ImageActionScriptOutputJPanel_1 jouter
# jouter ImageActionScriptOutputJPanel_1 ImageActionScriptOutputJPanel
# jsig ImageActionScriptOutputJPanel_1__clinit -> i64
fn ImageActionScriptOutputJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel_1__initFields i64 -> i64
fn ImageActionScriptOutputJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageActionScriptOutputJPanel_1__new_1 i64 -> i64
fn ImageActionScriptOutputJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutputJPanel_1) (deref jsize_ImageActionScriptOutputJPanel_1))
    (ImageActionScriptOutputJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutputJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageActionScriptOutputJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageActionScriptOutputJPanel_1__u_okJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageActionScriptOutputJPanel_2 extends ActionListener
# jfield ImageActionScriptOutputJPanel_2 jouter
# jouter ImageActionScriptOutputJPanel_2 ImageActionScriptOutputJPanel
# jsig ImageActionScriptOutputJPanel_2__clinit -> i64
fn ImageActionScriptOutputJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel_2__initFields i64 -> i64
fn ImageActionScriptOutputJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageActionScriptOutputJPanel_2__new_1 i64 -> i64
fn ImageActionScriptOutputJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutputJPanel_2) (deref jsize_ImageActionScriptOutputJPanel_2))
    (ImageActionScriptOutputJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutputJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageActionScriptOutputJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageActionScriptOutputJPanel_2__u_displayJCheckBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageActionScriptOutputJPanel_3 extends AbstractListModel
# jfield ImageActionScriptOutputJPanel_3 jouter strings
# jouter ImageActionScriptOutputJPanel_3 ImageActionScriptOutputJPanel
# jsig ImageActionScriptOutputJPanel_3__clinit -> i64
fn ImageActionScriptOutputJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel_3__initFields i64 -> i64
fn ImageActionScriptOutputJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    (ImageActionScriptOutputJPanel_3__uset_strings this (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 (jr_str "Item 1")) (jr_aput ja1 1:i64 (jr_str "Item 2")) (jr_aput ja1 2:i64 (jr_str "Item 3")) (jr_aput ja1 3:i64 (jr_str "Item 4")) (jr_aput ja1 4:i64 (jr_str "Item 5")) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel_3__new_1 i64 -> i64
fn ImageActionScriptOutputJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutputJPanel_3) (deref jsize_ImageActionScriptOutputJPanel_3))
    (ImageActionScriptOutputJPanel_3__uset_jouter (deref this) p_jouter)
    (AbstractListModel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutputJPanel_3__m_getSize_0 i64 -> i64
fn ImageActionScriptOutputJPanel_3__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jr_alen (ImageActionScriptOutputJPanel_3__uget_strings this))
# jsig ImageActionScriptOutputJPanel_3__m_getElementAt_1__pI i64 i64 -> i64
fn ImageActionScriptOutputJPanel_3__m_getElementAt_1__pI (this p_i)
    returning i64
    let this = (jI this)
    let p_i = (jI p_i)
    local l_i : i64 = p_i
    return (jr_aget (ImageActionScriptOutputJPanel_3__uget_strings this) (deref l_i))
# jclass ImageActionScriptOutputJPanel_4 extends ActionListener
# jfield ImageActionScriptOutputJPanel_4 jouter
# jouter ImageActionScriptOutputJPanel_4 ImageActionScriptOutputJPanel
# jsig ImageActionScriptOutputJPanel_4__clinit -> i64
fn ImageActionScriptOutputJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig ImageActionScriptOutputJPanel_4__initFields i64 -> i64
fn ImageActionScriptOutputJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageActionScriptOutputJPanel_4__new_1 i64 -> i64
fn ImageActionScriptOutputJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutputJPanel_4) (deref jsize_ImageActionScriptOutputJPanel_4))
    (ImageActionScriptOutputJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutputJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageActionScriptOutputJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageActionScriptOutputJPanel_4__u_capturedImageActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

