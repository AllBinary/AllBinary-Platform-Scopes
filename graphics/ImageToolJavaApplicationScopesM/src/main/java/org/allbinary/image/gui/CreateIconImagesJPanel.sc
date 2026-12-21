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
# jclass CreateIconImagesJPanel extends JPanel implements ImageProcessorInputCompositeInterface
# jfield CreateIconImagesJPanel logUtil commonStrings imageProcessorInput aboveJButton
global CreateIconImagesJPanel__sinit = 0:i64
# jsig CreateIconImagesJPanel__clinit -> i64
fn CreateIconImagesJPanel__clinit ()
    returning i64
    if ((deref CreateIconImagesJPanel__sinit) != 0:i64)
        return 0:i64
    CreateIconImagesJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig CreateIconImagesJPanel__initFields i64 -> i64
fn CreateIconImagesJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (CreateIconImagesJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateIconImagesJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CreateIconImagesJPanel__init_1 i64 i64 -> i64
fn CreateIconImagesJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateIconImagesJPanel__initFields this)
    (CreateIconImagesJPanel__u_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateIconImagesJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    local l_numberStringArray : i64 = (jr_newArray 101:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_numberStringArray) 0:i64 (jr_strOfLong -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N72981 : bool = true
    loop ()
        if (not (deref jfirst_N72981))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72981 = false
        if (not (jt (jb ((deref l_index) < 100:i64))))
            break;
        (jr_aset (deref l_numberStringArray) (deref l_index) (jr_strOfLong (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_araster : i64 = (jm_getAlphaRaster_0 (jr_aget (jm_getBufferedImageArray_0 (CreateIconImagesJPanel__uget_imageProcessorInput this)) 0:i64))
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
# jsig CreateIconImagesJPanel__new_1 i64 -> i64
fn CreateIconImagesJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (CreateIconImagesJPanel__clinit)
    local this : i64 = (jnew (deref jcid_CreateIconImagesJPanel) (deref jsize_CreateIconImagesJPanel))
    (CreateIconImagesJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CreateIconImagesJPanel__m_process_0 i64 -> i64
fn CreateIconImagesJPanel__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (CreateIconImagesJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CreateIconImagesJPanel__m_getImageProcessorInput_0 i64 -> i64
fn CreateIconImagesJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (CreateIconImagesJPanel__uget_imageProcessorInput this)
# jsig CreateIconImagesJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn CreateIconImagesJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (CreateIconImagesJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig CreateIconImagesJPanel__m_initComponents_0 i64 -> i64
fn CreateIconImagesJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (CreateIconImagesJPanel__uset_aboveJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CreateIconImagesJPanel__uget_aboveJButton this) (jr_str "Process"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (CreateIconImagesJPanel__uget_aboveJButton this) (CreateIconImagesJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJButton (jm_createSequentialGroup_0 (deref l_layout)) (CreateIconImagesJPanel__uget_aboveJButton this)) 0:i64 335:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addComponent_1__hO__xJButton (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (CreateIconImagesJPanel__uget_aboveJButton this)) 286:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CreateIconImagesJPanel__m_aboveJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CreateIconImagesJPanel__m_aboveJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass CreateIconImagesJPanel_1 extends Thread
# jfield CreateIconImagesJPanel_1 jouter
# jouter CreateIconImagesJPanel_1 CreateIconImagesJPanel
# jsig CreateIconImagesJPanel_1__clinit -> i64
fn CreateIconImagesJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig CreateIconImagesJPanel_1__initFields i64 -> i64
fn CreateIconImagesJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CreateIconImagesJPanel_1__new_1 i64 -> i64
fn CreateIconImagesJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CreateIconImagesJPanel_1) (deref jsize_CreateIconImagesJPanel_1))
    (CreateIconImagesJPanel_1__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateIconImagesJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CreateIconImagesJPanel_1__m_run_0 i64 -> i64
fn CreateIconImagesJPanel_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringMaker : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 (CreateIconImagesJPanel_1__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        local l_files : i64 = (jm_getFiles_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        local l_iconWidthList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_iconHeightList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hI (deref l_iconWidthList) 864:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hI (deref l_iconHeightList) 864:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_ANDROID : i64 = (jr_str "android-icon-")
        local l_IOS : i64 = (jr_str "ios-icon-")
        local l_size : i64 = (jm_size_0 (deref l_iconWidthList))
        if ((deref jexc) != 0:i64)
            break;
        local l_width : i64 = 0:i64
        local l_height : i64 = 0:i64
        local l_index2 : i64 = 0:i64
        local jfirst_N73960 : bool = true
        loop ()
            if (not (deref jfirst_N73960))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N73960 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size)))))
                break;
            l_width = (jm_intValue_0 (jm_get_1__hI (deref l_iconWidthList) (deref l_index2)))
            if ((deref jexc) != 0:i64)
                break;
            l_height = (jm_intValue_0 (jm_get_1__hI (deref l_iconHeightList) (deref l_index2)))
            if ((deref jexc) != 0:i64)
                break;
            local l_generatedBufferedImageArray : i64 = (jm_createBufferedImage3_4__hUIIZ (deref l_imageUtil) (jm_getBufferedImageArray_0 (deref l_imageProcessorInput)) (deref l_width) (deref l_height) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_imagePersistanceUtil : i64 = (ImagePersistanceUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N74241 : bool = true
            loop ()
                if (not (deref jfirst_N74241))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N74241 = false
                if (not (jt (jb ((deref l_index) < (jr_alen (deref l_generatedBufferedImageArray))))))
                    break;
                local l_filePath : i64 = (jm_getAbsolutePath_0 (jr_aget (deref l_files) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_endIndex : i64 = (String__m_lastIndexOfChar_1 (deref l_filePath) 92:i64)
                if ((deref jexc) != 0:i64)
                    break;
                local l_path : i64 = (jm_substring_2__hII (deref l_filePath) 0:i64 (ji ((deref l_endIndex) + 1:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_path)) (deref l_ANDROID)) (deref l_width)) (jgetf__PNG (CanvasStrings__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_newFilePath : i64 = (jm_toString_0 (deref l_stringMaker))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_saveWithBatik_2__hUO (deref l_imagePersistanceUtil) (AbFile__s_createAbFile_1__hS (deref l_newFilePath)) (jr_aget (deref l_generatedBufferedImageArray) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_path)) (deref l_IOS)) (deref l_width)) (jgetf__PNG (CanvasStrings__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                l_newFilePath = (jm_toString_0 (deref l_stringMaker))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_saveWithBatik_2__hUO (deref l_imagePersistanceUtil) (AbFile__s_createAbFile_1__hS (deref l_newFilePath)) (jr_aget (deref l_generatedBufferedImageArray) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_repaint_0 (jm_getParent_0 (CreateIconImagesJPanel_1__uget_jouter this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (CreateIconImagesJPanel_1__uget_commonStrings this)) this (jgetf_RUN (CreateIconImagesJPanel_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass CreateIconImagesJPanel_2 extends ActionListener
# jfield CreateIconImagesJPanel_2 jouter
# jouter CreateIconImagesJPanel_2 CreateIconImagesJPanel
# jsig CreateIconImagesJPanel_2__clinit -> i64
fn CreateIconImagesJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig CreateIconImagesJPanel_2__initFields i64 -> i64
fn CreateIconImagesJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CreateIconImagesJPanel_2__new_1 i64 -> i64
fn CreateIconImagesJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_CreateIconImagesJPanel_2) (deref jsize_CreateIconImagesJPanel_2))
    (CreateIconImagesJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateIconImagesJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CreateIconImagesJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn CreateIconImagesJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (CreateIconImagesJPanel_2__u_aboveJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

