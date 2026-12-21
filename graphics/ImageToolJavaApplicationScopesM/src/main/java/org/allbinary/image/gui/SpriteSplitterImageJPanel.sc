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
# jclass SpriteSplitterImageJPanel extends JPanel implements ImageProcessedVisitor
# jfield SpriteSplitterImageJPanel logUtil commonStrings commonSeps imageStrings imageProcessorInput result generateJButton heightReductionTextField increaseHeightTextField increaseWidthTextField jLabel1 jLabel2 jLabel3 jLabel4 jLabel5 jLabel6 jLabel7 jLabel8 jPanel1 jPanel2 spriteTypeJComboBox totalAnimationsJComboBox totalFramesJComboBox widthReductionTextField writeOverOriginalJCheckBox
global SpriteSplitterImageJPanel__sinit = 0:i64
# jsig SpriteSplitterImageJPanel__clinit -> i64
fn SpriteSplitterImageJPanel__clinit ()
    returning i64
    if ((deref SpriteSplitterImageJPanel__sinit) != 0:i64)
        return 0:i64
    SpriteSplitterImageJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig SpriteSplitterImageJPanel__initFields i64 -> i64
fn SpriteSplitterImageJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (SpriteSplitterImageJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_imageStrings this (ImageStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteSplitterImageJPanel__init_1 i64 i64 -> i64
fn SpriteSplitterImageJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__initFields this)
    (SpriteSplitterImageJPanel__u_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig SpriteSplitterImageJPanel__new_1 i64 -> i64
fn SpriteSplitterImageJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (SpriteSplitterImageJPanel__clinit)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel) (deref jsize_SpriteSplitterImageJPanel))
    (SpriteSplitterImageJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel__m_process_0 i64 -> i64
fn SpriteSplitterImageJPanel__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (SpriteSplitterImageJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_initComponents_0 i64 -> i64
fn SpriteSplitterImageJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (SpriteSplitterImageJPanel__uset_writeOverOriginalJCheckBox this (JCheckBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_widthReductionTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel5 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jPanel1 this (SpriteSplitterImageJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel4 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel6 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_heightReductionTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_generateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jPanel2 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_totalFramesJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = 70:i64
    local l_animationStringArray2 : i64 = (jr_newArray (ji ((deref l_size) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N73253 : bool = true
    loop ()
        if (not (deref jfirst_N73253))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73253 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_animationStringArray2) (ji ((deref l_index) - 1:i64)) (jr_strOfLong (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (SpriteSplitterImageJPanel__uget_totalFramesJComboBox this) (DefaultComboBoxModel__new_1 (deref l_animationStringArray2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_totalAnimationsJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_animationStringArray : i64 = (jr_newArray (ji ((deref l_size) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N73584 : bool = true
    loop ()
        if (not (deref jfirst_N73584))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73584 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_animationStringArray) (ji ((deref l_index) - 1:i64)) (jr_strOfLong (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (SpriteSplitterImageJPanel__uget_totalAnimationsJComboBox this) (DefaultComboBoxModel__new_1 (deref l_animationStringArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel3 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_spriteTypeJComboBox this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (SpriteSplitterImageJPanel__uget_spriteTypeJComboBox this) (DefaultComboBoxModel__new_1 (do (let ja1 = (jr_newArray 3:i64)) (jr_aput ja1 0:i64 (jgetf_DIRECTIONAL_ANIMATIONS (SpriteSplitterUtil__s_getInstance_0))) (jr_aput ja1 1:i64 (jgetf_HORIZONTAL_ANIMATIONS (SpriteSplitterUtil__s_getInstance_0))) (jr_aput ja1 2:i64 (jgetf_HORIZONTAL_SPRITE (SpriteSplitterUtil__s_getInstance_0))) ja1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel7 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_increaseWidthTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_jLabel8 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_increaseHeightTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_writeOverOriginalJCheckBox this) (jr_str "Write Over Original"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (SpriteSplitterImageJPanel__uget_writeOverOriginalJCheckBox this) (SpriteSplitterImageJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_widthReductionTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (SpriteSplitterImageJPanel__uget_widthReductionTextField this) (SpriteSplitterImageJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel5 this) (jr_str "Less Width:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel4 this) (jr_str "Results:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel1Layout : i64 = (GroupLayout__new_1 (SpriteSplitterImageJPanel__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (SpriteSplitterImageJPanel__uget_jPanel1 this) (deref l_jPanel1Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel1Layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) (SpriteSplitterImageJPanel__uget_jLabel4 this)) 0:i64 0:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel1Layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGap_3__hIII (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) (SpriteSplitterImageJPanel__uget_jLabel4 this)) 0:i64 184:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel6 this) (jr_str "Less Height:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_heightReductionTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_generateJButton this) (jr_str "Generate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (SpriteSplitterImageJPanel__uget_generateJButton this) (SpriteSplitterImageJPanel_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel1 this) (jr_str "Row Total:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedIndex_1__hI (SpriteSplitterImageJPanel__uget_totalFramesJComboBox this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (SpriteSplitterImageJPanel__uget_totalFramesJComboBox this) (SpriteSplitterImageJPanel_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel2 this) (jr_str "Column Total :"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedIndex_1__hI (SpriteSplitterImageJPanel__uget_totalAnimationsJComboBox this) 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (SpriteSplitterImageJPanel__uget_totalAnimationsJComboBox this) (SpriteSplitterImageJPanel_7__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel3 this) (jr_str "Type:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (SpriteSplitterImageJPanel__uget_spriteTypeJComboBox this) (SpriteSplitterImageJPanel_8__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel2Layout : i64 = (GroupLayout__new_1 (SpriteSplitterImageJPanel__uget_jPanel2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (SpriteSplitterImageJPanel__uget_jPanel2 this) (deref l_jPanel2Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel2Layout) (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addContainerGap_2__hUI (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_jPanel2Layout))) (SpriteSplitterImageJPanel__uget_jLabel1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_totalFramesJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) 48:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_jLabel2 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_totalAnimationsJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) 39:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_jLabel3 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_spriteTypeJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) 172:i64 (GroupLayout__sget_PREFERRED_SIZE)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel2Layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel2Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGroup_1__hU (jm_addContainerGap_2__hUI (jm_createSequentialGroup_0 (deref l_jPanel2Layout)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_jPanel2Layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (SpriteSplitterImageJPanel__uget_jLabel1 this)) (SpriteSplitterImageJPanel__uget_totalFramesJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (SpriteSplitterImageJPanel__uget_jLabel2 this)) (SpriteSplitterImageJPanel__uget_totalAnimationsJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (SpriteSplitterImageJPanel__uget_jLabel3 this)) (SpriteSplitterImageJPanel__uget_spriteTypeJComboBox this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel7 this) (jr_str "More Width:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_increaseWidthTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (SpriteSplitterImageJPanel__uget_increaseWidthTextField this) (SpriteSplitterImageJPanel_9__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_jLabel8 this) (jr_str "More Height:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (SpriteSplitterImageJPanel__uget_increaseHeightTextField this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGap_3__hIII (jm_addComponent_4__hOUII (jm_createSequentialGroup_0 (deref l_layout)) (SpriteSplitterImageJPanel__uget_jPanel2 this) (GroupLayout__sget_PREFERRED_SIZE) 415:i64 (Short__sget_MAX_VALUE)) 78:i64 78:i64 78:i64)) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (jm_addGroup_1__hU (jm_addComponent_4__hOUUI (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (SpriteSplitterImageJPanel__uget_jPanel1 this) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (jm_addGap_3__hIII (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJCheckBox (jm_createSequentialGroup_0 (deref l_layout)) (SpriteSplitterImageJPanel__uget_writeOverOriginalJCheckBox this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_generateJButton this))) (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_layout)) (SpriteSplitterImageJPanel__uget_jLabel5 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_widthReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) 41:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_jLabel6 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_heightReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) 46:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_jLabel7 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_increaseWidthTextField this) (GroupLayout__sget_PREFERRED_SIZE) 41:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_jLabel8 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_increaseHeightTextField this) (GroupLayout__sget_PREFERRED_SIZE) 46:i64 (GroupLayout__sget_PREFERRED_SIZE)))) 0:i64 0:i64 (Short__sget_MAX_VALUE)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUUI (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_createSequentialGroup_0 (deref l_layout)) (SpriteSplitterImageJPanel__uget_jPanel2 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUIU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (SpriteSplitterImageJPanel__uget_jLabel7 this)) (SpriteSplitterImageJPanel__uget_increaseWidthTextField this) (GroupLayout__sget_PREFERRED_SIZE) 22:i64 (GroupLayout__sget_PREFERRED_SIZE)) (SpriteSplitterImageJPanel__uget_jLabel8 this)) (SpriteSplitterImageJPanel__uget_increaseHeightTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUIU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hI (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (SpriteSplitterImageJPanel__uget_jLabel5 this)) (SpriteSplitterImageJPanel__uget_widthReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) 22:i64 (GroupLayout__sget_PREFERRED_SIZE)) (SpriteSplitterImageJPanel__uget_jLabel6 this)) (SpriteSplitterImageJPanel__uget_heightReductionTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJCheckBox (jm_createParallelGroup_1__hI (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (SpriteSplitterImageJPanel__uget_writeOverOriginalJCheckBox this)) (SpriteSplitterImageJPanel__uget_generateJButton this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (SpriteSplitterImageJPanel__uget_jPanel1 this) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_writeOverOriginalJCheckBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_writeOverOriginalJCheckBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_generateJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_spriteTypeJComboBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_spriteTypeJComboBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_spriteSplitterUtil : i64 = (SpriteSplitterUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hU (SpriteSplitterImageJPanel__uget_jLabel1 this) (jr_aget (jgetf_ANIMATIONS_LABELS (deref l_spriteSplitterUtil)) (jm_getSelectedIndex_0 (SpriteSplitterImageJPanel__uget_spriteTypeJComboBox this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hU (SpriteSplitterImageJPanel__uget_jLabel2 this) (jr_aget (jgetf_ANIMATIONS_LABELS (deref l_spriteSplitterUtil)) (ji ((jm_getSelectedIndex_0 (SpriteSplitterImageJPanel__uget_spriteTypeJComboBox this)) + 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_totalAnimationsJComboBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_totalAnimationsJComboBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_totalFramesJComboBoxActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_totalFramesJComboBoxActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_widthReductionTextFieldActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_widthReductionTextFieldActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_increaseWidthTextFieldActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_increaseWidthTextFieldActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_getImageProcessorInput_0 i64 -> i64
fn SpriteSplitterImageJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (SpriteSplitterImageJPanel__uget_imageProcessorInput this)
# jsig SpriteSplitterImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (SpriteSplitterImageJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    return 0:i64
# jsig SpriteSplitterImageJPanel__m_visit_3__pOSI__xBufferedImage_String_int i64 i64 i64 i64 -> i64
fn SpriteSplitterImageJPanel__m_visit_3__pOSI__xBufferedImage_String_int (this p_generatedBufferedImage p_name p_index)
    returning i64
    let this = (jI this)
    let p_generatedBufferedImage = (jI p_generatedBufferedImage)
    let p_name = (jI p_name)
    let p_index = (jI p_index)
    local l_generatedBufferedImage : i64 = p_generatedBufferedImage
    local l_name : i64 = p_name
    local l_index : i64 = p_index
    (jm_putF_3__hSOS (SpriteSplitterImageJPanel__uget_logUtil this) (jgetf_VISIT (SpriteSplitterImageJPanel__uget_commonStrings this)) this (jgetf_VISIT (SpriteSplitterImageJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel__uset_result this (deref l_generatedBufferedImage))
    (jm_repaint_0 (jm_getParent_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (jr_aget (jm_getFiles_0 (SpriteSplitterImageJPanel__uget_imageProcessorInput this)) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isSelected_0 (SpriteSplitterImageJPanel__uget_writeOverOriginalJCheckBox this))))
        local l_filePath : i64 = (jm_getAbsolutePath_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_extensionIndex : i64 = (jm_indexOf_1__hS (deref l_filePath) (jgetf_PNG_EXTENSION (SpriteSplitterImageJPanel__uget_imageStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_filePath = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_extensionIndex))) (jgetf_UNDERSCORE (SpriteSplitterImageJPanel__uget_commonSeps this))) (deref l_name)) (jgetf_PNG_EXTENSION (SpriteSplitterImageJPanel__uget_imageStrings this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_file = (File__new_1 (deref l_filePath))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_isWritten : i64 = (ImageIO__s_write_3__hOSO__xRenderedImage_String_File (SpriteSplitterImageJPanel__uget_result this) (jgetf_PNG (SpriteSplitterImageJPanel__uget_imageStrings this)) (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (SpriteSplitterImageJPanel__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "File: ")) (jm_toString_1__hO__xFile (StringUtil__s_getInstance_0) (deref l_file))) (jr_str " Wrote: ")) (deref l_isWritten))) this (jgetf_RUN (SpriteSplitterImageJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_1 extends Thread
# jfield SpriteSplitterImageJPanel_1 jouter
# jouter SpriteSplitterImageJPanel_1 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_1__clinit -> i64
fn SpriteSplitterImageJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_1__initFields i64 -> i64
fn SpriteSplitterImageJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_1__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_1) (deref jsize_SpriteSplitterImageJPanel_1))
    (SpriteSplitterImageJPanel_1__uset_jouter (deref this) p_jouter)
    (Thread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_1__m_run_0 i64 -> i64
fn SpriteSplitterImageJPanel_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_spriteSplitterUtil : i64 = (SpriteSplitterUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_spriteType : i64 = (jm_getSelectedItem_0 (SpriteSplitterImageJPanel_1__uget_spriteTypeJComboBox this))
        if ((deref jexc) != 0:i64)
            break;
        local l_totalFrames : i64 = (Integer__s_valueOf_1__hO__xString (jm_getSelectedItem_0 (SpriteSplitterImageJPanel_1__uget_totalFramesJComboBox this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_totalAnimations : i64 = (Integer__s_valueOf_1__hO__xString (jm_getSelectedItem_0 (SpriteSplitterImageJPanel_1__uget_totalAnimationsJComboBox this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_widthReduction : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (SpriteSplitterImageJPanel_1__uget_widthReductionTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_heightReduction : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (SpriteSplitterImageJPanel_1__uget_heightReductionTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_increaseWidth : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (SpriteSplitterImageJPanel_1__uget_increaseWidthTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_increaseHeight : i64 = (Integer__s_valueOf_1__hU (jm_getText_0 (SpriteSplitterImageJPanel_1__uget_increaseHeightTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_9__hUOOIIIISO (deref l_spriteSplitterUtil) (jm_getImageProcessorInput_0 (SpriteSplitterImageJPanel_1__uget_jouter this)) (deref l_totalFrames) (deref l_totalAnimations) (deref l_widthReduction) (deref l_heightReduction) (deref l_increaseWidth) (deref l_increaseHeight) (deref l_spriteType) (SpriteSplitterImageJPanel_1__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (SpriteSplitterImageJPanel_1__uget_commonStrings this)) this (jgetf_RUN (SpriteSplitterImageJPanel_1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_2 extends JPanel
# jfield SpriteSplitterImageJPanel_2 jouter
# jouter SpriteSplitterImageJPanel_2 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_2__clinit -> i64
fn SpriteSplitterImageJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_2__initFields i64 -> i64
fn SpriteSplitterImageJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_2__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_2) (deref jsize_SpriteSplitterImageJPanel_2))
    (SpriteSplitterImageJPanel_2__uset_jouter (deref this) p_jouter)
    (JPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_2__m_paint_1__pO__xGraphics i64 i64 -> i64
fn SpriteSplitterImageJPanel_2__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jb ((SpriteSplitterImageJPanel_2__uget_result this) != 0:i64)))
        (jm_drawImage_6__hUIIUUN (deref l_graphics) (SpriteSplitterImageJPanel_2__uget_result this) 0:i64 0:i64 (jm_getWidth_1__hN (SpriteSplitterImageJPanel_2__uget_result this) 0:i64) (jm_getHeight_1__hN (SpriteSplitterImageJPanel_2__uget_result this) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass SpriteSplitterImageJPanel_3 extends ActionListener
# jfield SpriteSplitterImageJPanel_3 jouter
# jouter SpriteSplitterImageJPanel_3 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_3__clinit -> i64
fn SpriteSplitterImageJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_3__initFields i64 -> i64
fn SpriteSplitterImageJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_3__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_3) (deref jsize_SpriteSplitterImageJPanel_3))
    (SpriteSplitterImageJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (SpriteSplitterImageJPanel_3__u_writeOverOriginalJCheckBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_4 extends ActionListener
# jfield SpriteSplitterImageJPanel_4 jouter
# jouter SpriteSplitterImageJPanel_4 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_4__clinit -> i64
fn SpriteSplitterImageJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_4__initFields i64 -> i64
fn SpriteSplitterImageJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_4__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_4) (deref jsize_SpriteSplitterImageJPanel_4))
    (SpriteSplitterImageJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (SpriteSplitterImageJPanel_4__u_widthReductionTextFieldActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_5 extends ActionListener
# jfield SpriteSplitterImageJPanel_5 jouter
# jouter SpriteSplitterImageJPanel_5 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_5__clinit -> i64
fn SpriteSplitterImageJPanel_5__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_5__initFields i64 -> i64
fn SpriteSplitterImageJPanel_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_5__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_5) (deref jsize_SpriteSplitterImageJPanel_5))
    (SpriteSplitterImageJPanel_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (SpriteSplitterImageJPanel_5__u_generateJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_6 extends ActionListener
# jfield SpriteSplitterImageJPanel_6 jouter
# jouter SpriteSplitterImageJPanel_6 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_6__clinit -> i64
fn SpriteSplitterImageJPanel_6__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_6__initFields i64 -> i64
fn SpriteSplitterImageJPanel_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_6__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_6) (deref jsize_SpriteSplitterImageJPanel_6))
    (SpriteSplitterImageJPanel_6__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_6__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel_6__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (SpriteSplitterImageJPanel_6__u_totalFramesJComboBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_7 extends ActionListener
# jfield SpriteSplitterImageJPanel_7 jouter
# jouter SpriteSplitterImageJPanel_7 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_7__clinit -> i64
fn SpriteSplitterImageJPanel_7__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_7__initFields i64 -> i64
fn SpriteSplitterImageJPanel_7__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_7__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_7__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_7) (deref jsize_SpriteSplitterImageJPanel_7))
    (SpriteSplitterImageJPanel_7__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_7__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_7__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel_7__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (SpriteSplitterImageJPanel_7__u_totalAnimationsJComboBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_8 extends ActionListener
# jfield SpriteSplitterImageJPanel_8 jouter
# jouter SpriteSplitterImageJPanel_8 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_8__clinit -> i64
fn SpriteSplitterImageJPanel_8__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_8__initFields i64 -> i64
fn SpriteSplitterImageJPanel_8__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_8__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_8__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_8) (deref jsize_SpriteSplitterImageJPanel_8))
    (SpriteSplitterImageJPanel_8__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_8__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_8__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel_8__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (SpriteSplitterImageJPanel_8__u_spriteTypeJComboBoxActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SpriteSplitterImageJPanel_9 extends ActionListener
# jfield SpriteSplitterImageJPanel_9 jouter
# jouter SpriteSplitterImageJPanel_9 SpriteSplitterImageJPanel
# jsig SpriteSplitterImageJPanel_9__clinit -> i64
fn SpriteSplitterImageJPanel_9__clinit ()
    returning i64
    return 0:i64
# jsig SpriteSplitterImageJPanel_9__initFields i64 -> i64
fn SpriteSplitterImageJPanel_9__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteSplitterImageJPanel_9__new_1 i64 -> i64
fn SpriteSplitterImageJPanel_9__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SpriteSplitterImageJPanel_9) (deref jsize_SpriteSplitterImageJPanel_9))
    (SpriteSplitterImageJPanel_9__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterImageJPanel_9__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterImageJPanel_9__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn SpriteSplitterImageJPanel_9__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (SpriteSplitterImageJPanel_9__u_increaseWidthTextFieldActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

