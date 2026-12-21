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
# jclass ImageToolJFrame extends JFrame implements FileJDialogListenerInterface
# jfield ImageToolJFrame logUtil commonStrings fileJDialog imageProcessorInput analysisActionJDialog analyzeJMenuItem blueJLabel colorRangeJLabel createStripImageJMenuItem fileJMenu generateSpriteSplitterMenuItem generateRotationMenuItem generateMirrorSpriteMenuItem generateRotationSpriteJMenuItem greenJLabel jPanel1 mainJMenuBar maxBlueJTextField maxGreenJTextField maxJLabel maxRedJTextField minBlueJTextField minGreenJTextField minJLabel minRedJTextField mirrorJMenuItem okJButton openImageJMenuItem processingJMenu redJLabel scaleImagesJMenuItem canvasImagesJMenuItem createIconImagesJMenuItem titleJLabel
global ImageToolJFrame__sinit = 0:i64
global ImageToolJFrame__sv_imageProcessorInputCompositeInterface = 0:i64
# jsig ImageToolJFrame__sget_imageProcessorInputCompositeInterface -> i64
fn ImageToolJFrame__sget_imageProcessorInputCompositeInterface ()
    returning i64
    (ImageToolJFrame__clinit)
    return (deref ImageToolJFrame__sv_imageProcessorInputCompositeInterface)
# jsig ImageToolJFrame__sset_imageProcessorInputCompositeInterface i64 -> i64
fn ImageToolJFrame__sset_imageProcessorInputCompositeInterface (v)
    returning i64
    let v = (jI v)
    (ImageToolJFrame__clinit)
    ImageToolJFrame__sv_imageProcessorInputCompositeInterface = v
    return v
# jsig ImageToolJFrame__clinit -> i64
fn ImageToolJFrame__clinit ()
    returning i64
    if ((deref ImageToolJFrame__sinit) != 0:i64)
        return 0:i64
    ImageToolJFrame__sinit = 1:i64
    (JFrame__clinit)
    return 0:i64
