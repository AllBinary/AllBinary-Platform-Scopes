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
# jclass RotationImageJPanel extends JPanel implements ImageProcessedVisitor
# jfield RotationImageJPanel logUtil commonStrings imageStrings imageProcessorInput result generateJButton jLabel1 jLabel2 jLabel3 jPanel1 jPanel2 jPanel3 totalAngleJComboBox writeOverOriginalJCheckBox
global RotationImageJPanel__sinit = 0:i64
# jsig RotationImageJPanel__clinit -> i64
fn RotationImageJPanel__clinit ()
    returning i64
    if ((deref RotationImageJPanel__sinit) != 0:i64)
        return 0:i64
    RotationImageJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig RotationImageJPanel__initFields i64 -> i64
fn RotationImageJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (RotationImageJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_imageStrings this (ImageStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationImageJPanel__init_1 i64 i64 -> i64
fn RotationImageJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig RotationImageJPanel__new_1 i64 -> i64
fn RotationImageJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (RotationImageJPanel__clinit)
    local this : i64 = (jnew (deref jcid_RotationImageJPanel) (deref jsize_RotationImageJPanel))
    (RotationImageJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationImageJPanel__m_process_0 i64 -> i64
fn RotationImageJPanel__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (RotationImageJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationImageJPanel__m_initComponents_0 i64 -> i64
fn RotationImageJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (RotationImageJPanel__uset_jPanel1 this (RotationImageJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_jPanel2 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_generateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_totalAngleJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_jLabel3 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_writeOverOriginalJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_jPanel3 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel1Layout : i64 = (GroupLayout__new_1 (RotationImageJPanel__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotationImageJPanel__uget_jPanel1 this) (deref l_jPanel1Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel1Layout) (jm_add_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) 0:i64 436:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel1Layout) (jm_add_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) 0:i64 227:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationImageJPanel__uget_generateJButton this) (jr_str "Generate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (RotationImageJPanel__uget_generateJButton this) (RotationImageJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (RotationImageJPanel__uget_totalAngleJComboBox this) (DefaultComboBoxModel__new_1 (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (jgetf_UP (RotationImageJPanel__uget_commonStrings this))) (jr_aput ja1 1:i64 (jgetf_DOWN (RotationImageJPanel__uget_commonStrings this))) (jr_aput ja1 2:i64 (jr_str "-90")) (jr_aput ja1 3:i64 (jr_str "90")) ja1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (RotationImageJPanel__uget_totalAngleJComboBox this) (RotationImageJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationImageJPanel__uget_jLabel3 this) (jr_str "Total Angle:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationImageJPanel__uget_writeOverOriginalJCheckBox this) (jr_str "Write Over Original"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel2Layout : i64 = (GroupLayout__new_1 (RotationImageJPanel__uget_jPanel2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotationImageJPanel__uget_jPanel2 this) (deref l_jPanel2Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel2Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_2__hUI (jm_add_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_add_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_addPreferredGap_1__hU (jm_add_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_add_1__hO__xJLabel (jm_add_3__hIII (jm_createSequentialGroup_0 (deref l_jPanel2Layout)) 8:i64 8:i64 8:i64) (RotationImageJPanel__uget_jLabel1 this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_jLabel3 this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_totalAngleJComboBox this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_writeOverOriginalJCheckBox this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_generateJButton this)) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel2Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hO__xJCheckBox (jm_add_1__hO__xJLabel (jm_add_4__hOUUU (jm_add_1__hO__xJButton (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_jPanel2Layout) (jgetf_BASELINE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_jLabel1 this)) (RotationImageJPanel__uget_generateJButton this)) (RotationImageJPanel__uget_totalAngleJComboBox this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_jLabel3 this)) (RotationImageJPanel__uget_writeOverOriginalJCheckBox this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotationImageJPanel__uget_jLabel2 this) (jr_str "Results:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel3Layout : i64 = (GroupLayout__new_1 (RotationImageJPanel__uget_jPanel3 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotationImageJPanel__uget_jPanel3 this) (deref l_jPanel3Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel3Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel3Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_2__hII (jm_add_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_jPanel3Layout)) (RotationImageJPanel__uget_jLabel2 this)) 377:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel3Layout) (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_jPanel3Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_jLabel2 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_add_4__hOUUI (jm_add_1__hU (jm_add_5__hUOUUI (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (RotationImageJPanel__uget_jPanel2 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)) (jm_addContainerGap_0 (jm_add_4__hOUUI (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (RotationImageJPanel__uget_jPanel3 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)))) (RotationImageJPanel__uget_jPanel1 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_add_4__hOUUI (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_createSequentialGroup_0 (deref l_layout)) (RotationImageJPanel__uget_jPanel2 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_UNRELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_jPanel3 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (RotationImageJPanel__uget_jPanel1 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationImageJPanel__m_totalAngleJComboBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationImageJPanel__m_totalAngleJComboBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig RotationImageJPanel__m_getImageProcessorInput_0 i64 -> i64
fn RotationImageJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (RotationImageJPanel__uget_imageProcessorInput this)
# jsig RotationImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn RotationImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (RotationImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig RotationImageJPanel__m_visit_3__pOSI__xBufferedImage_String_int i64 i64 i64 i64 -> i64
fn RotationImageJPanel__m_visit_3__pOSI__xBufferedImage_String_int (this p_generatedBufferedImage p_name p_index)
    returning i64
    let this = (jI this)
    let p_generatedBufferedImage = (jI p_generatedBufferedImage)
    let p_name = (jI p_name)
    let p_index = (jI p_index)
    local l_generatedBufferedImage : i64 = p_generatedBufferedImage
    local l_name : i64 = p_name
    local l_index : i64 = p_index
    (RotationImageJPanel__uset_result this (deref l_generatedBufferedImage))
    (jm_repaint_0 (jm_getParent_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (jr_aget (jm_getFiles_0 (RotationImageJPanel__uget_imageProcessorInput this)) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isSelected_0 (RotationImageJPanel__uget_writeOverOriginalJCheckBox this))))
        local l_filePath : i64 = (jm_getAbsolutePath_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_extensionIndex : i64 = (jm_indexOf_1__hS (deref l_filePath) (jgetf_PNG_EXTENSION (RotationImageJPanel__uget_imageStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_filePath = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_extensionIndex))) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (deref l_name)) (jgetf_PNG_EXTENSION (RotationImageJPanel__uget_imageStrings this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_file = (File__new_1 (deref l_filePath))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_isWritten : i64 = (ImageIO__s_write_3__hOSO__xRenderedImage_String_File (RotationImageJPanel__uget_result this) (jgetf_PNG (RotationImageJPanel__uget_imageStrings this)) (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RotationImageJPanel__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "File: ") (jr_strOf (deref l_file))) (jr_str " Wrote: ")) (jr_strOfBool (deref l_isWritten))) this (jgetf_RUN (RotationImageJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotationImageJPanel_1 extends Thread
# jfield RotationImageJPanel_1 jouter
# jouter RotationImageJPanel_1 RotationImageJPanel
# jsig RotationImageJPanel_1__clinit -> i64
fn RotationImageJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig RotationImageJPanel_1__initFields i64 -> i64
fn RotationImageJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationImageJPanel_1__new_1 i64 -> i64
fn RotationImageJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationImageJPanel_1) (deref jsize_RotationImageJPanel_1))
    (RotationImageJPanel_1__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationImageJPanel_1__m_run_0 i64 -> i64
fn RotationImageJPanel_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_angleAsString : i64 = (jm_getSelectedItem_0 (RotationImageJPanel_1__uget_totalAngleJComboBox this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_3__hUSO (ImageArrayRotationUtil__s_getInstance_0) (jm_getImageProcessorInput_0 (RotationImageJPanel_1__uget_jouter this)) (deref l_angleAsString) (RotationImageJPanel_1__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (RotationImageJPanel_1__uget_commonStrings this)) this (jgetf_RUN (RotationImageJPanel_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotationImageJPanel_2 extends JPanel
# jfield RotationImageJPanel_2 jouter
# jouter RotationImageJPanel_2 RotationImageJPanel
# jsig RotationImageJPanel_2__clinit -> i64
fn RotationImageJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig RotationImageJPanel_2__initFields i64 -> i64
fn RotationImageJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationImageJPanel_2__new_1 i64 -> i64
fn RotationImageJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationImageJPanel_2) (deref jsize_RotationImageJPanel_2))
    (RotationImageJPanel_2__uset_jouter (deref this) p_jouter)
    (JPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationImageJPanel_2__m_paint_1__pO__xGraphics i64 i64 -> i64
fn RotationImageJPanel_2__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jb ((RotationImageJPanel_2__uget_result this) != 0:i64)))
        (jm_drawImage_6__hUIIUUN (deref l_graphics) (RotationImageJPanel_2__uget_result this) 0:i64 0:i64 (jm_getWidth_1__hN (RotationImageJPanel_2__uget_result this) 0:i64) (jm_getHeight_1__hN (RotationImageJPanel_2__uget_result this) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass RotationImageJPanel_3 extends ActionListener
# jfield RotationImageJPanel_3 jouter
# jouter RotationImageJPanel_3 RotationImageJPanel
# jsig RotationImageJPanel_3__clinit -> i64
fn RotationImageJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig RotationImageJPanel_3__initFields i64 -> i64
fn RotationImageJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationImageJPanel_3__new_1 i64 -> i64
fn RotationImageJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationImageJPanel_3) (deref jsize_RotationImageJPanel_3))
    (RotationImageJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationImageJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationImageJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (RotationImageJPanel_3__u_generateJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotationImageJPanel_4 extends ActionListener
# jfield RotationImageJPanel_4 jouter
# jouter RotationImageJPanel_4 RotationImageJPanel
# jsig RotationImageJPanel_4__clinit -> i64
fn RotationImageJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig RotationImageJPanel_4__initFields i64 -> i64
fn RotationImageJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationImageJPanel_4__new_1 i64 -> i64
fn RotationImageJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotationImageJPanel_4) (deref jsize_RotationImageJPanel_4))
    (RotationImageJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationImageJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationImageJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotationImageJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (RotationImageJPanel_4__u_totalAngleJComboBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

