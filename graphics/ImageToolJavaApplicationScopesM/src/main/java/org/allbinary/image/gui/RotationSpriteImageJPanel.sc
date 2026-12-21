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
# jpackage org.allbinary.image.gui
# jclass RotationSpriteImageJPanel extends JPanel implements ImageProcessorInputCompositeInterface
# jfield RotationSpriteImageJPanel logUtil commonStrings imageStrings imageProcessorInput result generateJButton jLabel1 jLabel2 jLabel3 jPanel1 jPanel2 jPanel3 totalAngleJComboBox totalFramesJComboBox writeOverOriginalJCheckBox
global RotationSpriteImageJPanel__sinit = 0:i64
# jsig RotationSpriteImageJPanel__clinit -> i64
fn RotationSpriteImageJPanel__clinit ()
    returning i64
    if ((deref RotationSpriteImageJPanel__sinit) != 0:i64)
        return 0:i64
    RotationSpriteImageJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig RotationSpriteImageJPanel__initFields i64 -> i64
fn RotationSpriteImageJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (RotationSpriteImageJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_imageStrings this (ImageStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationSpriteImageJPanel__init_1 i64 i64 -> i64
fn RotationSpriteImageJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig RotationSpriteImageJPanel__new_1 i64 -> i64
fn RotationSpriteImageJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (RotationSpriteImageJPanel__clinit)
    local this : i64 = (jnew (deref jcid_RotationSpriteImageJPanel) (deref jsize_RotationSpriteImageJPanel))
    (RotationSpriteImageJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationSpriteImageJPanel__m_process_0 i64 -> i64
fn RotationSpriteImageJPanel__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (RotationSpriteImageJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationSpriteImageJPanel__m_initComponents_0 i64 -> i64
fn RotationSpriteImageJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (RotationSpriteImageJPanel__uset_jPanel1 this (RotationSpriteImageJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_jPanel2 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_totalFramesJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_generateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_totalAngleJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_jLabel3 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_writeOverOriginalJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_jPanel3 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel1Layout : i64 = (GroupLayout__new_1 (RotationSpriteImageJPanel__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotationSpriteImageJPanel__uget_jPanel1 this) (deref l_jPanel1Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel1Layout) (jm_add_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) 0:i64 436:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel1Layout) (jm_add_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) 0:i64 227:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (RotationSpriteImageJPanel__uget_totalFramesJComboBox this) (DefaultComboBoxModel__new_1 (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 (jgetf_FOUR (CommonPhoneStrings__s_getInstance_0))) (jr_aput ja1 1:i64 (jgetf_NINE (CommonPhoneStrings__s_getInstance_0))) (jr_aput ja1 2:i64 (jr_str "18")) (jr_aput ja1 3:i64 (jr_str "20")) (jr_aput ja1 4:i64 (jr_str "36")) ja1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationSpriteImageJPanel__uget_jLabel1 this) (jr_str "Total Frames:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationSpriteImageJPanel__uget_generateJButton this) (jr_str "Generate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (RotationSpriteImageJPanel__uget_generateJButton this) (RotationSpriteImageJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (RotationSpriteImageJPanel__uget_totalAngleJComboBox this) (DefaultComboBoxModel__new_1 (do (let ja2 = (jr_newArray 2:i64)) (jr_aput ja2 0:i64 (jr_str "360")) (jr_aput ja2 1:i64 (jr_str "90")) ja2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (RotationSpriteImageJPanel__uget_totalAngleJComboBox this) (RotationSpriteImageJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationSpriteImageJPanel__uget_jLabel3 this) (jr_str "Total Angle:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationSpriteImageJPanel__uget_writeOverOriginalJCheckBox this) (jr_str "Write Over Original"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel2Layout : i64 = (GroupLayout__new_1 (RotationSpriteImageJPanel__uget_jPanel2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotationSpriteImageJPanel__uget_jPanel2 this) (deref l_jPanel2Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel2Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_2__hUI (jm_add_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_add_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_addPreferredGap_1__hU (jm_add_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_addPreferredGap_1__hU (jm_add_1__hO__xJLabel (jm_add_3__hIII (jm_createSequentialGroup_0 (deref l_jPanel2Layout)) 8:i64 8:i64 8:i64) (RotationSpriteImageJPanel__uget_jLabel1 this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_totalFramesJComboBox this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_jLabel3 this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_totalAngleJComboBox this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_writeOverOriginalJCheckBox this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_generateJButton this)) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel2Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hO__xJCheckBox (jm_add_1__hO__xJLabel (jm_add_4__hOUUU (jm_add_1__hO__xJButton (jm_add_4__hOUUU (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_jPanel2Layout) (jgetf_BASELINE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_jLabel1 this)) (RotationSpriteImageJPanel__uget_totalFramesJComboBox this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_generateJButton this)) (RotationSpriteImageJPanel__uget_totalAngleJComboBox this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_jLabel3 this)) (RotationSpriteImageJPanel__uget_writeOverOriginalJCheckBox this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationSpriteImageJPanel__uget_jLabel2 this) (jr_str "Results:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel3Layout : i64 = (GroupLayout__new_1 (RotationSpriteImageJPanel__uget_jPanel3 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotationSpriteImageJPanel__uget_jPanel3 this) (deref l_jPanel3Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel3Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel3Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_2__hII (jm_add_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_jPanel3Layout)) (RotationSpriteImageJPanel__uget_jLabel2 this)) 377:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel3Layout) (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_jPanel3Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_jLabel2 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_add_4__hOUUI (jm_add_1__hU (jm_add_5__hUOUUI (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (RotationSpriteImageJPanel__uget_jPanel2 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)) (jm_addContainerGap_0 (jm_add_4__hOUUI (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (RotationSpriteImageJPanel__uget_jPanel3 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)))) (RotationSpriteImageJPanel__uget_jPanel1 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_add_4__hOUUI (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_createSequentialGroup_0 (deref l_layout)) (RotationSpriteImageJPanel__uget_jPanel2 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_UNRELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_jPanel3 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationSpriteImageJPanel__uget_jPanel1 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationSpriteImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationSpriteImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationSpriteImageJPanel__m_totalAngleJComboBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationSpriteImageJPanel__m_totalAngleJComboBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig RotationSpriteImageJPanel__m_getImageProcessorInput_0 i64 -> i64
fn RotationSpriteImageJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (RotationSpriteImageJPanel__uget_imageProcessorInput this)
# jsig RotationSpriteImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn RotationSpriteImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (RotationSpriteImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jclass RotationSpriteImageJPanel_1 extends Thread
# jfield RotationSpriteImageJPanel_1 jouter
# jouter RotationSpriteImageJPanel_1 RotationSpriteImageJPanel
# jsig RotationSpriteImageJPanel_1__clinit -> i64
fn RotationSpriteImageJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig RotationSpriteImageJPanel_1__initFields i64 -> i64
fn RotationSpriteImageJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationSpriteImageJPanel_1__new_1 i64 -> i64
fn RotationSpriteImageJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationSpriteImageJPanel_1) (deref jsize_RotationSpriteImageJPanel_1))
    (RotationSpriteImageJPanel_1__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationSpriteImageJPanel_1__m_run_0 i64 -> i64
fn RotationSpriteImageJPanel_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_generatedBufferedImageArray : i64 = 0:i64
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 (RotationSpriteImageJPanel_1__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N71768 : bool = true
        loop ()
            if (not (deref jfirst_N71768))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71768 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
                break;
            local l_totalFrames : i64 = (Integer__s_valueOf_1__hO__xString (jm_getSelectedItem_0 (RotationSpriteImageJPanel_1__uget_totalFramesJComboBox this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_totalAngle : i64 = (Integer__s_valueOf_1__hO__xString (jm_getSelectedItem_0 (RotationSpriteImageJPanel_1__uget_totalAngleJComboBox this)))
            if ((deref jexc) != 0:i64)
                break;
            l_generatedBufferedImageArray = (jm_getRotatedImages_3__hOOO (ImageJ2SERotationUtil__s_getInstance_0) (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_totalFrames) (deref l_totalAngle))
            if ((deref jexc) != 0:i64)
                break;
            (RotationSpriteImageJPanel_1__uset_result this (jm_createSpriteImage_1__hA__xBufferedImageA (ImageJ2SERotationUtil__s_getInstance_0) (deref l_generatedBufferedImageArray)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_repaint_0 (jm_getParent_0 (RotationSpriteImageJPanel_1__uget_jouter this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_file : i64 = (jr_aget (jm_getFiles_0 (deref l_imageProcessorInput)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_isSelected_0 (RotationSpriteImageJPanel_1__uget_writeOverOriginalJCheckBox this))))
                local l_filePath : i64 = (jm_getAbsolutePath_0 (deref l_file))
                if ((deref jexc) != 0:i64)
                    break;
                local l_extensionIndex : i64 = (jm_indexOf_1__hS (deref l_filePath) (jgetf_PNG_EXTENSION (RotationSpriteImageJPanel_1__uget_imageStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                l_filePath = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_extensionIndex))) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (jr_str "sprite")) (jgetf_PNG_EXTENSION (RotationSpriteImageJPanel_1__uget_imageStrings this))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (deref l_logUtil) (jr_concat (jr_str "New File Path: ") (deref l_filePath)) this (jgetf_RUN (RotationSpriteImageJPanel_1__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                l_file = (File__new_1 (deref l_filePath))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_isWritten : i64 = (ImageIO__s_write_3__hOSO__xRenderedImage_String_File (RotationSpriteImageJPanel_1__uget_result this) (jgetf_PNG (RotationSpriteImageJPanel_1__uget_imageStrings this)) (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (deref l_logUtil) (jr_concat (jr_concat (jr_concat (jr_str "File: ") (jr_strOf (deref l_file))) (jr_str " Wrote: ")) (jr_strOfBool (deref l_isWritten))) this (jgetf_RUN (RotationSpriteImageJPanel_1__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (RotationSpriteImageJPanel_1__uget_commonStrings this)) this (jgetf_RUN (RotationSpriteImageJPanel_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotationSpriteImageJPanel_2 extends JPanel
# jfield RotationSpriteImageJPanel_2 jouter
# jouter RotationSpriteImageJPanel_2 RotationSpriteImageJPanel
# jsig RotationSpriteImageJPanel_2__clinit -> i64
fn RotationSpriteImageJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig RotationSpriteImageJPanel_2__initFields i64 -> i64
fn RotationSpriteImageJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationSpriteImageJPanel_2__new_1 i64 -> i64
fn RotationSpriteImageJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationSpriteImageJPanel_2) (deref jsize_RotationSpriteImageJPanel_2))
    (RotationSpriteImageJPanel_2__uset_jouter (deref this) p_jouter)
    (JPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationSpriteImageJPanel_2__m_paint_1__pO__xGraphics i64 i64 -> i64
fn RotationSpriteImageJPanel_2__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jb ((RotationSpriteImageJPanel_2__uget_result this) != 0:i64)))
        (jm_drawImage_6__hUIIUUN (deref l_graphics) (RotationSpriteImageJPanel_2__uget_result this) 0:i64 0:i64 (jm_getWidth_1__hN (RotationSpriteImageJPanel_2__uget_result this) 0:i64) (jm_getHeight_1__hN (RotationSpriteImageJPanel_2__uget_result this) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass RotationSpriteImageJPanel_3 extends ActionListener
# jfield RotationSpriteImageJPanel_3 jouter
# jouter RotationSpriteImageJPanel_3 RotationSpriteImageJPanel
# jsig RotationSpriteImageJPanel_3__clinit -> i64
fn RotationSpriteImageJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig RotationSpriteImageJPanel_3__initFields i64 -> i64
fn RotationSpriteImageJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationSpriteImageJPanel_3__new_1 i64 -> i64
fn RotationSpriteImageJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationSpriteImageJPanel_3) (deref jsize_RotationSpriteImageJPanel_3))
    (RotationSpriteImageJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationSpriteImageJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationSpriteImageJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (RotationSpriteImageJPanel_3__u_generateJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotationSpriteImageJPanel_4 extends ActionListener
# jfield RotationSpriteImageJPanel_4 jouter
# jouter RotationSpriteImageJPanel_4 RotationSpriteImageJPanel
# jsig RotationSpriteImageJPanel_4__clinit -> i64
fn RotationSpriteImageJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig RotationSpriteImageJPanel_4__initFields i64 -> i64
fn RotationSpriteImageJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationSpriteImageJPanel_4__new_1 i64 -> i64
fn RotationSpriteImageJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationSpriteImageJPanel_4) (deref jsize_RotationSpriteImageJPanel_4))
    (RotationSpriteImageJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationSpriteImageJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationSpriteImageJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationSpriteImageJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (RotationSpriteImageJPanel_4__u_totalAngleJComboBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

