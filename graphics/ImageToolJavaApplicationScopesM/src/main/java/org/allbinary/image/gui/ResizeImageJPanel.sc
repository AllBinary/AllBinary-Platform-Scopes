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
# jclass ResizeImageJPanel extends JPanel implements ImageProcessorInputCompositeInterface
# jfield ResizeImageJPanel logUtil commonStrings imageProcessorInput aboveJButton adjustFor16AboveJButton adjustFor16BelowJButton floatPercentJTextField jComboBox1 jLabel1 jLabel2 jLabel3 jTextField1 jTextField2 updateJButton
global ResizeImageJPanel__sinit = 0:i64
# jsig ResizeImageJPanel__clinit -> i64
fn ResizeImageJPanel__clinit ()
    returning i64
    if ((deref ResizeImageJPanel__sinit) != 0:i64)
        return 0:i64
    ResizeImageJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ResizeImageJPanel__initFields i64 -> i64
fn ResizeImageJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (ResizeImageJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__init_1 i64 i64 -> i64
fn ResizeImageJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__initFields this)
    (ResizeImageJPanel__u_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    local l_numberStringArray : i64 = (jr_newArray 101:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_numberStringArray) 0:i64 (jr_strOfLong -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N72797 : bool = true
    loop ()
        if (not (deref jfirst_N72797))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72797 = false
        if (not (jt (jb ((deref l_index) < 100:i64))))
            break;
        (jr_aset (deref l_numberStringArray) (deref l_index) (jr_strOfLong (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (ResizeImageJPanel__uget_jComboBox1 this) (DefaultComboBoxModel__new_1 (deref l_numberStringArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_araster : i64 = (jm_getAlphaRaster_0 (jr_aget (jm_getBufferedImageArray_0 (ResizeImageJPanel__uget_imageProcessorInput this)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_araster) == 0:i64)))
        (jr_println (jr_str "there is no Alpha channel!!!!!!!!!"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jr_println (jr_str "Alpha channel found !"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ResizeImageJPanel__new_1 i64 -> i64
fn ResizeImageJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (ResizeImageJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel) (deref jsize_ResizeImageJPanel))
    (ResizeImageJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel__m_process_0 i64 -> i64
fn ResizeImageJPanel__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (ResizeImageJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_update_0 i64 -> i64
fn ResizeImageJPanel__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (ResizeImageJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_updateFor16Above_0 i64 -> i64
fn ResizeImageJPanel__m_updateFor16Above_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (ResizeImageJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_updateFor16Below_0 i64 -> i64
fn ResizeImageJPanel__m_updateFor16Below_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (ResizeImageJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_getImageProcessorInput_0 i64 -> i64
fn ResizeImageJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (ResizeImageJPanel__uget_imageProcessorInput this)
# jsig ResizeImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn ResizeImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (ResizeImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig ResizeImageJPanel__m_initComponents_0 i64 -> i64
fn ResizeImageJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ResizeImageJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_jComboBox1 this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_aboveJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_jTextField1 this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_jLabel3 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_jTextField2 this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_updateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_floatPercentJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_adjustFor16AboveJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel__uset_adjustFor16BelowJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_jLabel1 this) (jr_str "Percent:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (ResizeImageJPanel__uget_jComboBox1 this) (DefaultComboBoxModel__new_1 (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (jr_str "Item 1")) (jr_aput ja1 1:i64 (jr_str "Item 2")) (jr_aput ja1 2:i64 (jr_str "Item 3")) (jr_aput ja1 3:i64 (jr_str "Item 4")) ja1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_aboveJButton this) (jr_str "Process"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ResizeImageJPanel__uget_aboveJButton this) (ResizeImageJPanel_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_jLabel2 this) (jr_str "Width:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_jLabel3 this) (jr_str "Height:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_updateJButton this) (jr_str "Update"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ResizeImageJPanel__uget_updateJButton this) (ResizeImageJPanel_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_floatPercentJTextField this) (jr_str "-1.000000"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (ResizeImageJPanel__uget_floatPercentJTextField this) (Dimension__new_2 120:i64 22:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_adjustFor16AboveJButton this) (jr_str "Adjust for 16 Above"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ResizeImageJPanel__uget_adjustFor16AboveJButton this) (ResizeImageJPanel_7__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ResizeImageJPanel__uget_adjustFor16BelowJButton this) (jr_str "Adjust for 16 Below"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ResizeImageJPanel__uget_adjustFor16BelowJButton this) (ResizeImageJPanel_8__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hUI (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ResizeImageJPanel__uget_jLabel1 this)) (ResizeImageJPanel__uget_jLabel2 this)) (ResizeImageJPanel__uget_jLabel3 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJTextField (jm_addComponent_1__hO__xJTextField (jm_addComponent_4__hOIUI (jm_createParallelGroup_2__hUZ (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment)) 0:i64) (ResizeImageJPanel__uget_jComboBox1 this) 0:i64 (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (ResizeImageJPanel__uget_jTextField1 this)) (ResizeImageJPanel__uget_jTextField2 this))) (jgetf_UNRELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJButton (jm_addComponent_4__hOUUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ResizeImageJPanel__uget_floatPercentJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ResizeImageJPanel__uget_adjustFor16AboveJButton this)) (ResizeImageJPanel__uget_adjustFor16BelowJButton this))) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_createSequentialGroup_0 (deref l_layout)) (ResizeImageJPanel__uget_updateJButton this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ResizeImageJPanel__uget_aboveJButton this)) 0:i64 250:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addGroup_1__hU (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (jm_addComponent_4__hOUUU (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ResizeImageJPanel__uget_jLabel1 this)) (ResizeImageJPanel__uget_jComboBox1 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ResizeImageJPanel__uget_floatPercentJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ResizeImageJPanel__uget_jTextField1 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ResizeImageJPanel__uget_jLabel2 this)) (ResizeImageJPanel__uget_adjustFor16AboveJButton this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJButton (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ResizeImageJPanel__uget_jLabel3 this)) (ResizeImageJPanel__uget_jTextField2 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ResizeImageJPanel__uget_adjustFor16BelowJButton this))) 18:i64 18:i64 18:i64) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJButton (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ResizeImageJPanel__uget_aboveJButton this)) (ResizeImageJPanel__uget_updateJButton this))) 175:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_aboveJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel__m_aboveJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_updateJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel__m_updateJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_adjustFor16AboveJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel__m_adjustFor16AboveJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateFor16Above_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizeImageJPanel__m_adjustFor16BelowJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel__m_adjustFor16BelowJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateFor16Below_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_1 extends Thread
# jfield ResizeImageJPanel_1 jouter
# jouter ResizeImageJPanel_1 ResizeImageJPanel
# jsig ResizeImageJPanel_1__clinit -> i64
fn ResizeImageJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_1__initFields i64 -> i64
fn ResizeImageJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_1__new_1 i64 -> i64
fn ResizeImageJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_1) (deref jsize_ResizeImageJPanel_1))
    (ResizeImageJPanel_1__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_1__m_run_0 i64 -> i64
fn ResizeImageJPanel_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_percent : i64 = (Integer__s_valueOf_1__hO__xString (jm_getSelectedItem_0 (ResizeImageJPanel_1__uget_jComboBox1 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_percentAsFloat : i64 = (Float__s_parseFloat_1__hU (jm_getText_0 (ResizeImageJPanel_1__uget_floatPercentJTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 (ResizeImageJPanel_1__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_getFiles_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_generatedBufferedImageArray : i64 = 0:i64
        if (jt (jb ((jm_intValue_0 (deref l_percentAsFloat)) != -1:i64)))
            l_generatedBufferedImageArray = (jm_createBufferedImage2_3__hUOZ (deref l_imageUtil) (jm_getBufferedImageArray_0 (deref l_imageProcessorInput)) (deref l_percentAsFloat) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_intValue_0 (deref l_percent)) != -1:i64)))
                l_generatedBufferedImageArray = (jm_createBufferedImageForResize_3__hUOZ (deref l_imageUtil) (jm_getBufferedImageArray_0 (deref l_imageProcessorInput)) (deref l_percent) 1:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                local l_width : i64 = (Integer__s_valueOf_1__hO__xString (jm_getText_0 (ResizeImageJPanel_1__uget_jTextField1 this)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_height : i64 = (Integer__s_valueOf_1__hO__xString (jm_getText_0 (ResizeImageJPanel_1__uget_jTextField2 this)))
                if ((deref jexc) != 0:i64)
                    break;
                l_generatedBufferedImageArray = (jm_createBufferedImage3_4__hUOOZ (deref l_imageUtil) (jm_getBufferedImageArray_0 (deref l_imageProcessorInput)) (deref l_width) (deref l_height) 1:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_araster : i64 = (jm_getAlphaRaster_0 (jr_aget (deref l_generatedBufferedImageArray) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_araster) == 0:i64)))
            (jr_println (jr_str "No Alpha Channel In Result"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jr_println (jr_str "Found Alpha Channel In Result"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_imagePersistanceUtil : i64 = (ImagePersistanceUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N74331 : bool = true
        loop ()
            if (not (deref jfirst_N74331))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74331 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_generatedBufferedImageArray))))))
                break;
            (jm_saveWithBatik_2__hUO (deref l_imagePersistanceUtil) (FileWrapperUtil__s_wrapFile_1__hO (jr_aget (deref l_files) (deref l_index))) (jr_aget (deref l_generatedBufferedImageArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 (jm_getParent_0 (ResizeImageJPanel_1__uget_jouter this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (ResizeImageJPanel_1__uget_commonStrings this)) this (jgetf_RUN (ResizeImageJPanel_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_2 extends Thread
# jfield ResizeImageJPanel_2 jouter
# jouter ResizeImageJPanel_2 ResizeImageJPanel
# jsig ResizeImageJPanel_2__clinit -> i64
fn ResizeImageJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_2__initFields i64 -> i64
fn ResizeImageJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_2__new_1 i64 -> i64
fn ResizeImageJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_2) (deref jsize_ResizeImageJPanel_2))
    (ResizeImageJPanel_2__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_2__m_run_0 i64 -> i64
fn ResizeImageJPanel_2__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 (ResizeImageJPanel_2__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (jm_getBufferedImageArray_0 (deref l_imageProcessorInput)))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImage : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N74955 : bool = true
        loop ()
            if (not (deref jfirst_N74955))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74955 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_bufferedImage = (jr_aget (deref l_bufferedImageArray) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setText_1__hS (ResizeImageJPanel_2__uget_jTextField1 this) (jr_strOfLong (jm_getWidth_0 (deref l_bufferedImage))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setText_1__hS (ResizeImageJPanel_2__uget_jTextField2 this) (jr_strOfLong (jm_getHeight_0 (deref l_bufferedImage))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 (jm_getParent_0 (ResizeImageJPanel_2__uget_jouter this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (ResizeImageJPanel_2__uget_commonStrings this)) this (jgetf_RUN (ResizeImageJPanel_2__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_3 extends Thread
# jfield ResizeImageJPanel_3 jouter
# jouter ResizeImageJPanel_3 ResizeImageJPanel
# jsig ResizeImageJPanel_3__clinit -> i64
fn ResizeImageJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_3__initFields i64 -> i64
fn ResizeImageJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_3__new_1 i64 -> i64
fn ResizeImageJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_3) (deref jsize_ResizeImageJPanel_3))
    (ResizeImageJPanel_3__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_3__m_run_0 i64 -> i64
fn ResizeImageJPanel_3__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 (ResizeImageJPanel_3__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (jm_getBufferedImageArray_0 (deref l_imageProcessorInput)))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImage : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N75654 : bool = true
        loop ()
            if (not (deref jfirst_N75654))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75654 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_bufferedImage = (jr_aget (deref l_bufferedImageArray) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setText_1__hS (ResizeImageJPanel_3__uget_jTextField1 this) (jr_strOfLong (ji ((jidiv (jm_getWidth_0 (deref l_bufferedImage)) 16:i64) * 16:i64))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setText_1__hS (ResizeImageJPanel_3__uget_jTextField2 this) (jr_strOfLong (ji ((jidiv (jm_getHeight_0 (deref l_bufferedImage)) 16:i64) * 16:i64))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 (jm_getParent_0 (ResizeImageJPanel_3__uget_jouter this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (ResizeImageJPanel_3__uget_commonStrings this)) this (jgetf_RUN (ResizeImageJPanel_3__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_4 extends Thread
# jfield ResizeImageJPanel_4 jouter
# jouter ResizeImageJPanel_4 ResizeImageJPanel
# jsig ResizeImageJPanel_4__clinit -> i64
fn ResizeImageJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_4__initFields i64 -> i64
fn ResizeImageJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_4__new_1 i64 -> i64
fn ResizeImageJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_4) (deref jsize_ResizeImageJPanel_4))
    (ResizeImageJPanel_4__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_4__m_run_0 i64 -> i64
fn ResizeImageJPanel_4__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 (ResizeImageJPanel_4__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (jm_getBufferedImageArray_0 (deref l_imageProcessorInput)))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImage : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N76389 : bool = true
        loop ()
            if (not (deref jfirst_N76389))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76389 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_bufferedImage = (jr_aget (deref l_bufferedImageArray) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setText_1__hS (ResizeImageJPanel_4__uget_jTextField1 this) (jr_strOfLong (ji ((ji ((jidiv (jm_getWidth_0 (deref l_bufferedImage)) 16:i64) + 1:i64)) * 16:i64))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setText_1__hS (ResizeImageJPanel_4__uget_jTextField2 this) (jr_strOfLong (ji ((ji ((jidiv (jm_getHeight_0 (deref l_bufferedImage)) 16:i64) + 1:i64)) * 16:i64))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 (jm_getParent_0 (ResizeImageJPanel_4__uget_jouter this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (ResizeImageJPanel_4__uget_commonStrings this)) this (jgetf_RUN (ResizeImageJPanel_4__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_5 extends ActionListener
# jfield ResizeImageJPanel_5 jouter
# jouter ResizeImageJPanel_5 ResizeImageJPanel
# jsig ResizeImageJPanel_5__clinit -> i64
fn ResizeImageJPanel_5__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_5__initFields i64 -> i64
fn ResizeImageJPanel_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_5__new_1 i64 -> i64
fn ResizeImageJPanel_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_5) (deref jsize_ResizeImageJPanel_5))
    (ResizeImageJPanel_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ResizeImageJPanel_5__u_aboveJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_6 extends ActionListener
# jfield ResizeImageJPanel_6 jouter
# jouter ResizeImageJPanel_6 ResizeImageJPanel
# jsig ResizeImageJPanel_6__clinit -> i64
fn ResizeImageJPanel_6__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_6__initFields i64 -> i64
fn ResizeImageJPanel_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_6__new_1 i64 -> i64
fn ResizeImageJPanel_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_6) (deref jsize_ResizeImageJPanel_6))
    (ResizeImageJPanel_6__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_6__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel_6__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ResizeImageJPanel_6__u_updateJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_7 extends ActionListener
# jfield ResizeImageJPanel_7 jouter
# jouter ResizeImageJPanel_7 ResizeImageJPanel
# jsig ResizeImageJPanel_7__clinit -> i64
fn ResizeImageJPanel_7__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_7__initFields i64 -> i64
fn ResizeImageJPanel_7__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_7__new_1 i64 -> i64
fn ResizeImageJPanel_7__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_7) (deref jsize_ResizeImageJPanel_7))
    (ResizeImageJPanel_7__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_7__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_7__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel_7__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ResizeImageJPanel_7__u_adjustFor16AboveJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ResizeImageJPanel_8 extends ActionListener
# jfield ResizeImageJPanel_8 jouter
# jouter ResizeImageJPanel_8 ResizeImageJPanel
# jsig ResizeImageJPanel_8__clinit -> i64
fn ResizeImageJPanel_8__clinit ()
    returning i64
    return 0:i64
# jsig ResizeImageJPanel_8__initFields i64 -> i64
fn ResizeImageJPanel_8__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResizeImageJPanel_8__new_1 i64 -> i64
fn ResizeImageJPanel_8__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ResizeImageJPanel_8) (deref jsize_ResizeImageJPanel_8))
    (ResizeImageJPanel_8__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResizeImageJPanel_8__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizeImageJPanel_8__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ResizeImageJPanel_8__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ResizeImageJPanel_8__u_adjustFor16BelowJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

