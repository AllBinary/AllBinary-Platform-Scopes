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
# jclass ImageAnalysisResultsJPanel extends JPanel
# jfield ImageAnalysisResultsJPanel avgBlueJTextField avgGreenJTextField avgRedJTextField jComboBox1 jLabel1 jLabel10 jLabel11 jLabel12 jLabel13 jLabel2 jLabel3 jLabel4 jLabel5 jLabel6 jLabel7 jLabel8 jLabel9 matchingPixelsJTextField maxBlueJTextField maxGreenJTextField maxRedJTextField minBlueJTextField minGreenJTextField minRedJTextField percentMatchingJTextField totalPixelsJTextField
global ImageAnalysisResultsJPanel__sinit = 0:i64
# jsig ImageAnalysisResultsJPanel__clinit -> i64
fn ImageAnalysisResultsJPanel__clinit ()
    returning i64
    if ((deref ImageAnalysisResultsJPanel__sinit) != 0:i64)
        return 0:i64
    ImageAnalysisResultsJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ImageAnalysisResultsJPanel__initFields i64 -> i64
fn ImageAnalysisResultsJPanel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageAnalysisResultsJPanel__init_1 i64 i64 -> i64
fn ImageAnalysisResultsJPanel__init_1 (this p_imageAnalysisResultsArray)
    returning i64
    let this = (jI this)
    let p_imageAnalysisResultsArray = (jI p_imageAnalysisResultsArray)
    local l_imageAnalysisResultsArray : i64 = p_imageAnalysisResultsArray
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageAnalysisResults : i64 = (jr_aget (deref l_imageAnalysisResultsArray) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImageColorRangeResults_1__hO__xImageAnalysisResults this (deref l_imageAnalysisResults))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnalysisResultsJPanel__new_1 i64 -> i64
fn ImageAnalysisResultsJPanel__new_1 (p_imageAnalysisResultsArray)
    returning i64
    let p_imageAnalysisResultsArray = (jI p_imageAnalysisResultsArray)
    (ImageAnalysisResultsJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ImageAnalysisResultsJPanel) (deref jsize_ImageAnalysisResultsJPanel))
    (ImageAnalysisResultsJPanel__init_1 (deref this) p_imageAnalysisResultsArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageAnalysisResultsJPanel__m_initComponents_0 i64 -> i64
fn ImageAnalysisResultsJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ImageAnalysisResultsJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel3 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_percentMatchingJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_totalPixelsJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_matchingPixelsJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jComboBox1 this (JComboBox__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel4 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel5 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel6 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel7 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_avgRedJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_avgGreenJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_avgBlueJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_minGreenJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel8 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel9 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel10 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_minRedJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_minBlueJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel11 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel12 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_jLabel13 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_maxRedJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_maxGreenJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResultsJPanel__uset_maxBlueJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel1 this) (jr_str "Matching Pixels:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel2 this) (jr_str "Total Pixels:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel3 this) (jr_str "Percent Matching:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_percentMatchingJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_totalPixelsJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setModel_1__hO__xDefaultComboBoxModel (ImageAnalysisResultsJPanel__uget_jComboBox1 this) (DefaultComboBoxModel__new_1 (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (jgetf_ONE (CommonPhoneStrings__s_getInstance_0))) ja1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEnabled_1__hZ (ImageAnalysisResultsJPanel__uget_jComboBox1 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel4 this) (jr_str "Image:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel5 this) (jr_str "Average Red:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel6 this) (jr_str "Average Green:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel7 this) (jr_str "Average Blue:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_avgRedJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_avgGreenJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_avgBlueJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_minGreenJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel8 this) (jr_str "Min Red:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel9 this) (jr_str "Min Green:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel10 this) (jr_str "Min Blue:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_minRedJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_minBlueJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel11 this) (jr_str "Max Red:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel12 this) (jr_str "Max Green:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_jLabel13 this) (jr_str "Max Blue:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_maxRedJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_maxGreenJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageAnalysisResultsJPanel__uget_maxBlueJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel3 this)) (ImageAnalysisResultsJPanel__uget_jLabel2 this)) (ImageAnalysisResultsJPanel__uget_jLabel1 this)) (ImageAnalysisResultsJPanel__uget_jLabel5 this)) (ImageAnalysisResultsJPanel__uget_jLabel6 this)) (ImageAnalysisResultsJPanel__uget_jLabel7 this)) (ImageAnalysisResultsJPanel__uget_jLabel4 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_addComponent_4__hOUII (jm_addComponent_4__hOUIU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jComboBox1 this) (GroupLayout__sget_PREFERRED_SIZE) 81:i64 (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_avgBlueJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 81:i64 (Short__sget_MAX_VALUE)) (ImageAnalysisResultsJPanel__uget_avgGreenJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 81:i64 (Short__sget_MAX_VALUE)) (ImageAnalysisResultsJPanel__uget_avgRedJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 81:i64 (Short__sget_MAX_VALUE)) (ImageAnalysisResultsJPanel__uget_totalPixelsJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 81:i64 (Short__sget_MAX_VALUE)) (ImageAnalysisResultsJPanel__uget_percentMatchingJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 81:i64 (Short__sget_MAX_VALUE)) (ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 81:i64 (Short__sget_MAX_VALUE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel12 this)) (ImageAnalysisResultsJPanel__uget_jLabel13 this)) (ImageAnalysisResultsJPanel__uget_jLabel8 this)) (ImageAnalysisResultsJPanel__uget_jLabel9 this)) (ImageAnalysisResultsJPanel__uget_jLabel10 this)) (ImageAnalysisResultsJPanel__uget_jLabel11 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUIU (jm_addComponent_4__hOUIU (jm_addComponent_4__hOUIU (jm_addComponent_4__hOUIU (jm_addComponent_4__hOUIU (jm_addComponent_4__hOUIU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_minRedJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 82:i64 (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_maxGreenJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 82:i64 (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_minGreenJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 82:i64 (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_minBlueJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 82:i64 (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_maxRedJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 82:i64 (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_maxBlueJTextField this) (GroupLayout__sget_PREFERRED_SIZE) 82:i64 (GroupLayout__sget_PREFERRED_SIZE))) 18:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel4 this)) (ImageAnalysisResultsJPanel__uget_jComboBox1 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel1 this)) (ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_jLabel8 this)) (ImageAnalysisResultsJPanel__uget_minRedJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel2 this)) (ImageAnalysisResultsJPanel__uget_totalPixelsJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_jLabel9 this)) (ImageAnalysisResultsJPanel__uget_minGreenJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel3 this)) (ImageAnalysisResultsJPanel__uget_percentMatchingJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_jLabel10 this)) (ImageAnalysisResultsJPanel__uget_minBlueJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel5 this)) (ImageAnalysisResultsJPanel__uget_avgRedJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_jLabel11 this)) (ImageAnalysisResultsJPanel__uget_maxRedJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel6 this)) (ImageAnalysisResultsJPanel__uget_avgGreenJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_maxGreenJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_jLabel12 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageAnalysisResultsJPanel__uget_jLabel7 this)) (ImageAnalysisResultsJPanel__uget_avgBlueJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (ImageAnalysisResultsJPanel__uget_jLabel13 this)) (ImageAnalysisResultsJPanel__uget_maxBlueJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnalysisResultsJPanel__m_updateImageColorRangeResults_1__pO__xImageAnalysisResults i64 i64 -> i64
fn ImageAnalysisResultsJPanel__m_updateImageColorRangeResults_1__pO__xImageAnalysisResults (this p_imageAnalysisResults)
    returning i64
    let this = (jI this)
    let p_imageAnalysisResults = (jI p_imageAnalysisResults)
    local l_imageAnalysisResults : i64 = p_imageAnalysisResults
    local l_imageColorRangeResults : i64 = (jm_getImageColorRangeResults_0 (deref l_imageAnalysisResults))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField this) (jm_toString_0 (Long__new_1 (jm_getMatchingPixelsChecked_0 (deref l_imageColorRangeResults)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_totalPixelsJTextField this) (jm_toString_0 (Long__new_1 (jm_getTotalPixelsChecked_0 (deref l_imageColorRangeResults)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_percentMatchingJTextField this) (jm_toString_0 (Float__new_1 (jm_getPercent_0 (deref l_imageColorRangeResults)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageColorResults : i64 = (jm_getImageColorResults_0 (deref l_imageAnalysisResults))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_avgRedJTextField this) (jm_toString_0 (Float__new_1 (jm_getAvgRed_0 (jm_getColorAverage_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_avgGreenJTextField this) (jm_toString_0 (Float__new_1 (jm_getAvgGreen_0 (jm_getColorAverage_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_avgBlueJTextField this) (jm_toString_0 (Float__new_1 (jm_getAvgBlue_0 (jm_getColorAverage_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_minRedJTextField this) (jm_toString_0 (Long__new_1 (jm_getMinRed_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_minGreenJTextField this) (jm_toString_0 (Long__new_1 (jm_getMinGreen_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_minBlueJTextField this) (jm_toString_0 (Long__new_1 (jm_getMinBlue_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_maxRedJTextField this) (jm_toString_0 (Long__new_1 (jm_getMaxRed_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_maxGreenJTextField this) (jm_toString_0 (Long__new_1 (jm_getMaxGreen_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageAnalysisResultsJPanel__uget_maxBlueJTextField this) (jm_toString_0 (Long__new_1 (jm_getMaxBlue_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

