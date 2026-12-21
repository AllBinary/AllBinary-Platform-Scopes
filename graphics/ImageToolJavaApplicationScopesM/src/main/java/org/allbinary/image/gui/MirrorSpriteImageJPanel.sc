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
# jclass MirrorSpriteImageJPanel extends JPanel implements ImageProcessorInputCompositeInterface
# jfield MirrorSpriteImageJPanel logUtil commonStrings imageStrings imageProcessorInput result generateJButton horizontalJCheckBox imageHeightIsFrameSizeJCheckBox jLabel2 jLayeredPane1 jPanel1 jPanel2 jPanel3 verticleJCheckBox writeOverOriginalJCheckBox
global MirrorSpriteImageJPanel__sinit = 0:i64
# jsig MirrorSpriteImageJPanel__clinit -> i64
fn MirrorSpriteImageJPanel__clinit ()
    returning i64
    if ((deref MirrorSpriteImageJPanel__sinit) != 0:i64)
        return 0:i64
    MirrorSpriteImageJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig MirrorSpriteImageJPanel__initFields i64 -> i64
fn MirrorSpriteImageJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (MirrorSpriteImageJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_imageStrings this (ImageStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MirrorSpriteImageJPanel__init_1 i64 i64 -> i64
fn MirrorSpriteImageJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__initFields this)
    (jm_putF_3__hSOS (MirrorSpriteImageJPanel__uget_logUtil this) (jr_str "Starting") this (jgetf_CONSTRUCTOR (MirrorSpriteImageJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig MirrorSpriteImageJPanel__new_1 i64 -> i64
fn MirrorSpriteImageJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (MirrorSpriteImageJPanel__clinit)
    local this : i64 = (jnew (deref jcid_MirrorSpriteImageJPanel) (deref jsize_MirrorSpriteImageJPanel))
    (MirrorSpriteImageJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MirrorSpriteImageJPanel__m_process_0 i64 -> i64
fn MirrorSpriteImageJPanel__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (MirrorSpriteImageJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MirrorSpriteImageJPanel__m_initComponents_0 i64 -> i64
fn MirrorSpriteImageJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (MirrorSpriteImageJPanel__uset_jLayeredPane1 this (JLayeredPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_jPanel1 this (MirrorSpriteImageJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_jPanel2 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_imageHeightIsFrameSizeJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_horizontalJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_verticleJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_writeOverOriginalJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_generateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_jPanel3 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel1Layout : i64 = (GroupLayout__new_1 (MirrorSpriteImageJPanel__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (MirrorSpriteImageJPanel__uget_jPanel1 this) (deref l_jPanel1Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel1Layout) (jm_add_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) 0:i64 507:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel1Layout) (jm_add_3__hIII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) 0:i64 230:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelected_1__hZ (MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox this) (jr_str "Image Height Is Frame Size"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEnabled_1__hZ (MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox this) (MirrorSpriteImageJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelected_1__hZ (MirrorSpriteImageJPanel__uget_horizontalJCheckBox this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MirrorSpriteImageJPanel__uget_horizontalJCheckBox this) (jr_str "Horizontal"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEnabled_1__hZ (MirrorSpriteImageJPanel__uget_horizontalJCheckBox this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MirrorSpriteImageJPanel__uget_verticleJCheckBox this) (jr_str "Verticle"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEnabled_1__hZ (MirrorSpriteImageJPanel__uget_verticleJCheckBox this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MirrorSpriteImageJPanel__uget_writeOverOriginalJCheckBox this) (jr_str "Write Over Original"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MirrorSpriteImageJPanel__uget_generateJButton this) (jr_str "Generate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MirrorSpriteImageJPanel__uget_generateJButton this) (MirrorSpriteImageJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel2Layout : i64 = (GroupLayout__new_1 (MirrorSpriteImageJPanel__uget_jPanel2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (MirrorSpriteImageJPanel__uget_jPanel2 this) (deref l_jPanel2Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel2Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_add_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_add_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_add_1__hO__xJCheckBox (jm_addPreferredGap_1__hU (jm_add_1__hO__xJCheckBox (jm_addContainerGap_2__hUI (jm_createSequentialGroup_0 (deref l_jPanel2Layout)) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)) (MirrorSpriteImageJPanel__uget_verticleJCheckBox this)) (jgetf_UNRELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_horizontalJCheckBox this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_writeOverOriginalJCheckBox this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_generateJButton this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel2Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_0 (jm_add_1__hU (jm_createSequentialGroup_0 (deref l_jPanel2Layout)) (jm_add_4__hOUIU (jm_add_1__hO__xJCheckBox (jm_add_1__hO__xJCheckBox (jm_add_1__hO__xJCheckBox (jm_add_4__hOUUI (jm_createParallelGroup_1__hI (deref l_jPanel2Layout) (jgetf_BASELINE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)) (MirrorSpriteImageJPanel__uget_horizontalJCheckBox this)) (MirrorSpriteImageJPanel__uget_verticleJCheckBox this)) (MirrorSpriteImageJPanel__uget_writeOverOriginalJCheckBox this)) (MirrorSpriteImageJPanel__uget_generateJButton this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 25:i64 (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MirrorSpriteImageJPanel__uget_jLabel2 this) (jr_str "Results:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel3Layout : i64 = (GroupLayout__new_1 (MirrorSpriteImageJPanel__uget_jPanel3 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (MirrorSpriteImageJPanel__uget_jPanel3 this) (deref l_jPanel3Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel3Layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel3Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_2__hII (jm_add_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_jPanel3Layout)) (MirrorSpriteImageJPanel__uget_jLabel2 this)) 448:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel3Layout) (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_jPanel3Layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_jLabel2 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_add_1__hU (jm_add_4__hOUUI (jm_add_2__hUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jm_addContainerGap_0 (jm_add_4__hOUUI (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (MirrorSpriteImageJPanel__uget_jPanel3 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)))) (MirrorSpriteImageJPanel__uget_jPanel1 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)) (jm_addContainerGap_2__hUI (jm_add_4__hOUUU (jm_createSequentialGroup_0 (deref l_layout)) (MirrorSpriteImageJPanel__uget_jPanel2 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_add_4__hOUUI (jm_addPreferredGap_1__hU (jm_add_4__hOUUU (jm_addPreferredGap_1__hU (jm_add_4__hOUIU (jm_createSequentialGroup_0 (deref l_layout)) (MirrorSpriteImageJPanel__uget_jPanel2 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 25:i64 (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_jPanel3 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (MirrorSpriteImageJPanel__uget_jPanel1 this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MirrorSpriteImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MirrorSpriteImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MirrorSpriteImageJPanel__m_imageHeightIsFrameSizeJCheckBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MirrorSpriteImageJPanel__m_imageHeightIsFrameSizeJCheckBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig MirrorSpriteImageJPanel__m_getImageProcessorInput_0 i64 -> i64
fn MirrorSpriteImageJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (MirrorSpriteImageJPanel__uget_imageProcessorInput this)
# jsig MirrorSpriteImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn MirrorSpriteImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (MirrorSpriteImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jclass MirrorSpriteImageJPanel_1 extends Thread
# jfield MirrorSpriteImageJPanel_1 jouter
# jouter MirrorSpriteImageJPanel_1 MirrorSpriteImageJPanel
# jsig MirrorSpriteImageJPanel_1__clinit -> i64
fn MirrorSpriteImageJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig MirrorSpriteImageJPanel_1__initFields i64 -> i64
fn MirrorSpriteImageJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MirrorSpriteImageJPanel_1__new_1 i64 -> i64
fn MirrorSpriteImageJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MirrorSpriteImageJPanel_1) (deref jsize_MirrorSpriteImageJPanel_1))
    (MirrorSpriteImageJPanel_1__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MirrorSpriteImageJPanel_1__m_run_0 i64 -> i64
fn MirrorSpriteImageJPanel_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_generatedBufferedImageArray : i64 = 0:i64
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 (MirrorSpriteImageJPanel_1__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N71631 : bool = true
        loop ()
            if (not (deref jfirst_N71631))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71631 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
                break;
            l_generatedBufferedImageArray = (jm_getImages_3__hOUU (MirrorImageUtil__s_getInstance_0) (jr_aget (deref l_bufferedImageArray) (deref l_index)) (jm_isSelected_0 (MirrorSpriteImageJPanel_1__uget_verticleJCheckBox this)) (jm_isSelected_0 (MirrorSpriteImageJPanel_1__uget_horizontalJCheckBox this)))
            if ((deref jexc) != 0:i64)
                break;
            (MirrorSpriteImageJPanel_1__uset_result this (jm_createSpriteImage_1__hA__xBufferedImageA (BufferedImageUtil2__s_getInstance_0) (deref l_generatedBufferedImageArray)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_repaint_0 (jm_getParent_0 (MirrorSpriteImageJPanel_1__uget_jouter this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_file : i64 = (jr_aget (jm_getFiles_0 (deref l_imageProcessorInput)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_isSelected_0 (MirrorSpriteImageJPanel_1__uget_writeOverOriginalJCheckBox this))))
                local l_filePath : i64 = (jm_getAbsolutePath_0 (deref l_file))
                if ((deref jexc) != 0:i64)
                    break;
                local l_extensionIndex : i64 = (jm_indexOf_1__hS (deref l_filePath) (jgetf_PNG_EXTENSION (MirrorSpriteImageJPanel_1__uget_imageStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                l_filePath = (jr_concat (jr_concat (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_extensionIndex)) (jr_str "_mirror")) (jgetf_PNG_EXTENSION (MirrorSpriteImageJPanel_1__uget_imageStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (deref l_logUtil) (jr_concat (jr_str "Renamed File: ") (deref l_filePath)) this (jgetf_RUN (MirrorSpriteImageJPanel_1__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                l_file = (File__new_1 (deref l_filePath))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_isWritten : i64 = (ImageIO__s_write_3__hOSO__xRenderedImage_String_File (MirrorSpriteImageJPanel_1__uget_result this) (jgetf_PNG (MirrorSpriteImageJPanel_1__uget_imageStrings this)) (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (deref l_logUtil) (jr_concat (jr_concat (jr_concat (jr_str "File: ") (jr_strOf (deref l_file))) (jr_str " Wrote: ")) (jr_strOfBool (deref l_isWritten))) this (jgetf_RUN (MirrorSpriteImageJPanel_1__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (MirrorSpriteImageJPanel_1__uget_commonStrings this)) this (jgetf_RUN (MirrorSpriteImageJPanel_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MirrorSpriteImageJPanel_2 extends JPanel
# jfield MirrorSpriteImageJPanel_2 jouter
# jouter MirrorSpriteImageJPanel_2 MirrorSpriteImageJPanel
# jsig MirrorSpriteImageJPanel_2__clinit -> i64
fn MirrorSpriteImageJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig MirrorSpriteImageJPanel_2__initFields i64 -> i64
fn MirrorSpriteImageJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MirrorSpriteImageJPanel_2__new_1 i64 -> i64
fn MirrorSpriteImageJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MirrorSpriteImageJPanel_2) (deref jsize_MirrorSpriteImageJPanel_2))
    (MirrorSpriteImageJPanel_2__uset_jouter (deref this) p_jouter)
    (JPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MirrorSpriteImageJPanel_2__m_paint_1__pO__xGraphics i64 i64 -> i64
fn MirrorSpriteImageJPanel_2__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jb ((MirrorSpriteImageJPanel_2__uget_result this) != 0:i64)))
        (jm_drawImage_6__hUIIUUN (deref l_graphics) (MirrorSpriteImageJPanel_2__uget_result this) 0:i64 0:i64 (jm_getWidth_1__hN (MirrorSpriteImageJPanel_2__uget_result this) 0:i64) (jm_getHeight_1__hN (MirrorSpriteImageJPanel_2__uget_result this) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass MirrorSpriteImageJPanel_3 extends ActionListener
# jfield MirrorSpriteImageJPanel_3 jouter
# jouter MirrorSpriteImageJPanel_3 MirrorSpriteImageJPanel
# jsig MirrorSpriteImageJPanel_3__clinit -> i64
fn MirrorSpriteImageJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig MirrorSpriteImageJPanel_3__initFields i64 -> i64
fn MirrorSpriteImageJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MirrorSpriteImageJPanel_3__new_1 i64 -> i64
fn MirrorSpriteImageJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MirrorSpriteImageJPanel_3) (deref jsize_MirrorSpriteImageJPanel_3))
    (MirrorSpriteImageJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MirrorSpriteImageJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MirrorSpriteImageJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MirrorSpriteImageJPanel_3__u_imageHeightIsFrameSizeJCheckBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MirrorSpriteImageJPanel_4 extends ActionListener
# jfield MirrorSpriteImageJPanel_4 jouter
# jouter MirrorSpriteImageJPanel_4 MirrorSpriteImageJPanel
# jsig MirrorSpriteImageJPanel_4__clinit -> i64
fn MirrorSpriteImageJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig MirrorSpriteImageJPanel_4__initFields i64 -> i64
fn MirrorSpriteImageJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MirrorSpriteImageJPanel_4__new_1 i64 -> i64
fn MirrorSpriteImageJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MirrorSpriteImageJPanel_4) (deref jsize_MirrorSpriteImageJPanel_4))
    (MirrorSpriteImageJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorSpriteImageJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MirrorSpriteImageJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MirrorSpriteImageJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MirrorSpriteImageJPanel_4__u_generateJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

