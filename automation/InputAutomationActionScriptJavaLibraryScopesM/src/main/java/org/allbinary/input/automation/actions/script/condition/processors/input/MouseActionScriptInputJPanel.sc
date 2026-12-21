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
# jclass MouseActionScriptInputJPanel extends JPanel
# jfield MouseActionScriptInputJPanel logUtil commonStrings mouseActionScriptInputInterface button1JCheckBox button2JCheckBox inputAutomationTypeJComboBox inputTypeJLabel jLabel1 jLabel2 jLabel3 jLabel4 jLabel5 jLabel6 mouseActionJButton mouseActionJDialog mouseDelayJTextField mouseXJTextField mouseYJTextField okJButton titleJLabel
global MouseActionScriptInputJPanel__sinit = 0:i64
# jsig MouseActionScriptInputJPanel__clinit -> i64
fn MouseActionScriptInputJPanel__clinit ()
    returning i64
    if ((deref MouseActionScriptInputJPanel__sinit) != 0:i64)
        return 0:i64
    MouseActionScriptInputJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig MouseActionScriptInputJPanel__initFields i64 -> i64
fn MouseActionScriptInputJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (MouseActionScriptInputJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInputJPanel__init_1 i64 i64 -> i64
fn MouseActionScriptInputJPanel__init_1 (this p_mouseActionScriptInputInterface)
    returning i64
    let this = (jI this)
    let p_mouseActionScriptInputInterface = (jI p_mouseActionScriptInputInterface)
    local l_mouseActionScriptInputInterface : i64 = p_mouseActionScriptInputInterface
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__initFields this)
    (jm_putF_3__hSOS (MouseActionScriptInputJPanel__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (jr_strOf (deref l_mouseActionScriptInputInterface))) this (jgetf_CONSTRUCTOR (MouseActionScriptInputJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_mouseActionScriptInputInterface this (deref l_mouseActionScriptInputInterface))
    local l_defaultComboBoxModel : i64 = (DefaultComboBoxModel__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addElement_1__hS (deref l_defaultComboBoxModel) (TempInputRobotNames__sget_LOW_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addElement_1__hS (deref l_defaultComboBoxModel) (TempInputRobotNames__sget_SYS_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addElement_1__hS (deref l_defaultComboBoxModel) (InputRobot__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox this) (deref l_defaultComboBoxModel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInputJPanel__new_1 i64 -> i64
fn MouseActionScriptInputJPanel__new_1 (p_mouseActionScriptInputInterface)
    returning i64
    let p_mouseActionScriptInputInterface = (jI p_mouseActionScriptInputInterface)
    (MouseActionScriptInputJPanel__clinit)
    local this : i64 = (jnew (deref jcid_MouseActionScriptInputJPanel) (deref jsize_MouseActionScriptInputJPanel))
    (MouseActionScriptInputJPanel__init_1 (deref this) p_mouseActionScriptInputInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseActionScriptInputJPanel__m_set_0 i64 -> i64
fn MouseActionScriptInputJPanel__m_set_0 (this)
    returning i64
    let this = (jI this)
    local l_inputTypeComboBoxModel : i64 = (jm_getModel_0 (MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedItem_1__hS (deref l_inputTypeComboBoxModel) (jm_getName_0 (jm_getInputRobotInterface_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb (((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) & (InputEvent__sget_BUTTON1_MASK)) != 0:i64)))
        (jm_setSelected_1__hZ (MouseActionScriptInputJPanel__uget_button1JCheckBox this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setSelected_1__hZ (MouseActionScriptInputJPanel__uget_button1JCheckBox this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb (((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) & (InputEvent__sget_BUTTON2_MASK)) != 0:i64)))
        (jm_setSelected_1__hZ (MouseActionScriptInputJPanel__uget_button2JCheckBox this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setSelected_1__hZ (MouseActionScriptInputJPanel__uget_button2JCheckBox this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_mouseDelayJTextField this) (jr_strOfLong (jm_getTime_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_mouseXJTextField this) (jr_strOfLong (jgetf_x (jm_getPoint_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_mouseYJTextField this) (jr_strOfLong (jgetf_y (jm_getPoint_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInputJPanel__m_updateInputType_0 i64 -> i64
fn MouseActionScriptInputJPanel__m_updateInputType_0 (this)
    returning i64
    let this = (jI this)
    local l_comboBoxModel : i64 = (jm_getModel_0 (MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_selectedItem : i64 = (jm_getSelectedItem_0 (deref l_comboBoxModel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_selectedItem))))
        (jm_setInputRobotInterface_1__hU (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this) (jm_get_1__hS (InputRobotFactory__s_getInstance_0) (deref l_selectedItem)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MouseActionScriptInputJPanel__m_update_0 i64 -> i64
fn MouseActionScriptInputJPanel__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateInputType_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTime_1__hU (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this) (Integer__s_valueOfString_1 (jm_getText_0 (MouseActionScriptInputJPanel__uget_mouseDelayJTextField this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (MouseActionScriptInputJPanel__uget_logUtil this) (jr_concat (jr_str "Button State: ") (jr_strOfLong (jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)))) this (jr_str "update"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isSelected_0 (MouseActionScriptInputJPanel__uget_button1JCheckBox this)))
        if (jt (jb (((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) & (InputEvent__sget_BUTTON1_MASK)) == 0:i64)))
            (jm_setButtonClicks_1__hU (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this) ((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) | (InputEvent__sget_BUTTON1_MASK)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (MouseActionScriptInputJPanel__uget_logUtil this) (jr_concat (jr_str "Button 1 Selected: ") (jr_strOfLong (jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)))) this (jr_str "update"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb (((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) & (InputEvent__sget_BUTTON1_MASK)) != 0:i64)))
            (jm_setButtonClicks_1__hU (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this) ((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) ^ (InputEvent__sget_BUTTON1_MASK)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (MouseActionScriptInputJPanel__uget_logUtil this) (jr_concat (jr_str "Button 1 Deselected: ") (jr_strOfLong (jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)))) this (jr_str "update"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if (jt (jm_isSelected_0 (MouseActionScriptInputJPanel__uget_button2JCheckBox this)))
        if (jt (jb (((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) & (InputEvent__sget_BUTTON2_MASK)) == 0:i64)))
            (jm_setButtonClicks_1__hU (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this) ((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) | (InputEvent__sget_BUTTON2_MASK)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (MouseActionScriptInputJPanel__uget_logUtil this) (jr_concat (jr_str "Button 2 Selected: ") (jr_strOfLong (jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)))) this (jr_str "update"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb (((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) & (InputEvent__sget_BUTTON2_MASK)) != 0:i64)))
            (jm_setButtonClicks_1__hU (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this) ((jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) ^ (InputEvent__sget_BUTTON2_MASK)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (MouseActionScriptInputJPanel__uget_logUtil this) (jr_concat (jr_str "Button 2 Deselected: ") (jr_strOfLong (jm_getButtonClicks_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)))) this (jr_str "update"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_mouseXString : i64 = (jm_getText_0 (MouseActionScriptInputJPanel__uget_mouseXJTextField this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_mouseXString)))) and (jt (jm_isNumber_1__hS (StringValidationUtil__s_getInstance_0) (deref l_mouseXString))))))
        (jsetf_x (jm_getPoint_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) (Integer__s_parseInt_1__hS (deref l_mouseXString)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_mouseYString : i64 = (jm_getText_0 (MouseActionScriptInputJPanel__uget_mouseYJTextField this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_mouseYString)))) and (jt (jm_isNumber_1__hS (StringValidationUtil__s_getInstance_0) (deref l_mouseYString))))))
        (jsetf_y (jm_getPoint_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this)) (Integer__s_parseInt_1__hS (deref l_mouseYString)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_log_0 (MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInputJPanel__m_getMouseActionJDialog_0 i64 -> i64
fn MouseActionScriptInputJPanel__m_getMouseActionJDialog_0 (this)
    returning i64
    let this = (jI this)
    return (MouseActionScriptInputJPanel__uget_mouseActionJDialog this)
# jsig MouseActionScriptInputJPanel__m_setMouseActionJDialog_1__pO__xJDialog i64 i64 -> i64
fn MouseActionScriptInputJPanel__m_setMouseActionJDialog_1__pO__xJDialog (this p_mouseActionJDialog)
    returning i64
    let this = (jI this)
    let p_mouseActionJDialog = (jI p_mouseActionJDialog)
    local l_mouseActionJDialog : i64 = p_mouseActionJDialog
    (MouseActionScriptInputJPanel__uset_mouseActionJDialog this (deref l_mouseActionJDialog))
    return 0:i64
# jsig MouseActionScriptInputJPanel__m_initComponents_0 i64 -> i64
fn MouseActionScriptInputJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (MouseActionScriptInputJPanel__uset_mouseActionJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_titleJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_okJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_jLabel3 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_button1JCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_button2JCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_jLabel4 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_mouseXJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_jLabel5 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_mouseYJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_inputTypeJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_inputAutomationTypeJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_jLabel6 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_mouseDelayJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_mouseActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (MouseActionScriptInputJPanel__uget_mouseActionJDialog this) (Dimension__new_2 275:i64 185:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_titleJLabel this) (jr_str "Mouse Input Options"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_okJButton this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MouseActionScriptInputJPanel__uget_okJButton this) (MouseActionScriptInputJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_jLabel2 this) (jr_str "Buttons:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_jLabel3 this) (jr_str "Move To:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_button1JCheckBox this) (jgetf_ONE (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBorder_1__hU (MouseActionScriptInputJPanel__uget_button1JCheckBox this) (BorderFactory__s_createEmptyBorder_4__hIIII 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMargin_1__hO__xInsets (MouseActionScriptInputJPanel__uget_button1JCheckBox this) (Insets__new_4 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_button2JCheckBox this) (jgetf_TWO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBorder_1__hU (MouseActionScriptInputJPanel__uget_button2JCheckBox this) (BorderFactory__s_createEmptyBorder_4__hIIII 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMargin_1__hO__xInsets (MouseActionScriptInputJPanel__uget_button2JCheckBox this) (Insets__new_4 0:i64 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MouseActionScriptInputJPanel__uget_button2JCheckBox this) (MouseActionScriptInputJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_jLabel4 this) (jr_str "x:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_mouseXJTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_jLabel5 this) (jr_str "y:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_mouseYJTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_inputTypeJLabel this) (jr_str "Input Type:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_jLabel6 this) (jr_str "Delay:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_mouseDelayJTextField this) (jr_str "100"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mouseActionJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (MouseActionScriptInputJPanel__uget_mouseActionJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (MouseActionScriptInputJPanel__uget_mouseActionJDialog this)) (deref l_mouseActionJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_mouseActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout))) (jm_addGroup_2__hUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_inputTypeJLabel this)) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (jm_addGroup_1__hU (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (MouseActionScriptInputJPanel__uget_jLabel2 this)) 25:i64 25:i64 25:i64)) (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_jLabel3 this)) (MouseActionScriptInputJPanel__uget_jLabel6 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))))) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_addGroup_2__hUU (jm_addGroup_1__hU (jm_addComponent_5__hOUUII (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_mouseDelayJTextField this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 154:i64 (Short__sget_MAX_VALUE)) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (MouseActionScriptInputJPanel__uget_titleJLabel this)) 45:i64 45:i64 45:i64)) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addComponent_4__hOIII__xJComboBox_int_int_short (jm_addPreferredGap_1__hU (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox this) 0:i64 154:i64 (Short__sget_MAX_VALUE))) (jm_addComponent_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJCheckBox (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (MouseActionScriptInputJPanel__uget_button1JCheckBox this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (MouseActionScriptInputJPanel__uget_button2JCheckBox this))) (jm_addComponent_4__hOUII (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (MouseActionScriptInputJPanel__uget_okJButton this))) (jm_addComponent_4__hOUIU (jm_addPreferredGap_3__hUII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (MouseActionScriptInputJPanel__uget_jLabel4 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 5:i64 (Short__sget_MAX_VALUE)) (MouseActionScriptInputJPanel__uget_mouseXJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 59:i64 (GroupLayout__sget_PREFERRED_SIZE)))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (MouseActionScriptInputJPanel__uget_jLabel5 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (MouseActionScriptInputJPanel__uget_mouseYJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 62:i64 (Short__sget_MAX_VALUE)))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_mouseActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUUI (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_mouseActionJDialogLayout)) (MouseActionScriptInputJPanel__uget_titleJLabel this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_inputTypeJLabel this)) (MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addGroup_1__hU (jm_addComponent_4__hOUIU (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_jLabel2 this) (GroupLayout__sget_PREFERRED_SIZE) 15:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jm_addComponent_1__hO__xJCheckBox (jm_addComponent_1__hO__xJCheckBox (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_button1JCheckBox this)) (MouseActionScriptInputJPanel__uget_button2JCheckBox this)))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_jLabel6 this)) (MouseActionScriptInputJPanel__uget_mouseDelayJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_mouseActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_jLabel3 this)) (MouseActionScriptInputJPanel__uget_jLabel4 this)) (MouseActionScriptInputJPanel__uget_jLabel5 this)) (MouseActionScriptInputJPanel__uget_mouseYJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (MouseActionScriptInputJPanel__uget_mouseXJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (MouseActionScriptInputJPanel__uget_okJButton this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel__u_setMinimumSize_1__hO__xDimension this (Dimension__new_2 100:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_mouseActionJButton this) (jr_str "Edit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MouseActionScriptInputJPanel__uget_mouseActionJButton this) (MouseActionScriptInputJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MouseActionScriptInputJPanel__uget_jLabel1 this) (jr_str "Mouse:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (MouseActionScriptInputJPanel__uget_jLabel1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 36:i64 (Short__sget_MAX_VALUE)) (MouseActionScriptInputJPanel__uget_mouseActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (MouseActionScriptInputJPanel__uget_jLabel1 this)) (MouseActionScriptInputJPanel__uget_mouseActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInputJPanel__m_button2JCheckBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MouseActionScriptInputJPanel__m_button2JCheckBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig MouseActionScriptInputJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MouseActionScriptInputJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (jm_getMouseActionJDialog_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (MouseActionScriptInputJPanel__uget_logUtil this) (jgetf_EXCEPTION (MouseActionScriptInputJPanel__uget_commonStrings this)) this (jr_str "okButtonActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInputJPanel__m_mouseActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MouseActionScriptInputJPanel__m_mouseActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ (jm_getMouseActionJDialog_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MouseActionScriptInputJPanel_1 extends ActionListener
# jfield MouseActionScriptInputJPanel_1 jouter
# jouter MouseActionScriptInputJPanel_1 MouseActionScriptInputJPanel
# jsig MouseActionScriptInputJPanel_1__clinit -> i64
fn MouseActionScriptInputJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig MouseActionScriptInputJPanel_1__initFields i64 -> i64
fn MouseActionScriptInputJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MouseActionScriptInputJPanel_1__new_1 i64 -> i64
fn MouseActionScriptInputJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MouseActionScriptInputJPanel_1) (deref jsize_MouseActionScriptInputJPanel_1))
    (MouseActionScriptInputJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseActionScriptInputJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MouseActionScriptInputJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MouseActionScriptInputJPanel_1__u_okJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MouseActionScriptInputJPanel_2 extends ActionListener
# jfield MouseActionScriptInputJPanel_2 jouter
# jouter MouseActionScriptInputJPanel_2 MouseActionScriptInputJPanel
# jsig MouseActionScriptInputJPanel_2__clinit -> i64
fn MouseActionScriptInputJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig MouseActionScriptInputJPanel_2__initFields i64 -> i64
fn MouseActionScriptInputJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MouseActionScriptInputJPanel_2__new_1 i64 -> i64
fn MouseActionScriptInputJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MouseActionScriptInputJPanel_2) (deref jsize_MouseActionScriptInputJPanel_2))
    (MouseActionScriptInputJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseActionScriptInputJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MouseActionScriptInputJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MouseActionScriptInputJPanel_2__u_button2JCheckBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MouseActionScriptInputJPanel_3 extends ActionListener
# jfield MouseActionScriptInputJPanel_3 jouter
# jouter MouseActionScriptInputJPanel_3 MouseActionScriptInputJPanel
# jsig MouseActionScriptInputJPanel_3__clinit -> i64
fn MouseActionScriptInputJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig MouseActionScriptInputJPanel_3__initFields i64 -> i64
fn MouseActionScriptInputJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MouseActionScriptInputJPanel_3__new_1 i64 -> i64
fn MouseActionScriptInputJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MouseActionScriptInputJPanel_3) (deref jsize_MouseActionScriptInputJPanel_3))
    (MouseActionScriptInputJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseActionScriptInputJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MouseActionScriptInputJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MouseActionScriptInputJPanel_3__u_mouseActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

