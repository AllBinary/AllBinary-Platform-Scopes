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
# jclass ColorAtActionScriptConditionJPanel extends JPanel
# jfield ColorAtActionScriptConditionJPanel logUtil commonStrings colorAtActionScriptConditionInterface blueJLabel colorAtActionJButton colorAtActionJDialog colorAtXJTextField colorAtYJTextField colorRangeJLabel greenJLabel jLabel1 locationJLabel maxBlueJTextField maxGreenJTextField maxJLabel maxRedJTextField minBlueJTextField minGreenJTextField minJLabel minRedJTextField okJButton redJLabel titleJLabel xJLabel yJLabel
global ColorAtActionScriptConditionJPanel__sinit = 0:i64
# jsig ColorAtActionScriptConditionJPanel__clinit -> i64
fn ColorAtActionScriptConditionJPanel__clinit ()
    returning i64
    if ((deref ColorAtActionScriptConditionJPanel__sinit) != 0:i64)
        return 0:i64
    ColorAtActionScriptConditionJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__initFields i64 -> i64
fn ColorAtActionScriptConditionJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (ColorAtActionScriptConditionJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__init_1 i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__init_1 (this p_colorAtActionScriptConditionInterface)
    returning i64
    let this = (jI this)
    let p_colorAtActionScriptConditionInterface = (jI p_colorAtActionScriptConditionInterface)
    local l_colorAtActionScriptConditionInterface : i64 = p_colorAtActionScriptConditionInterface
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__initFields this)
    (jm_putF_3__hSOS (ColorAtActionScriptConditionJPanel__uget_logUtil this) (jgetf_START (ColorAtActionScriptConditionJPanel__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ColorAtActionScriptConditionJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_colorAtActionScriptConditionInterface this (deref l_colorAtActionScriptConditionInterface))
    (jm_set_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__new_1 i64 -> i64
fn ColorAtActionScriptConditionJPanel__new_1 (p_colorAtActionScriptConditionInterface)
    returning i64
    let p_colorAtActionScriptConditionInterface = (jI p_colorAtActionScriptConditionInterface)
    (ColorAtActionScriptConditionJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ColorAtActionScriptConditionJPanel) (deref jsize_ColorAtActionScriptConditionJPanel))
    (ColorAtActionScriptConditionJPanel__init_1 (deref this) p_colorAtActionScriptConditionInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAtActionScriptConditionJPanel__m_set_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_set_0 (this)
    returning i64
    let this = (jI this)
    local l_colorRangeInterface : i64 = (jm_getColorRangeInterface_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMinRedJTextField_0 this) (jr_strOfLong (jm_getMinRed_0 (deref l_colorRangeInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMaxRedJTextField_0 this) (jr_strOfLong (jm_getMaxRed_0 (deref l_colorRangeInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMinGreenJTextField_0 this) (jr_strOfLong (jm_getMinGreen_0 (deref l_colorRangeInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMaxGreenJTextField_0 this) (jr_strOfLong (jm_getMaxGreen_0 (deref l_colorRangeInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMinBlueJTextField_0 this) (jr_strOfLong (jm_getMinBlue_0 (deref l_colorRangeInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMaxBlueJTextField_0 this) (jr_strOfLong (jm_getMaxBlue_0 (deref l_colorRangeInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getColorAtXJTextField_0 this) (jr_strOfLong (jgetf_x (jm_getPoint_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getColorAtYJTextField_0 this) (jr_strOfLong (jgetf_y (jm_getPoint_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_update_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_colorRangeInterface : i64 = (jm_getColorRangeInterface_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinRed_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__s_valueOf_1__hU (jm_getText_0 (jm_getMinRedJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxRed_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__s_valueOf_1__hU (jm_getText_0 (jm_getMaxRedJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinGreen_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__s_valueOf_1__hU (jm_getText_0 (jm_getMinGreenJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxGreen_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__s_valueOf_1__hU (jm_getText_0 (jm_getMaxGreenJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinBlue_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__s_valueOf_1__hU (jm_getText_0 (jm_getMinBlueJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxBlue_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__s_valueOf_1__hU (jm_getText_0 (jm_getMaxBlueJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xString : i64 = (jm_getText_0 (jm_getColorAtXJTextField_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_xString)))) and (jt (jm_isNumber_1__hS (StringValidationUtil__s_getInstance_0) (deref l_xString))))))
        (jsetf_x (jm_getPoint_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this)) (Integer__s_parseInt_1__hS (deref l_xString)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_yString : i64 = (jm_getText_0 (jm_getColorAtYJTextField_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_yString)))) and (jt (jm_isNumber_1__hS (StringValidationUtil__s_getInstance_0) (deref l_yString))))))
        (jsetf_y (jm_getPoint_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this)) (Integer__s_parseInt_1__hS (deref l_xString)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_log_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getColorAtXJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getColorAtXJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_colorAtXJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setColorAtXJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setColorAtXJTextField_1__pO__xJTextField (this p_colorAtXJTextField)
    returning i64
    let this = (jI this)
    let p_colorAtXJTextField = (jI p_colorAtXJTextField)
    local l_colorAtXJTextField : i64 = p_colorAtXJTextField
    (ColorAtActionScriptConditionJPanel__uset_colorAtXJTextField this (deref l_colorAtXJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getColorAtYJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getColorAtYJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_colorAtYJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setColorAtYJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setColorAtYJTextField_1__pO__xJTextField (this p_colorAtYJTextField)
    returning i64
    let this = (jI this)
    let p_colorAtYJTextField = (jI p_colorAtYJTextField)
    local l_colorAtYJTextField : i64 = p_colorAtYJTextField
    (ColorAtActionScriptConditionJPanel__uset_colorAtYJTextField this (deref l_colorAtYJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getMaxBlueJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getMaxBlueJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_maxBlueJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setMaxBlueJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setMaxBlueJTextField_1__pO__xJTextField (this p_maxBlueJTextField)
    returning i64
    let this = (jI this)
    let p_maxBlueJTextField = (jI p_maxBlueJTextField)
    local l_maxBlueJTextField : i64 = p_maxBlueJTextField
    (ColorAtActionScriptConditionJPanel__uset_maxBlueJTextField this (deref l_maxBlueJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getMaxGreenJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getMaxGreenJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_maxGreenJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setMaxGreenJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setMaxGreenJTextField_1__pO__xJTextField (this p_maxGreenJTextField)
    returning i64
    let this = (jI this)
    let p_maxGreenJTextField = (jI p_maxGreenJTextField)
    local l_maxGreenJTextField : i64 = p_maxGreenJTextField
    (ColorAtActionScriptConditionJPanel__uset_maxGreenJTextField this (deref l_maxGreenJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getMaxRedJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getMaxRedJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_maxRedJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setMaxRedJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setMaxRedJTextField_1__pO__xJTextField (this p_maxRedJTextField)
    returning i64
    let this = (jI this)
    let p_maxRedJTextField = (jI p_maxRedJTextField)
    local l_maxRedJTextField : i64 = p_maxRedJTextField
    (ColorAtActionScriptConditionJPanel__uset_maxRedJTextField this (deref l_maxRedJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getMinBlueJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getMinBlueJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_minBlueJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setMinBlueJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setMinBlueJTextField_1__pO__xJTextField (this p_minBlueJTextField)
    returning i64
    let this = (jI this)
    let p_minBlueJTextField = (jI p_minBlueJTextField)
    local l_minBlueJTextField : i64 = p_minBlueJTextField
    (ColorAtActionScriptConditionJPanel__uset_minBlueJTextField this (deref l_minBlueJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getMinGreenJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getMinGreenJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_minGreenJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setMinGreenJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setMinGreenJTextField_1__pO__xJTextField (this p_minGreenJTextField)
    returning i64
    let this = (jI this)
    let p_minGreenJTextField = (jI p_minGreenJTextField)
    local l_minGreenJTextField : i64 = p_minGreenJTextField
    (ColorAtActionScriptConditionJPanel__uset_minGreenJTextField this (deref l_minGreenJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getMinRedJTextField_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getMinRedJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_minRedJTextField this)
# jsig ColorAtActionScriptConditionJPanel__m_setMinRedJTextField_1__pO__xJTextField i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setMinRedJTextField_1__pO__xJTextField (this p_minRedJTextField)
    returning i64
    let this = (jI this)
    let p_minRedJTextField = (jI p_minRedJTextField)
    local l_minRedJTextField : i64 = p_minRedJTextField
    (ColorAtActionScriptConditionJPanel__uset_minRedJTextField this (deref l_minRedJTextField))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getYJLabel_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getYJLabel_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_yJLabel this)
# jsig ColorAtActionScriptConditionJPanel__m_setYJLabel_1__pO__xJLabel i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setYJLabel_1__pO__xJLabel (this p_yJLabel)
    returning i64
    let this = (jI this)
    let p_yJLabel = (jI p_yJLabel)
    local l_yJLabel : i64 = p_yJLabel
    (ColorAtActionScriptConditionJPanel__uset_yJLabel this (deref l_yJLabel))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_getColorAtActionJDialog_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_getColorAtActionJDialog_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog this)
# jsig ColorAtActionScriptConditionJPanel__m_setColorAtActionJDialog_1__pO__xJDialog i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_setColorAtActionJDialog_1__pO__xJDialog (this p_colorAtActionJDialog)
    returning i64
    let this = (jI this)
    let p_colorAtActionJDialog = (jI p_colorAtActionJDialog)
    local l_colorAtActionJDialog : i64 = p_colorAtActionJDialog
    (ColorAtActionScriptConditionJPanel__uset_colorAtActionJDialog this (deref l_colorAtActionJDialog))
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_initComponents_0 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ColorAtActionScriptConditionJPanel__uset_colorAtActionJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_titleJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_locationJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_colorAtXJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_xJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_yJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_colorAtYJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_colorRangeJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_redJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_minJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_maxJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_greenJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_blueJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_minRedJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_maxRedJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_maxGreenJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_minBlueJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_maxBlueJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_okJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_minGreenJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_colorAtActionJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog this) (Dimension__new_2 350:i64 250:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_titleJLabel this) (jr_str "              Color At Action Options            "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_locationJLabel this) (jr_str "Location:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_xJLabel this) (jr_str "X:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_yJLabel this) (jr_str "Y:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_colorRangeJLabel this) (jr_str "Color Range"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_redJLabel this) (jr_str "Red:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_minJLabel this) (jr_str "Minimum"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_maxJLabel this) (jr_str "Maximum"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_greenJLabel this) (jr_str "Green:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_blueJLabel this) (jr_str "Blue:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_okJButton this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ColorAtActionScriptConditionJPanel__uget_okJButton this) (ColorAtActionScriptConditionJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorAtActionJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog this)) (deref l_colorAtActionJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_colorAtActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout))) (jm_addGroup_2__hUU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) (jm_addGroup_1__hU (jm_addComponent_1__hO__xJButton (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_okJButton this)) (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) (jm_addGroup_2__hUU (jm_addGroup_1__hU (jm_createParallelGroup_2__hUZ (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment)) 0:i64) (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_blueJLabel this)) (ColorAtActionScriptConditionJPanel__uget_greenJLabel this)) (ColorAtActionScriptConditionJPanel__uget_redJLabel this)) (ColorAtActionScriptConditionJPanel__uget_colorRangeJLabel this))) 29:i64 29:i64 29:i64)) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_3__hUUI (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) (ColorAtActionScriptConditionJPanel__uget_locationJLabel this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_xJLabel this)) 18:i64 18:i64 18:i64))) (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_addComponent_5__hOUUUI (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_minBlueJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 40:i64 (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_minGreenJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 40:i64 (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_minJLabel this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_minRedJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 40:i64 (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_colorAtXJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 40:i64 (Short__sget_MAX_VALUE))) 16:i64 16:i64 16:i64))) 6:i64 6:i64 6:i64) (ColorAtActionScriptConditionJPanel__uget_yJLabel this)) 24:i64 24:i64 24:i64) (jm_addComponent_5__hOUUII (jm_addGroup_2__hUU (jm_addComponent_5__hOUUUI (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_maxJLabel this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (jgetf_LEADING (GroupLayout__sget_Alignment)) (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) 1:i64 1:i64 1:i64) (jm_addComponent_5__hOUUIU (jm_addComponent_5__hOUUII (jm_addComponent_2__hOU (jm_createParallelGroup_2__hUZ (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment)) 0:i64) (ColorAtActionScriptConditionJPanel__uget_maxBlueJTextField this) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_maxRedJTextField this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 43:i64 (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_maxGreenJTextField this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_PREFERRED_SIZE) 43:i64 (GroupLayout__sget_PREFERRED_SIZE)))) (ColorAtActionScriptConditionJPanel__uget_colorAtYJTextField this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 44:i64 (Short__sget_MAX_VALUE))) 22:i64 22:i64 22:i64)) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) (ColorAtActionScriptConditionJPanel__uget_titleJLabel this)) 33:i64 33:i64 33:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_colorAtActionJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout))) (ColorAtActionScriptConditionJPanel__uget_titleJLabel this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUII (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) 15:i64 15:i64 15:i64) (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_xJLabel this)) (ColorAtActionScriptConditionJPanel__uget_locationJLabel this)) (ColorAtActionScriptConditionJPanel__uget_colorAtXJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ColorAtActionScriptConditionJPanel__uget_yJLabel this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_minJLabel this)) (ColorAtActionScriptConditionJPanel__uget_colorRangeJLabel this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_minRedJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ColorAtActionScriptConditionJPanel__uget_redJLabel this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_greenJLabel this)) (ColorAtActionScriptConditionJPanel__uget_minGreenJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_colorAtActionJDialogLayout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_blueJLabel this)) (ColorAtActionScriptConditionJPanel__uget_minBlueJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 17:i64 (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_okJButton this))) (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_colorAtActionJDialogLayout)) 14:i64 14:i64 14:i64) (ColorAtActionScriptConditionJPanel__uget_colorAtYJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ColorAtActionScriptConditionJPanel__uget_maxJLabel this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ColorAtActionScriptConditionJPanel__uget_maxRedJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ColorAtActionScriptConditionJPanel__uget_maxGreenJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ColorAtActionScriptConditionJPanel__uget_maxBlueJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel__u_setPreferredSize_1__hO__xDimension this (Dimension__new_2 100:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton this) (jr_str "Edit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton this) (ColorAtActionScriptConditionJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ColorAtActionScriptConditionJPanel__uget_jLabel1 this) (jr_str "Color At:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_3__hUII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (ColorAtActionScriptConditionJPanel__uget_jLabel1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 15:i64 (Short__sget_MAX_VALUE)) (ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ColorAtActionScriptConditionJPanel__uget_jLabel1 this)) (ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVisible_1__hZ (jm_getColorAtActionJDialog_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel__m_colorAtActionJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel__m_colorAtActionJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ (jm_getColorAtActionJDialog_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ColorAtActionScriptConditionJPanel_1 extends ActionListener
# jfield ColorAtActionScriptConditionJPanel_1 jouter
# jouter ColorAtActionScriptConditionJPanel_1 ColorAtActionScriptConditionJPanel
# jsig ColorAtActionScriptConditionJPanel_1__clinit -> i64
fn ColorAtActionScriptConditionJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel_1__initFields i64 -> i64
fn ColorAtActionScriptConditionJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel_1__new_1 i64 -> i64
fn ColorAtActionScriptConditionJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ColorAtActionScriptConditionJPanel_1) (deref jsize_ColorAtActionScriptConditionJPanel_1))
    (ColorAtActionScriptConditionJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAtActionScriptConditionJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ColorAtActionScriptConditionJPanel_1__u_okJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ColorAtActionScriptConditionJPanel_2 extends ActionListener
# jfield ColorAtActionScriptConditionJPanel_2 jouter
# jouter ColorAtActionScriptConditionJPanel_2 ColorAtActionScriptConditionJPanel
# jsig ColorAtActionScriptConditionJPanel_2__clinit -> i64
fn ColorAtActionScriptConditionJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel_2__initFields i64 -> i64
fn ColorAtActionScriptConditionJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorAtActionScriptConditionJPanel_2__new_1 i64 -> i64
fn ColorAtActionScriptConditionJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ColorAtActionScriptConditionJPanel_2) (deref jsize_ColorAtActionScriptConditionJPanel_2))
    (ColorAtActionScriptConditionJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptConditionJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAtActionScriptConditionJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ColorAtActionScriptConditionJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ColorAtActionScriptConditionJPanel_2__u_colorAtActionJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