# jsig ImageToolJFrame__initFields i64 -> i64
fn ImageToolJFrame__initFields (this)
    returning i64
    let this = (jI this)
    (ImageToolJFrame__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__init_0 i64 -> i64
fn ImageToolJFrame__init_0 (this)
    returning i64
    let this = (jI this)
    (JFrame__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_2__hII this 640:i64 480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMaxRedJTextField_0 this) (jr_str "255"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMaxGreenJTextField_0 this) (jr_str "255"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMaxBlueJTextField_0 this) (jr_str "255"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMinRedJTextField_0 this) (jgetf_ZERO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMinGreenJTextField_0 this) (jgetf_ZERO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (jm_getMinBlueJTextField_0 this) (jgetf_ZERO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_fileJDialog this (FileJDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addFinishedListener_1__hO (ImageToolJFrame__uget_fileJDialog this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__new_0 -> i64
fn ImageToolJFrame__new_0 ()
    returning i64
    (ImageToolJFrame__clinit)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame) (deref jsize_ImageToolJFrame))
    (ImageToolJFrame__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame__m_initComponents_0 i64 -> i64
fn ImageToolJFrame__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ImageToolJFrame__uset_analysisActionJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_titleJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_colorRangeJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_redJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_minJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_maxJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_greenJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_blueJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_minRedJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_maxRedJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_maxGreenJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_minBlueJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_maxBlueJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_okJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_minGreenJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_jPanel1 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_mainJMenuBar this (JMenuBar__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_fileJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_openImageJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_processingJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_analyzeJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_generateSpriteSplitterMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_generateRotationMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_generateMirrorSpriteMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_generateRotationSpriteJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_createStripImageJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_mirrorJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_scaleImagesJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_canvasImagesJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__uset_createIconImagesJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (ImageToolJFrame__uget_analysisActionJDialog this) (Dimension__new_2 350:i64 250:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_titleJLabel this) (jr_str "              Color At Action Options            "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_colorRangeJLabel this) (jr_str "Color Range"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_redJLabel this) (jr_str "Red:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_minJLabel this) (jr_str "Minimum"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_maxJLabel this) (jr_str "Maximum"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_greenJLabel this) (jr_str "Green:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_blueJLabel this) (jr_str "Blue:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_okJButton this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_okJButton this) (ImageToolJFrame_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_analysisActionJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (ImageToolJFrame__uget_analysisActionJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (ImageToolJFrame__uget_analysisActionJDialog this)) (deref l_analysisActionJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_analysisActionJDialogLayout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_analysisActionJDialogLayout))) (jm_add_2__hUU (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_0 (jm_add_1__hU (jm_addPreferredGap_1__hU (jm_add_1__hU (jm_add_3__hIII (jm_add_1__hU (jm_createSequentialGroup_0 (deref l_analysisActionJDialogLayout)) (jm_add_1__hO__xJLabel (jm_add_1__hO__xJLabel (jm_add_1__hO__xJLabel (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_blueJLabel this)) (ImageToolJFrame__uget_greenJLabel this)) (ImageToolJFrame__uget_redJLabel this)) (ImageToolJFrame__uget_colorRangeJLabel this))) 29:i64 29:i64 29:i64) (jm_add_1__hU (jm_add_5__hUOUII (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (ImageToolJFrame__uget_minJLabel this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 58:i64 (Short__sget_MAX_VALUE)) (jm_add_2__hUO (jm_add_5__hUOUII (jm_add_2__hUO (jm_add_2__hUO (jm_createParallelGroup_2__hUZ (deref l_analysisActionJDialogLayout) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 0:i64) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (ImageToolJFrame__uget_minBlueJTextField this)) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (ImageToolJFrame__uget_minGreenJTextField this)) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (ImageToolJFrame__uget_minRedJTextField this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 42:i64 (Short__sget_MAX_VALUE)) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (ImageToolJFrame__uget_okJButton this)))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (jm_add_5__hUOUII (jm_add_2__hUU (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jm_addPreferredGap_3__hUII (jm_add_1__hU (jm_createSequentialGroup_0 (deref l_analysisActionJDialogLayout)) (jm_add_2__hUU (jm_add_2__hUO (jm_createParallelGroup_2__hUZ (deref l_analysisActionJDialogLayout) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 0:i64) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (ImageToolJFrame__uget_maxRedJTextField this)) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jm_add_1__hU (jm_add_3__hIII (jm_createSequentialGroup_0 (deref l_analysisActionJDialogLayout)) 1:i64 1:i64 1:i64) (jm_add_4__hOUIU (jm_add_1__hO__xJTextField (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_maxBlueJTextField this)) (ImageToolJFrame__uget_maxGreenJTextField this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 43:i64 (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop)))) 17:i64 (Short__sget_MAX_VALUE))) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (ImageToolJFrame__uget_maxJLabel this) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 61:i64 (Short__sget_MAX_VALUE))))) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jm_add_3__hIII (jm_add_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_analysisActionJDialogLayout)) (ImageToolJFrame__uget_titleJLabel this)) 25:i64 25:i64 25:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_analysisActionJDialogLayout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_2__hUI (jm_add_1__hO__xJButton (jm_add_3__hIII (jm_add_1__hU (jm_addPreferredGap_1__hU (jm_add_1__hU (jm_addPreferredGap_1__hU (jm_add_1__hU (jm_addPreferredGap_1__hU (jm_add_1__hU (jm_addPreferredGap_1__hU (jm_add_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_analysisActionJDialogLayout)) (ImageToolJFrame__uget_titleJLabel this)) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hO__xJLabel (jm_add_1__hO__xJLabel (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_BASELINE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_minJLabel this)) (ImageToolJFrame__uget_colorRangeJLabel this)) (ImageToolJFrame__uget_maxJLabel this))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hU (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_redJLabel this)) (jm_add_4__hOUUU (jm_add_4__hOUUU (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_BASELINE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_minRedJTextField this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_maxRedJTextField this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hU (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_greenJLabel this)) (jm_add_4__hOUUU (jm_add_4__hOUUU (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_BASELINE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_minGreenJTextField this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_maxGreenJTextField this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))))) (jgetf_RELATED (jgetf_LayoutStyle (jgetf_layout (org__sget_jdesktop))))) (jm_add_1__hU (jm_add_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_blueJLabel this)) (jm_add_4__hOUUU (jm_add_4__hOUUU (jm_createParallelGroup_1__hU (deref l_analysisActionJDialogLayout) (jgetf_BASELINE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_minBlueJTextField this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (ImageToolJFrame__uget_maxBlueJTextField this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))))) 16:i64 16:i64 16:i64) (ImageToolJFrame__uget_okJButton this)) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__u_setDefaultCloseOperation_1__hU this (WindowConstants__sget_EXIT_ON_CLOSE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (ImageToolJFrame__u_getContentPane_0 this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (ImageToolJFrame__uget_jPanel1 this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__u_getContentPane_0 this) (ImageToolJFrame__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_fileJMenu this) (jr_str "File"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_fileJMenu this) (ImageToolJFrame_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_openImageJMenuItem this) (jr_str "Open"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_openImageJMenuItem this) (ImageToolJFrame_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_fileJMenu this) (ImageToolJFrame__uget_openImageJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_mainJMenuBar this) (ImageToolJFrame__uget_fileJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_processingJMenu this) (jr_str "Processing"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_analyzeJMenuItem this) (jr_str "Image Analyze"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_analyzeJMenuItem this) (ImageToolJFrame_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_analyzeJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_generateMirrorSpriteMenuItem this) (jr_str "Mirror Sprite Generator"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_generateMirrorSpriteMenuItem this) (ImageToolJFrame_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_generateMirrorSpriteMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_generateRotationSpriteJMenuItem this) (jr_str "Rotation Sprite Generator"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_generateRotationSpriteJMenuItem this) (ImageToolJFrame_7__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_generateRotationSpriteJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_generateSpriteSplitterMenuItem this) (jr_str "Sprite Splitter Generator"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_generateSpriteSplitterMenuItem this) (ImageToolJFrame_8__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_generateSpriteSplitterMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_generateRotationMenuItem this) (jr_str "Rotate Image Generator"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_generateRotationMenuItem this) (ImageToolJFrame_9__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_generateRotationMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_createStripImageJMenuItem this) (jr_str "Multi Image Unifier"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_createStripImageJMenuItem this) (ImageToolJFrame_10__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_createStripImageJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_mirrorJMenuItem this) (jr_str "Mirror Image(s)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_mirrorJMenuItem this) (ImageToolJFrame_11__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_mirrorJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_scaleImagesJMenuItem this) (jr_str "Scale Image(s)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_scaleImagesJMenuItem this) (ImageToolJFrame_12__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_scaleImagesJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_canvasImagesJMenuItem this) (jr_str "Canvas Image(s)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_canvasImagesJMenuItem this) (ImageToolJFrame_13__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_canvasImagesJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageToolJFrame__uget_createIconImagesJMenuItem this) (jr_str "Create Icon Image(s)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageToolJFrame__uget_createIconImagesJMenuItem this) (ImageToolJFrame_14__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_processingJMenu this) (ImageToolJFrame__uget_createIconImagesJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ImageToolJFrame__uget_mainJMenuBar this) (ImageToolJFrame__uget_processingJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__u_setJMenuBar_1__hO this (ImageToolJFrame__uget_mainJMenuBar this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame__u_pack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_createStripImageJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_createStripImageJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_imageUnifierJPanel : i64 = (ImageUnifierJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xImageUnifierJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_imageUnifierJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_imageUnifierJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "createStripImageJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_okJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_okJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "okJButtonActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_imageAnalysisResultsArray : i64 = (jm_process_2__hUO (ImageAnalysis__s_getInstance_0) (jm_getBufferedImageArray_0 (ImageToolJFrame__uget_imageProcessorInput this)) (jm_getColorRangeInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xImageAnalysisResultsJPanel (ImageToolJFrame__uget_jPanel1 this) (ImageAnalysisResultsJPanel__new_1 (deref l_imageAnalysisResultsArray)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (ImageToolJFrame__uget_analysisActionJDialog this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface 0:i64)
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "okJButtonActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_processingJMenuActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_processingJMenuActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig ImageToolJFrame__m_openImageJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_openImageJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "openImageJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (ImageToolJFrame__uget_fileJDialog this) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "openImageJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_onFiles_1__pA__xFileA i64 i64 -> i64
fn ImageToolJFrame__m_onFiles_1__pA__xFileA (this p_files)
    returning i64
    let this = (jI this)
    let p_files = (jI p_files)
    local l_files : i64 = p_files
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_concat (jr_concat (jr_str "Reading ") (jr_strOfLong (jr_alen (deref l_files)))) (jr_str " files.")) this (jr_str "onFiles"))
        if ((deref jexc) != 0:i64)
            break;
        (Arrays__s_sort_2__hAO__xFileA_Comparator (deref l_files) (ImageToolJFrame_15__new_1 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImageArray : i64 = (jr_newArray (jr_alen (deref l_files)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N82111 : bool = true
        loop ()
            if (not (deref jfirst_N82111))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N82111 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_files))))))
                break;
            (jr_aset (deref l_bufferedImageArray) (deref l_index) (ImageIO__s_read_1__hO (jr_aget (deref l_files) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jr_aget (deref l_bufferedImageArray) (deref l_index)) == 0:i64)))
                (jthrow (Exception__new_1 (jr_concat (jr_str "Unable to read file: ") (jr_strOf (jm_getPath_0 (jr_aget (deref l_files) (deref l_index)))))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__uset_imageProcessorInput this (ImageProcessorInput__new_2 (deref l_files) (deref l_bufferedImageArray)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (ImageToolJFrame__uget_fileJDialog this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((ImageToolJFrame__sget_imageProcessorInputCompositeInterface) != 0:i64)))
            (jm_setImageProcessorInput_1__hO (ImageToolJFrame__sget_imageProcessorInputCompositeInterface) (ImageToolJFrame__uget_imageProcessorInput this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "onFiles") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_fileJMenuActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_fileJMenuActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig ImageToolJFrame__m_analyzeJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_analyzeJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "analyzeJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (ImageToolJFrame__uget_analysisActionJDialog this) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "analyzeJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_generateRotationSpriteJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_generateRotationSpriteJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "generateRotationSpriteJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_spriteImageJPanel : i64 = (RotationSpriteImageJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xRotationSpriteImageJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_spriteImageJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_spriteImageJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "generateRotationSpriteJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_generateSpriteSplitterMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_generateSpriteSplitterMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "generateRotationSpriteJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_imageJPanel : i64 = (SpriteSplitterImageJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xSpriteSplitterImageJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_imageJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_imageJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "generateRotationMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_generateRotationMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_generateRotationMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "generateRotationSpriteJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_rotationImageJPanel : i64 = (RotationImageJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xRotationImageJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_rotationImageJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_rotationImageJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "generateRotationMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_scaleImagesJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_scaleImagesJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jgetf_START (ImageToolJFrame__uget_commonStrings this)) this (jr_str "scaleImagesJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_resizeImageJPanel : i64 = (ResizeImageJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xResizeImageJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_resizeImageJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_resizeImageJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "scaleImagesJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_createIconsJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_createIconsJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jgetf_START (ImageToolJFrame__uget_commonStrings this)) this (jr_str "createIconsJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_createIconImagesJPanel : i64 = (CreateIconImagesJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xCreateIconImagesJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_createIconImagesJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_createIconImagesJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "scaleImagesJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_canvasImagesJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_canvasImagesJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jgetf_START (ImageToolJFrame__uget_commonStrings this)) this (jr_str "canvasImagesJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_resizeImageJPanel : i64 = (CanvasImageJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xCanvasImageJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_resizeImageJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_resizeImageJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "scaleImagesJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_generateMirrorSpriteMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_generateMirrorSpriteMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "generateMirrorSpriteJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_spriteImageJPanel : i64 = (MirrorSpriteImageJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xMirrorSpriteImageJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_spriteImageJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_spriteImageJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "generateMirrorSpriteJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_mirrorJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame__m_mirrorJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (ImageToolJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "generateMirrorJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        local l_mirrorImageJPanel : i64 = (MirrorImageJPanel__new_1 (ImageToolJFrame__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAll_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xMirrorImageJPanel (ImageToolJFrame__uget_jPanel1 this) (deref l_mirrorImageJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateUI_0 (ImageToolJFrame__uget_jPanel1 this))
        if ((deref jexc) != 0:i64)
            break;
        (ImageToolJFrame__sset_imageProcessorInputCompositeInterface (deref l_mirrorImageJPanel))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageToolJFrame__uget_logUtil this) (jgetf_EXCEPTION (ImageToolJFrame__uget_commonStrings this)) this (jr_str "generateMirrorJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageToolJFrame__m_getColorRangeInterface_0 i64 -> i64
fn ImageToolJFrame__m_getColorRangeInterface_0 (this)
    returning i64
    let this = (jI this)
    local l_colorRangeInterface : i64 = (ColorRange__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinRed_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__new_1 (jm_getText_0 (jm_getMinRedJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxRed_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__new_1 (jm_getText_0 (jm_getMaxRedJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinGreen_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__new_1 (jm_getText_0 (jm_getMinGreenJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxGreen_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__new_1 (jm_getText_0 (jm_getMaxGreenJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinBlue_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__new_1 (jm_getText_0 (jm_getMinBlueJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxBlue_1__hI (deref l_colorRangeInterface) (jm_intValue_0 (Integer__new_1 (jm_getText_0 (jm_getMaxBlueJTextField_0 this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_colorRangeInterface)
# jsig ImageToolJFrame__m_getMaxBlueJTextField_0 i64 -> i64
fn ImageToolJFrame__m_getMaxBlueJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ImageToolJFrame__uget_maxBlueJTextField this)
# jsig ImageToolJFrame__m_setMaxBlueJTextField_1__pO__xJTextField i64 i64 -> i64
fn ImageToolJFrame__m_setMaxBlueJTextField_1__pO__xJTextField (this p_maxBlueJTextField)
    returning i64
    let this = (jI this)
    let p_maxBlueJTextField = (jI p_maxBlueJTextField)
    local l_maxBlueJTextField : i64 = p_maxBlueJTextField
    (ImageToolJFrame__uset_maxBlueJTextField this (ImageToolJFrame__uget_maxBlueJTextField this))
    return 0:i64
# jsig ImageToolJFrame__m_getMaxGreenJTextField_0 i64 -> i64
fn ImageToolJFrame__m_getMaxGreenJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ImageToolJFrame__uget_maxGreenJTextField this)
# jsig ImageToolJFrame__m_setMaxGreenJTextField_1__pO__xJTextField i64 i64 -> i64
fn ImageToolJFrame__m_setMaxGreenJTextField_1__pO__xJTextField (this p_maxGreenJTextField)
    returning i64
    let this = (jI this)
    let p_maxGreenJTextField = (jI p_maxGreenJTextField)
    local l_maxGreenJTextField : i64 = p_maxGreenJTextField
    (ImageToolJFrame__uset_maxGreenJTextField this (ImageToolJFrame__uget_maxGreenJTextField this))
    return 0:i64
# jsig ImageToolJFrame__m_getMaxRedJTextField_0 i64 -> i64
fn ImageToolJFrame__m_getMaxRedJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ImageToolJFrame__uget_maxRedJTextField this)
# jsig ImageToolJFrame__m_setMaxRedJTextField_1__pO__xJTextField i64 i64 -> i64
fn ImageToolJFrame__m_setMaxRedJTextField_1__pO__xJTextField (this p_maxRedJTextField)
    returning i64
    let this = (jI this)
    let p_maxRedJTextField = (jI p_maxRedJTextField)
    local l_maxRedJTextField : i64 = p_maxRedJTextField
    (ImageToolJFrame__uset_maxRedJTextField this (ImageToolJFrame__uget_maxRedJTextField this))
    return 0:i64
# jsig ImageToolJFrame__m_getMinBlueJTextField_0 i64 -> i64
fn ImageToolJFrame__m_getMinBlueJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ImageToolJFrame__uget_minBlueJTextField this)
# jsig ImageToolJFrame__m_setMinBlueJTextField_1__pO__xJTextField i64 i64 -> i64
fn ImageToolJFrame__m_setMinBlueJTextField_1__pO__xJTextField (this p_minBlueJTextField)
    returning i64
    let this = (jI this)
    let p_minBlueJTextField = (jI p_minBlueJTextField)
    local l_minBlueJTextField : i64 = p_minBlueJTextField
    (ImageToolJFrame__uset_minBlueJTextField this (ImageToolJFrame__uget_minBlueJTextField this))
    return 0:i64
# jsig ImageToolJFrame__m_getMinGreenJTextField_0 i64 -> i64
fn ImageToolJFrame__m_getMinGreenJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ImageToolJFrame__uget_minGreenJTextField this)
# jsig ImageToolJFrame__m_setMinGreenJTextField_1__pO__xJTextField i64 i64 -> i64
fn ImageToolJFrame__m_setMinGreenJTextField_1__pO__xJTextField (this p_minGreenJTextField)
    returning i64
    let this = (jI this)
    let p_minGreenJTextField = (jI p_minGreenJTextField)
    local l_minGreenJTextField : i64 = p_minGreenJTextField
    (ImageToolJFrame__uset_minGreenJTextField this (ImageToolJFrame__uget_minGreenJTextField this))
    return 0:i64
# jsig ImageToolJFrame__m_getMinRedJTextField_0 i64 -> i64
fn ImageToolJFrame__m_getMinRedJTextField_0 (this)
    returning i64
    let this = (jI this)
    return (ImageToolJFrame__uget_minRedJTextField this)
# jsig ImageToolJFrame__m_setMinRedJTextField_1__pO__xJTextField i64 i64 -> i64
fn ImageToolJFrame__m_setMinRedJTextField_1__pO__xJTextField (this p_minRedJTextField)
    returning i64
    let this = (jI this)
    let p_minRedJTextField = (jI p_minRedJTextField)
    local l_minRedJTextField : i64 = p_minRedJTextField
    (ImageToolJFrame__uset_minRedJTextField this (ImageToolJFrame__uget_minRedJTextField this))
    return 0:i64
# jclass ImageToolJFrame_1 extends ActionListener
# jfield ImageToolJFrame_1 jouter
# jouter ImageToolJFrame_1 ImageToolJFrame
# jsig ImageToolJFrame_1__clinit -> i64
fn ImageToolJFrame_1__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_1__initFields i64 -> i64
fn ImageToolJFrame_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_1__new_1 i64 -> i64
fn ImageToolJFrame_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_1) (deref jsize_ImageToolJFrame_1))
    (ImageToolJFrame_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_1__u_okJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_2 extends ActionListener
# jfield ImageToolJFrame_2 jouter
# jouter ImageToolJFrame_2 ImageToolJFrame
# jsig ImageToolJFrame_2__clinit -> i64
fn ImageToolJFrame_2__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_2__initFields i64 -> i64
fn ImageToolJFrame_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_2__new_1 i64 -> i64
fn ImageToolJFrame_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_2) (deref jsize_ImageToolJFrame_2))
    (ImageToolJFrame_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_2__u_fileJMenuActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_3 extends ActionListener
# jfield ImageToolJFrame_3 jouter
# jouter ImageToolJFrame_3 ImageToolJFrame
# jsig ImageToolJFrame_3__clinit -> i64
fn ImageToolJFrame_3__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_3__initFields i64 -> i64
fn ImageToolJFrame_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_3__new_1 i64 -> i64
fn ImageToolJFrame_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_3) (deref jsize_ImageToolJFrame_3))
    (ImageToolJFrame_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_3__u_openImageJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_4 extends ActionListener
# jfield ImageToolJFrame_4 jouter
# jouter ImageToolJFrame_4 ImageToolJFrame
# jsig ImageToolJFrame_4__clinit -> i64
fn ImageToolJFrame_4__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_4__initFields i64 -> i64
fn ImageToolJFrame_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_4__new_1 i64 -> i64
fn ImageToolJFrame_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_4) (deref jsize_ImageToolJFrame_4))
    (ImageToolJFrame_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_4__u_processingJMenuActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_5 extends ActionListener
# jfield ImageToolJFrame_5 jouter
# jouter ImageToolJFrame_5 ImageToolJFrame
# jsig ImageToolJFrame_5__clinit -> i64
fn ImageToolJFrame_5__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_5__initFields i64 -> i64
fn ImageToolJFrame_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_5__new_1 i64 -> i64
fn ImageToolJFrame_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_5) (deref jsize_ImageToolJFrame_5))
    (ImageToolJFrame_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_5__u_analyzeJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_6 extends ActionListener
# jfield ImageToolJFrame_6 jouter
# jouter ImageToolJFrame_6 ImageToolJFrame
# jsig ImageToolJFrame_6__clinit -> i64
fn ImageToolJFrame_6__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_6__initFields i64 -> i64
fn ImageToolJFrame_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_6__new_1 i64 -> i64
fn ImageToolJFrame_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_6) (deref jsize_ImageToolJFrame_6))
    (ImageToolJFrame_6__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_6__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_6__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_6__u_generateMirrorSpriteMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_7 extends ActionListener
# jfield ImageToolJFrame_7 jouter
# jouter ImageToolJFrame_7 ImageToolJFrame
# jsig ImageToolJFrame_7__clinit -> i64
fn ImageToolJFrame_7__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_7__initFields i64 -> i64
fn ImageToolJFrame_7__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_7__new_1 i64 -> i64
fn ImageToolJFrame_7__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_7) (deref jsize_ImageToolJFrame_7))
    (ImageToolJFrame_7__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_7__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_7__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_7__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_7__u_generateRotationSpriteJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_8 extends ActionListener
# jfield ImageToolJFrame_8 jouter
# jouter ImageToolJFrame_8 ImageToolJFrame
# jsig ImageToolJFrame_8__clinit -> i64
fn ImageToolJFrame_8__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_8__initFields i64 -> i64
fn ImageToolJFrame_8__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_8__new_1 i64 -> i64
fn ImageToolJFrame_8__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_8) (deref jsize_ImageToolJFrame_8))
    (ImageToolJFrame_8__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_8__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_8__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_8__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_8__u_generateSpriteSplitterMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_9 extends ActionListener
# jfield ImageToolJFrame_9 jouter
# jouter ImageToolJFrame_9 ImageToolJFrame
# jsig ImageToolJFrame_9__clinit -> i64
fn ImageToolJFrame_9__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_9__initFields i64 -> i64
fn ImageToolJFrame_9__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_9__new_1 i64 -> i64
fn ImageToolJFrame_9__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_9) (deref jsize_ImageToolJFrame_9))
    (ImageToolJFrame_9__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_9__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_9__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_9__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_9__u_generateRotationMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_10 extends ActionListener
# jfield ImageToolJFrame_10 jouter
# jouter ImageToolJFrame_10 ImageToolJFrame
# jsig ImageToolJFrame_10__clinit -> i64
fn ImageToolJFrame_10__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_10__initFields i64 -> i64
fn ImageToolJFrame_10__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_10__new_1 i64 -> i64
fn ImageToolJFrame_10__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_10) (deref jsize_ImageToolJFrame_10))
    (ImageToolJFrame_10__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_10__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_10__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_10__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_10__u_createStripImageJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_11 extends ActionListener
# jfield ImageToolJFrame_11 jouter
# jouter ImageToolJFrame_11 ImageToolJFrame
# jsig ImageToolJFrame_11__clinit -> i64
fn ImageToolJFrame_11__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_11__initFields i64 -> i64
fn ImageToolJFrame_11__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_11__new_1 i64 -> i64
fn ImageToolJFrame_11__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_11) (deref jsize_ImageToolJFrame_11))
    (ImageToolJFrame_11__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_11__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_11__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_11__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_11__u_mirrorJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_12 extends ActionListener
# jfield ImageToolJFrame_12 jouter
# jouter ImageToolJFrame_12 ImageToolJFrame
# jsig ImageToolJFrame_12__clinit -> i64
fn ImageToolJFrame_12__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_12__initFields i64 -> i64
fn ImageToolJFrame_12__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_12__new_1 i64 -> i64
fn ImageToolJFrame_12__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_12) (deref jsize_ImageToolJFrame_12))
    (ImageToolJFrame_12__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_12__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_12__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_12__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_12__u_scaleImagesJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_13 extends ActionListener
# jfield ImageToolJFrame_13 jouter
# jouter ImageToolJFrame_13 ImageToolJFrame
# jsig ImageToolJFrame_13__clinit -> i64
fn ImageToolJFrame_13__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_13__initFields i64 -> i64
fn ImageToolJFrame_13__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_13__new_1 i64 -> i64
fn ImageToolJFrame_13__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_13) (deref jsize_ImageToolJFrame_13))
    (ImageToolJFrame_13__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_13__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_13__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_13__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_13__u_canvasImagesJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_14 extends ActionListener
# jfield ImageToolJFrame_14 jouter
# jouter ImageToolJFrame_14 ImageToolJFrame
# jsig ImageToolJFrame_14__clinit -> i64
fn ImageToolJFrame_14__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_14__initFields i64 -> i64
fn ImageToolJFrame_14__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_14__new_1 i64 -> i64
fn ImageToolJFrame_14__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_14) (deref jsize_ImageToolJFrame_14))
    (ImageToolJFrame_14__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_14__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_14__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageToolJFrame_14__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageToolJFrame_14__u_createIconsJMenuItemActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageToolJFrame_15 extends Comparator
# jfield ImageToolJFrame_15 jouter
# jouter ImageToolJFrame_15 ImageToolJFrame
# jsig ImageToolJFrame_15__clinit -> i64
fn ImageToolJFrame_15__clinit ()
    returning i64
    return 0:i64
# jsig ImageToolJFrame_15__initFields i64 -> i64
fn ImageToolJFrame_15__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageToolJFrame_15__new_1 i64 -> i64
fn ImageToolJFrame_15__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageToolJFrame_15) (deref jsize_ImageToolJFrame_15))
    (ImageToolJFrame_15__uset_jouter (deref this) p_jouter)
    (Comparator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageToolJFrame_15__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageToolJFrame_15__m_compare_2__pOO__xFile_File i64 i64 i64 -> i64
fn ImageToolJFrame_15__m_compare_2__pOO__xFile_File (this p_file1 p_file2)
    returning i64
    let this = (jI this)
    let p_file1 = (jI p_file1)
    let p_file2 = (jI p_file2)
    local l_file1 : i64 = p_file1
    local l_file2 : i64 = p_file2
    local l_fileNameIndexValue1 : i64 = (ImageToolJFrame_15__u_extractIndexNumberIfAnyFromFileName_1__hS this (jm_getName_0 (deref l_file1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileNameIndexValue2 : i64 = (ImageToolJFrame_15__u_extractIndexNumberIfAnyFromFileName_1__hS this (jm_getName_0 (deref l_file2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji ((deref l_fileNameIndexValue1) - (deref l_fileNameIndexValue2)))
# jsig ImageToolJFrame_15__m_extractIndexNumberIfAnyFromFileName_1__pS i64 i64 -> i64
fn ImageToolJFrame_15__m_extractIndexNumberIfAnyFromFileName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_i : i64 = 0:i64
    loop ()
        local l_start : i64 = (ji ((String__m_lastIndexOfChar_1 (deref l_name) 95:i64) + 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        local l_end : i64 = (String__m_lastIndexOfChar_1 (deref l_name) 46:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_number : i64 = (jm_substring_2__hII (deref l_name) (deref l_start) (deref l_end))
        if ((deref jexc) != 0:i64)
            break;
        l_i = (Integer__s_parseInt_1__hS (deref l_number))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        l_i = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_i)

