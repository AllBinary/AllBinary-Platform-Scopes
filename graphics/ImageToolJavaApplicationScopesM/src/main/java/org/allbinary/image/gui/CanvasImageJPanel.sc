#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass CanvasImageJPanel extends JPanel implements ImageProcessedVisitor
# jfield CanvasImageJPanel logUtil commonStrings commonSeps imageStrings imageProcessorInput result generateJButton heightReductionTextField heightReductionTextField1 jLabel4 jLabel5 jLabel6 jLabel7 jLabel8 jPanel1 jPanel2 widthReductionTextField widthReductionTextField1 writeOverOriginalJCheckBox
global CanvasImageJPanel__sinit = 0:i64
# jsig CanvasImageJPanel__clinit -> i64
fn CanvasImageJPanel__clinit ()
    returning i64
    if ((deref CanvasImageJPanel__sinit) != 0:i64)
        return 0:i64
    CanvasImageJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig CanvasImageJPanel__initFields i64 -> i64
fn CanvasImageJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (CanvasImageJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_imageStrings this (ImageStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasImageJPanel__init_1 i64 i64 -> i64
fn CanvasImageJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__initFields this)
    (CanvasImageJPanel__u_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig CanvasImageJPanel__new_1 i64 -> i64
fn CanvasImageJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (CanvasImageJPanel__clinit)
    local this : i64 = (jnew (deref jcid_CanvasImageJPanel) (deref jsize_CanvasImageJPanel))
    (CanvasImageJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasImageJPanel__m_process_0 i64 -> i64
fn CanvasImageJPanel__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (CanvasImageJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasImageJPanel__m_initComponents_0 i64 -> i64
fn CanvasImageJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (CanvasImageJPanel__uset_writeOverOriginalJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_jPanel1 this (CanvasImageJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_generateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_jLabel4 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_jPanel2 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_jLabel5 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_widthReductionTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_jLabel6 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_heightReductionTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_widthReductionTextField1 this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_jLabel7 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_jLabel8 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_heightReductionTextField1 this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelected_1__hZ (CanvasImageJPanel__uget_writeOverOriginalJCheckBox this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_writeOverOriginalJCheckBox this) (jr_str "Write Over Original"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (CanvasImageJPanel__uget_writeOverOriginalJCheckBox this) (CanvasImageJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel1Layout : i64 = (GroupLayout__new_1 (CanvasImageJPanel__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (CanvasImageJPanel__uget_jPanel1 this) (deref l_jPanel1Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel1Layout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 0:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel1Layout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 196:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_generateJButton this) (jr_str "Generate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (CanvasImageJPanel__uget_generateJButton this) (CanvasImageJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_jLabel4 this) (jr_str "Results:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_jLabel5 this) (jr_str "Right:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_widthReductionTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (CanvasImageJPanel__uget_widthReductionTextField this) (CanvasImageJPanel_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_jLabel6 this) (jr_str "Bottom"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_heightReductionTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_widthReductionTextField1 this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (CanvasImageJPanel__uget_widthReductionTextField1 this) (CanvasImageJPanel_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_jLabel7 this) (jr_str "Top"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_jLabel8 this) (jr_str "Left:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CanvasImageJPanel__uget_heightReductionTextField1 this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel2Layout : i64 = (GroupLayout__new_1 (CanvasImageJPanel__uget_jPanel2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (CanvasImageJPanel__uget_jPanel2 this) (deref l_jPanel2Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel2Layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_jPanel2Layout))) (CanvasImageJPanel__uget_jLabel8 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_widthReductionTextField1 this) (GroupLayout__sget_PREFERRED_SIZE) 41:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_jLabel5 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_widthReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) 41:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_jLabel7 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_heightReductionTextField1 this) (GroupLayout__sget_PREFERRED_SIZE) 46:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_jLabel6 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_heightReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) 46:i64 (GroupLayout__sget_PREFERRED_SIZE)) 140:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel2Layout) (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_jPanel2Layout)) 0:i64 16:i64 (Short__sget_MAX_VALUE)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_jPanel2Layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (CanvasImageJPanel__uget_jLabel6 this)) (CanvasImageJPanel__uget_heightReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUIU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_jPanel2Layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (CanvasImageJPanel__uget_jLabel8 this)) (CanvasImageJPanel__uget_widthReductionTextField1 this) (GroupLayout__sget_PREFERRED_SIZE) 22:i64 (GroupLayout__sget_PREFERRED_SIZE)) (CanvasImageJPanel__uget_jLabel7 this)) (CanvasImageJPanel__uget_heightReductionTextField1 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jm_addComponent_4__hOUIU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_jPanel2Layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (CanvasImageJPanel__uget_jLabel5 this)) (CanvasImageJPanel__uget_widthReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) 22:i64 (GroupLayout__sget_PREFERRED_SIZE))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGap_3__hIII (jm_addComponent_4__hOUUI (jm_createSequentialGroup_0 (deref l_layout)) (CanvasImageJPanel__uget_jPanel2 this) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) 78:i64 78:i64 78:i64)) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUUI (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (CanvasImageJPanel__uget_jPanel1 this) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))) (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addGroup_1__hU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (CanvasImageJPanel__uget_jLabel4 this)) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJCheckBox (jm_createSequentialGroup_0 (deref l_layout)) (CanvasImageJPanel__uget_writeOverOriginalJCheckBox this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_generateJButton this)))) 0:i64 0:i64 (Short__sget_MAX_VALUE)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUUI (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_createSequentialGroup_0 (deref l_layout)) (CanvasImageJPanel__uget_jPanel2 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJCheckBox (jm_addComponent_1__hO__xJButton (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (CanvasImageJPanel__uget_generateJButton this)) (CanvasImageJPanel__uget_writeOverOriginalJCheckBox this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_jLabel4 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (CanvasImageJPanel__uget_jPanel1 this) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasImageJPanel__m_writeOverOriginalJCheckBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel__m_writeOverOriginalJCheckBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig CanvasImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasImageJPanel__m_widthReductionTextFieldActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel__m_widthReductionTextFieldActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig CanvasImageJPanel__m_widthReductionTextField1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel__m_widthReductionTextField1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig CanvasImageJPanel__m_getImageProcessorInput_0 i64 -> i64
fn CanvasImageJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasImageJPanel__uget_imageProcessorInput this)
# jsig CanvasImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn CanvasImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (CanvasImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig CanvasImageJPanel__m_visit_3__pOSI__xBufferedImage_String_int i64 i64 i64 i64 -> i64
fn CanvasImageJPanel__m_visit_3__pOSI__xBufferedImage_String_int (this p_generatedBufferedImage p_name p_index)
    returning i64
    let this = (jI this)
    let p_generatedBufferedImage = (jI p_generatedBufferedImage)
    let p_name = (jI p_name)
    let p_index = (jI p_index)
    local l_generatedBufferedImage : i64 = p_generatedBufferedImage
    local l_name : i64 = p_name
    local l_index : i64 = p_index
    (jm_putF_3__hSOS (CanvasImageJPanel__uget_logUtil this) (jgetf_VISIT (CanvasImageJPanel__uget_commonStrings this)) this (jgetf_VISIT (CanvasImageJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel__uset_result this (deref l_generatedBufferedImage))
    (jm_repaint_0 (jm_getParent_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (jr_aget (jm_getFiles_0 (CanvasImageJPanel__uget_imageProcessorInput this)) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isSelected_0 (CanvasImageJPanel__uget_writeOverOriginalJCheckBox this))))
        local l_filePath : i64 = (jm_getAbsolutePath_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_extensionIndex : i64 = (jm_indexOf_1__hS (deref l_filePath) (jgetf_PNG_EXTENSION (CanvasImageJPanel__uget_imageStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_filePath = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_extensionIndex))) (jgetf_UNDERSCORE (CanvasImageJPanel__uget_commonSeps this))) (deref l_name)) (jgetf_PNG_EXTENSION (CanvasImageJPanel__uget_imageStrings this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_file = (File__new_1 (deref l_filePath))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_isWritten : i64 = (ImageIO__s_write_3__hOSO__xRenderedImage_String_File (CanvasImageJPanel__uget_result this) (jgetf_PNG (CanvasImageJPanel__uget_imageStrings this)) (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CanvasImageJPanel__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "File: ")) (jm_toString_1__hO__xFile (StringUtil__s_getInstance_0) (deref l_file))) (jr_str " Wrote: ")) (deref l_isWritten))) this (jgetf_RUN (CanvasImageJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass CanvasImageJPanel_1 extends Thread
# jfield CanvasImageJPanel_1 jouter
# jouter CanvasImageJPanel_1 CanvasImageJPanel
# jsig CanvasImageJPanel_1__clinit -> i64
fn CanvasImageJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig CanvasImageJPanel_1__initFields i64 -> i64
fn CanvasImageJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasImageJPanel_1__new_1 i64 -> i64
fn CanvasImageJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CanvasImageJPanel_1) (deref jsize_CanvasImageJPanel_1))
    (CanvasImageJPanel_1__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasImageJPanel_1__m_run_0 i64 -> i64
fn CanvasImageJPanel_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_canvasTrimUtil : i64 = (CanvasTrimUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_canvasExpandUtil : i64 = (CanvasExpandUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_leftReduction : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (CanvasImageJPanel_1__uget_widthReductionTextField1 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_topReduction : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (CanvasImageJPanel_1__uget_heightReductionTextField1 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_widthReduction : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (CanvasImageJPanel_1__uget_widthReductionTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_heightReduction : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (CanvasImageJPanel_1__uget_heightReductionTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_leftReduction) <= 0:i64))) or (jt (jb ((deref l_topReduction) <= 0:i64)))))) or (jt (jb ((deref l_widthReduction) <= 0:i64)))))) or (jt (jb ((deref l_heightReduction) <= 0:i64))))))
            (jm_process_6__hUIIIIO (deref l_canvasTrimUtil) (jm_getImageProcessorInput_0 (CanvasImageJPanel_1__uget_jouter this)) (ji (0:i64 - (deref l_leftReduction))) (ji (0:i64 - (deref l_topReduction))) (ji (0:i64 - (deref l_widthReduction))) (ji (0:i64 - (deref l_heightReduction))) (CanvasImageJPanel_1__uget_jouter this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_process_4__hUIIO (deref l_canvasExpandUtil) (jm_getImageProcessorInput_0 (CanvasImageJPanel_1__uget_jouter this)) (deref l_leftReduction) (deref l_topReduction) (CanvasImageJPanel_1__uget_jouter this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (CanvasImageJPanel_1__uget_commonStrings this)) this (jgetf_RUN (CanvasImageJPanel_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass CanvasImageJPanel_2 extends JPanel
# jfield CanvasImageJPanel_2 jouter
# jouter CanvasImageJPanel_2 CanvasImageJPanel
# jsig CanvasImageJPanel_2__clinit -> i64
fn CanvasImageJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig CanvasImageJPanel_2__initFields i64 -> i64
fn CanvasImageJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasImageJPanel_2__new_1 i64 -> i64
fn CanvasImageJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CanvasImageJPanel_2) (deref jsize_CanvasImageJPanel_2))
    (CanvasImageJPanel_2__uset_jouter (deref this) p_jouter)
    (JPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasImageJPanel_2__m_paint_1__pO__xGraphics i64 i64 -> i64
fn CanvasImageJPanel_2__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jb ((CanvasImageJPanel_2__uget_result this) != 0:i64)))
        (jm_drawImage_6__hUIIUUN (deref l_graphics) (CanvasImageJPanel_2__uget_result this) 0:i64 0:i64 (jm_getWidth_1__hN (CanvasImageJPanel_2__uget_result this) 0:i64) (jm_getHeight_1__hN (CanvasImageJPanel_2__uget_result this) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass CanvasImageJPanel_3 extends ActionListener
# jfield CanvasImageJPanel_3 jouter
# jouter CanvasImageJPanel_3 CanvasImageJPanel
# jsig CanvasImageJPanel_3__clinit -> i64
fn CanvasImageJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig CanvasImageJPanel_3__initFields i64 -> i64
fn CanvasImageJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasImageJPanel_3__new_1 i64 -> i64
fn CanvasImageJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CanvasImageJPanel_3) (deref jsize_CanvasImageJPanel_3))
    (CanvasImageJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasImageJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (CanvasImageJPanel_3__u_writeOverOriginalJCheckBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass CanvasImageJPanel_4 extends ActionListener
# jfield CanvasImageJPanel_4 jouter
# jouter CanvasImageJPanel_4 CanvasImageJPanel
# jsig CanvasImageJPanel_4__clinit -> i64
fn CanvasImageJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig CanvasImageJPanel_4__initFields i64 -> i64
fn CanvasImageJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasImageJPanel_4__new_1 i64 -> i64
fn CanvasImageJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CanvasImageJPanel_4) (deref jsize_CanvasImageJPanel_4))
    (CanvasImageJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasImageJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (CanvasImageJPanel_4__u_generateJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass CanvasImageJPanel_5 extends ActionListener
# jfield CanvasImageJPanel_5 jouter
# jouter CanvasImageJPanel_5 CanvasImageJPanel
# jsig CanvasImageJPanel_5__clinit -> i64
fn CanvasImageJPanel_5__clinit ()
    returning i64
    return 0:i64
# jsig CanvasImageJPanel_5__initFields i64 -> i64
fn CanvasImageJPanel_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasImageJPanel_5__new_1 i64 -> i64
fn CanvasImageJPanel_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CanvasImageJPanel_5) (deref jsize_CanvasImageJPanel_5))
    (CanvasImageJPanel_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasImageJPanel_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (CanvasImageJPanel_5__u_widthReductionTextFieldActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass CanvasImageJPanel_6 extends ActionListener
# jfield CanvasImageJPanel_6 jouter
# jouter CanvasImageJPanel_6 CanvasImageJPanel
# jsig CanvasImageJPanel_6__clinit -> i64
fn CanvasImageJPanel_6__clinit ()
    returning i64
    return 0:i64
# jsig CanvasImageJPanel_6__initFields i64 -> i64
fn CanvasImageJPanel_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasImageJPanel_6__new_1 i64 -> i64
fn CanvasImageJPanel_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CanvasImageJPanel_6) (deref jsize_CanvasImageJPanel_6))
    (CanvasImageJPanel_6__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasImageJPanel_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasImageJPanel_6__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CanvasImageJPanel_6__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (CanvasImageJPanel_6__u_widthReductionTextField1ActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

