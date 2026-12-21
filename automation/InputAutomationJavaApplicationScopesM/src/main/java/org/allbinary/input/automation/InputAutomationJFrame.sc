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
# jpackage org.allbinary.input.automation
# jclass InputAutomationJFrame extends JFrame implements InputAutomationConfigurationModuleChangeListener InputAutomationRobotChangeListener HelpSetListener
# jfield InputAutomationJFrame logUtil commonStrings inputAutomationModuleConfigurations inputAutomationModuleFactory inputAutomationModuleInterface runnableInterface thread helpSet uri aboutJMenuItem automationModuleConfigurationJPanel gameRobotJTabbedPane helpJMenuItem inputAutomationModuleJList inputAutomationModuleJPanel jScrollPane1 mainJMenuBar modulesJMenuItem noModuleSelectedJDialog noModuleSelectedJLabel optionsJMenu processingJMenu startJMenuItem stopJMenuItem stopOnFocusJCheckBoxMenuItem subscriptionJMenuItem toolsJMenu updatesJMenuItem
global InputAutomationJFrame__sinit = 0:i64
global InputAutomationJFrame__sv_INPUTAUTOMATION_JFRAME = 0:i64
# jsig InputAutomationJFrame__sget_INPUTAUTOMATION_JFRAME -> i64
fn InputAutomationJFrame__sget_INPUTAUTOMATION_JFRAME ()
    returning i64
    (InputAutomationJFrame__clinit)
    return (deref InputAutomationJFrame__sv_INPUTAUTOMATION_JFRAME)
# jsig InputAutomationJFrame__sset_INPUTAUTOMATION_JFRAME i64 -> i64
fn InputAutomationJFrame__sset_INPUTAUTOMATION_JFRAME (v)
    returning i64
    let v = (jI v)
    (InputAutomationJFrame__clinit)
    InputAutomationJFrame__sv_INPUTAUTOMATION_JFRAME = v
    return v
# jsig InputAutomationJFrame__clinit -> i64
fn InputAutomationJFrame__clinit ()
    returning i64
    if ((deref InputAutomationJFrame__sinit) != 0:i64)
        return 0:i64
    InputAutomationJFrame__sinit = 1:i64
    (JFrame__clinit)
    return 0:i64
# jsig InputAutomationJFrame__initFields i64 -> i64
fn InputAutomationJFrame__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationJFrame__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_inputAutomationModuleConfigurations this (InputAutomationModuleConfigurations__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_uri this (URI__new_1 (jr_str "http://geocities.com/allbinary/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__init_0 i64 -> i64
fn InputAutomationJFrame__init_0 (this)
    returning i64
    let this = (jI this)
    (JFrame__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_url : i64 = (jm_getResource_1__hS (jr_classNameOf this) (jr_str "/help/Help.hs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_concat (jr_str "URL: ") (jr_strOf (deref l_url))) this (jgetf_CONSTRUCTOR (InputAutomationJFrame__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_helpSet this (jm_getHelpSet_1__hO__xURL (JavaHelpUtil__s_getInstance_0) (deref l_url)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_url = (jm_getResource_1__hS (jr_classNameOf this) (jr_str "/resources/allbinaryicon8bit.jpg"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageIcon : i64 = (ImageIcon__new_1 (deref l_url))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setIconImage_1__hU this (jm_getImage_0 (deref l_imageIcon)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__new_0 -> i64
fn InputAutomationJFrame__new_0 ()
    returning i64
    (InputAutomationJFrame__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame) (deref jsize_InputAutomationJFrame))
    (InputAutomationJFrame__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame__m_helpSetAdded_1__pO__xHelpSetEvent i64 i64 -> i64
fn InputAutomationJFrame__m_helpSetAdded_1__pO__xHelpSetEvent (this p_helpSetEvent)
    returning i64
    let this = (jI this)
    let p_helpSetEvent = (jI p_helpSetEvent)
    local l_helpSetEvent : i64 = p_helpSetEvent
    (jm_add_1__hU (InputAutomationJFrame__uget_helpSet this) (jm_getHelpSet_0 (deref l_helpSetEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_helpSetRemoved_1__pO__xHelpSetEvent i64 i64 -> i64
fn InputAutomationJFrame__m_helpSetRemoved_1__pO__xHelpSetEvent (this p_helpSetEvent)
    returning i64
    let this = (jI this)
    let p_helpSetEvent = (jI p_helpSetEvent)
    local l_helpSetEvent : i64 = p_helpSetEvent
    (jm_remove_1__hU (InputAutomationJFrame__uget_helpSet this) (jm_getHelpSet_0 (deref l_helpSetEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_init_0 i64 -> i64
fn InputAutomationJFrame__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_inputAutomationConfigurationFactory : i64 = (InputAutomationConfigurationFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hU (deref l_inputAutomationConfigurationFactory) (InputAutomationClientInformationFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationModuleConfigurationList : i64 = (jm_getInputAutomationModuleConfigurationList_0 (jgetf_inputAutomationConfiguration (deref l_inputAutomationConfigurationFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputAutomationModuleConfigurationList) == 0:i64)))
        _;
    else
        (InputAutomationJFrame__uset_inputAutomationModuleConfigurations this (InputAutomationModuleConfigurations__new_1 (deref l_inputAutomationModuleConfigurationList)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (InputAutomationJFrame__uset_inputAutomationModuleFactory this (InputAutomationModuleFactoryFactory__new_2 (InputAutomationJFrame__uget_inputAutomationModuleConfigurations this) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_execute_0 (JListSwingWorker__new_2 (InputAutomationJFrame__uget_inputAutomationModuleJList this) (jm_getListModel_0 (InputAutomationJFrame__uget_inputAutomationModuleFactory this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEnabledAt_2__hIZ (InputAutomationJFrame__uget_gameRobotJTabbedPane this) 1:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedIndex_1__hI (InputAutomationJFrame__uget_gameRobotJTabbedPane this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_initComponents_0 i64 -> i64
fn InputAutomationJFrame__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (InputAutomationJFrame__uset_noModuleSelectedJDialog this (JDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_noModuleSelectedJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_gameRobotJTabbedPane this (JTabbedPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_inputAutomationModuleJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_jScrollPane1 this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_inputAutomationModuleJList this (JList__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_automationModuleConfigurationJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_mainJMenuBar this (JMenuBar__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_processingJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_startJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_stopJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_optionsJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_stopOnFocusJCheckBoxMenuItem this (JCheckBoxMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_toolsJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_helpJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_updatesJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_subscriptionJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_modulesJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__uset_aboutJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (InputAutomationJFrame__uget_noModuleSelectedJDialog this) (Dimension__new_2 200:i64 100:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_noModuleSelectedJLabel this) (jr_str "Please Select A Module"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_noModuleSelectedJDialogLayout : i64 = (GroupLayout__new_1 (jm_getContentPane_0 (InputAutomationJFrame__uget_noModuleSelectedJDialog this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (jm_getContentPane_0 (InputAutomationJFrame__uget_noModuleSelectedJDialog this)) (deref l_noModuleSelectedJDialogLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_noModuleSelectedJDialogLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_noModuleSelectedJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hUI (jm_addComponent_1__hO__xJLabel (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_noModuleSelectedJDialogLayout))) (InputAutomationJFrame__uget_noModuleSelectedJLabel this)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_noModuleSelectedJDialogLayout) (jm_addComponent_5__hOUUII (jm_createParallelGroup_1__hU (deref l_noModuleSelectedJDialogLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (InputAutomationJFrame__uget_noModuleSelectedJLabel this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 48:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__u_setDefaultCloseOperation_1__hU this (WindowConstants__sget_EXIT_ON_CLOSE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension this (Dimension__new_2 325:i64 215:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__u_setResizable_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__u_addWindowFocusListener_1__hO__xWindowFocusListener this (InputAutomationJFrame_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__u_addFocusListener_1__hO__xFocusAdapter this (InputAutomationJFrame_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (InputAutomationJFrame__uget_gameRobotJTabbedPane this) (Dimension__new_2 320:i64 200:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (InputAutomationJFrame__uget_inputAutomationModuleJList this) (Dimension__new_2 200:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListSelectionListener_1__hO__xListSelectionListener (InputAutomationJFrame__uget_inputAutomationModuleJList this) (InputAutomationJFrame_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setViewportView_1__hO (InputAutomationJFrame__uget_jScrollPane1 this) (InputAutomationJFrame__uget_inputAutomationModuleJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationModuleJPanelLayout : i64 = (GroupLayout__new_1 (InputAutomationJFrame__uget_inputAutomationModuleJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (InputAutomationJFrame__uget_inputAutomationModuleJPanel this) (deref l_inputAutomationModuleJPanelLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_inputAutomationModuleJPanelLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_inputAutomationModuleJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addComponent_4__hOUIU (jm_createSequentialGroup_0 (deref l_inputAutomationModuleJPanelLayout)) (InputAutomationJFrame__uget_jScrollPane1 this) (GroupLayout__sget_PREFERRED_SIZE) 199:i64 (GroupLayout__sget_PREFERRED_SIZE)) 367:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_inputAutomationModuleJPanelLayout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_inputAutomationModuleJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hUI (jm_addComponent_4__hOUIU (jm_createSequentialGroup_0 (deref l_inputAutomationModuleJPanelLayout)) (InputAutomationJFrame__uget_jScrollPane1 this) (GroupLayout__sget_PREFERRED_SIZE) 330:i64 (GroupLayout__sget_PREFERRED_SIZE)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addTab_2__hSO__xString_JPanel (InputAutomationJFrame__uget_gameRobotJTabbedPane this) (jr_str "Modules") (InputAutomationJFrame__uget_inputAutomationModuleJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_automationModuleConfigurationJPanelLayout : i64 = (GroupLayout__new_1 (InputAutomationJFrame__uget_automationModuleConfigurationJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (InputAutomationJFrame__uget_automationModuleConfigurationJPanel this) (deref l_automationModuleConfigurationJPanelLayout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_automationModuleConfigurationJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_automationModuleConfigurationJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 566:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_automationModuleConfigurationJPanelLayout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_automationModuleConfigurationJPanelLayout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 334:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addTab_2__hSO__xString_JPanel (InputAutomationJFrame__uget_gameRobotJTabbedPane this) (jr_str "Configuration") (InputAutomationJFrame__uget_automationModuleConfigurationJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_processingJMenu this) (jr_str "Processing"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setToolTipText_1__hS (InputAutomationJFrame__uget_processingJMenu this) (jr_str "Set module processing state"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_startJMenuItem this) (jgetf_START (InputAutomationJFrame__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_startJMenuItem this) (InputAutomationJFrame_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_processingJMenu this) (InputAutomationJFrame__uget_startJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_stopJMenuItem this) (jr_str "Stop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_stopJMenuItem this) (InputAutomationJFrame_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_processingJMenu this) (InputAutomationJFrame__uget_stopJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_mainJMenuBar this) (InputAutomationJFrame__uget_processingJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_optionsJMenu this) (jr_str "Options"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_optionsJMenu this) (InputAutomationJFrame_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelected_1__hZ (InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEnabled_1__hZ (InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLabel_1__hS (InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem this) (jr_str "Stop Module On Focus"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem this) (InputAutomationJFrame_7__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_optionsJMenu this) (InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_mainJMenuBar this) (InputAutomationJFrame__uget_optionsJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_toolsJMenu this) (jr_str "Help"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_helpJMenuItem this) (jr_str "Help"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_helpJMenuItem this) (InputAutomationJFrame_8__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_toolsJMenu this) (InputAutomationJFrame__uget_helpJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_updatesJMenuItem this) (jr_str "Updates"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_updatesJMenuItem this) (InputAutomationJFrame_9__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_toolsJMenu this) (InputAutomationJFrame__uget_updatesJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_subscriptionJMenuItem this) (jr_str "Subscription"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_subscriptionJMenuItem this) (InputAutomationJFrame_10__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_toolsJMenu this) (InputAutomationJFrame__uget_subscriptionJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_modulesJMenuItem this) (jr_str "Module Manager"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_modulesJMenuItem this) (InputAutomationJFrame_11__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_toolsJMenu this) (InputAutomationJFrame__uget_modulesJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (InputAutomationJFrame__uget_aboutJMenuItem this) (jr_str "About"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (InputAutomationJFrame__uget_aboutJMenuItem this) (InputAutomationJFrame_12__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_toolsJMenu this) (InputAutomationJFrame__uget_aboutJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (InputAutomationJFrame__uget_mainJMenuBar this) (InputAutomationJFrame__uget_toolsJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__u_setJMenuBar_1__hO this (InputAutomationJFrame__uget_mainJMenuBar this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 (InputAutomationJFrame__u_getContentPane_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (InputAutomationJFrame__u_getContentPane_0 this) (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addComponent_5__hOUUII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (InputAutomationJFrame__uget_gameRobotJTabbedPane this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 571:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addComponent_5__hOUUII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (InputAutomationJFrame__uget_gameRobotJTabbedPane this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 359:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame__u_pack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_subscriptionJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_subscriptionJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_browse_1__hO (Desktop__s_getDesktop_0) (InputAutomationJFrame__uget_uri this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "subscriptionJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_updatesJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_updatesJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_browse_1__hO (Desktop__s_getDesktop_0) (InputAutomationJFrame__uget_uri this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "updatesJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_aboutJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_aboutJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_textJDialog : i64 = (BasicTextJDialog__new_1 (jr_str "Copyright (c) 2002-2007 AllBinary"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVisible_1__hZ (deref l_textJDialog) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLocationRelativeTo_1__hO (deref l_textJDialog) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_modulesJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_modulesJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_start_0 (DesktopBundle__new_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "modulesJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_helpJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_helpJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_show_1__hO (JavaHelpUtil__s_getInstance_0) (InputAutomationJFrame__uget_helpSet this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_stopOnFocusJCheckBoxMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_stopOnFocusJCheckBoxMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig InputAutomationJFrame__m_optionsJMenuActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_optionsJMenuActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig InputAutomationJFrame__m_formWindowLostFocus_1__pO__xAwtWindowEvent i64 i64 -> i64
fn InputAutomationJFrame__m_formWindowLostFocus_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_str "Nothing") this (jr_str "focusLost"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_formWindowGainedFocus_1__pO__xAwtWindowEvent i64 i64 -> i64
fn InputAutomationJFrame__m_formWindowGainedFocus_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    if (jt (jm_isSelected_0 (InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem this)))
        (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_str "Stopping") this (jr_str "focusGained"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((InputAutomationJFrame__uget_runnableInterface this) != 0:i64)))
            (jm_setRunning_1__hZ (InputAutomationJFrame__uget_runnableInterface this) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig InputAutomationJFrame__m_formFocusLost_1__pO__xAwtFocusEvent i64 i64 -> i64
fn InputAutomationJFrame__m_formFocusLost_1__pO__xAwtFocusEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig InputAutomationJFrame__m_formFocusGained_1__pO__xAwtFocusEvent i64 i64 -> i64
fn InputAutomationJFrame__m_formFocusGained_1__pO__xAwtFocusEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig InputAutomationJFrame__m_inputAutomationModuleJListValueChanged_1__pO__xListSelectionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_inputAutomationModuleJListValueChanged_1__pO__xListSelectionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_gameAutomationRobotModuleNameString : i64 = (jm_getSelectedValue_0 (InputAutomationJFrame__uget_inputAutomationModuleJList this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameAutomationRobotModuleNameString) != 0:i64)))
            (InputAutomationJFrame__uset_inputAutomationModuleInterface this (jm_getInstance_1__hS (InputAutomationJFrame__uget_inputAutomationModuleFactory this) (deref l_gameAutomationRobotModuleNameString)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_removeAll_0 (jm_getAutomationModuleConfigurationJPanel_0 this))
            if ((deref jexc) != 0:i64)
                break;
            local l_layout : i64 = (jm_getLayout_0 (jm_getAutomationModuleConfigurationJPanel_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addComponent_4__hUUUU (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 395:i64 (Short__sget_MAX_VALUE)) (jm_getConfigurationJPanel_0 (InputAutomationJFrame__uget_inputAutomationModuleInterface this)) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addComponent_4__hUUUU (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 256:i64 (Short__sget_MAX_VALUE)) (jm_getConfigurationJPanel_0 (InputAutomationJFrame__uget_inputAutomationModuleInterface this)) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setEnabledAt_2__hIZ (InputAutomationJFrame__uget_gameRobotJTabbedPane this) 1:i64 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_concat (jr_concat (jr_str "Setting Module: ") (deref l_gameAutomationRobotModuleNameString)) (jr_str " and Configuration JPanel")) this (jr_str "gameAutomationRobotModuleJListValueChanged"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_str "Module name was null") this (jr_str "gameAutomationRobotModuleJListValueChanged"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setEnabledAt_2__hIZ (InputAutomationJFrame__uget_gameRobotJTabbedPane this) 1:i64 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "gameAutomationRobotModuleJListValueChanged") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_stopJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_stopJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    if (jt (jb ((InputAutomationJFrame__uget_runnableInterface this) != 0:i64)))
        (jm_setRunning_1__hZ (InputAutomationJFrame__uget_runnableInterface this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setVisible_1__hZ (InputAutomationJFrame__uget_noModuleSelectedJDialog this) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setLocationRelativeTo_1__hO (InputAutomationJFrame__uget_noModuleSelectedJDialog this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputAutomationJFrame__m_startJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame__m_startJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "startJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((InputAutomationJFrame__uget_inputAutomationModuleInterface this) != 0:i64)))
            (InputAutomationJFrame__uset_runnableInterface this (jm_getInstance_0 (InputAutomationJFrame__uget_inputAutomationModuleInterface this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((InputAutomationJFrame__uget_runnableInterface this) != 0:i64)))
                (InputAutomationJFrame__uset_thread this (Thread__new_1 (InputAutomationJFrame__uget_runnableInterface this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setPriority_1__hI (InputAutomationJFrame__uget_thread this) (ji ((Thread__sget_MIN_PRIORITY) + 1:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_start_0 (InputAutomationJFrame__uget_thread this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_str "Runnnable was null") this (jr_str "startJMenuItemActionPerformed"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setVisible_1__hZ (InputAutomationJFrame__uget_noModuleSelectedJDialog this) 1:i64)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setLocationRelativeTo_1__hO (InputAutomationJFrame__uget_noModuleSelectedJDialog this) this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jr_str "InputAutomationModuleInterface was null") this (jr_str "startJMenuItemActionPerformed"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setVisible_1__hZ (InputAutomationJFrame__uget_noModuleSelectedJDialog this) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setLocationRelativeTo_1__hO (InputAutomationJFrame__uget_noModuleSelectedJDialog this) this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "startJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__s_getInstance_0 -> i64
fn InputAutomationJFrame__s_getInstance_0 ()
    returning i64
    (InputAutomationJFrame__clinit)
    return (InputAutomationJFrame__sget_INPUTAUTOMATION_JFRAME)
# jsig InputAutomationJFrame__s_destroy_0 -> i64
fn InputAutomationJFrame__s_destroy_0 ()
    returning i64
    (InputAutomationJFrame__clinit)
    (jm_setVisible_1__hZ (InputAutomationJFrame__sget_INPUTAUTOMATION_JFRAME) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__s_create_1__pO i64 -> i64
fn InputAutomationJFrame__s_create_1__pO (p_inputAutomationBundleActivatorListenerInterface)
    returning i64
    let p_inputAutomationBundleActivatorListenerInterface = (jI p_inputAutomationBundleActivatorListenerInterface)
    (InputAutomationJFrame__clinit)
    local l_inputAutomationBundleActivatorListenerInterface : i64 = p_inputAutomationBundleActivatorListenerInterface
    (LogConfigTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_appUrlGlobals : i64 = (AppUrlGlobals__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWebappPath_1__hS (deref l_appUrlGlobals) (jr_str "G:/mnt/bc/mydev/work_automation/automation/run/"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URLGLOBALS__s_init_1__hO__xAppUrlGlobals (deref l_appUrlGlobals))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebappClassLoaderInfo__s_setLoader_1__hU (jm_getClassLoader_0 (jr_classNameOf (deref l_appUrlGlobals))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EventQueue__s_invokeLater_1__hO__xARunnable (InputAutomationJFrame_13__new_2 0:i64 (deref l_inputAutomationBundleActivatorListenerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__s_main_1__pA i64 -> i64
fn InputAutomationJFrame__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (InputAutomationJFrame__clinit)
    local l_args : i64 = p_args
    (InputAutomationJFrame__s_create_1__hN 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_getAutomationModuleConfigurationJPanel_0 i64 -> i64
fn InputAutomationJFrame__m_getAutomationModuleConfigurationJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationJFrame__uget_automationModuleConfigurationJPanel this)
# jsig InputAutomationJFrame__m_setAutomationModuleConfigurationJPanel_1__pO__xJPanel i64 i64 -> i64
fn InputAutomationJFrame__m_setAutomationModuleConfigurationJPanel_1__pO__xJPanel (this p_automationModuleConfigurationJPanel)
    returning i64
    let this = (jI this)
    let p_automationModuleConfigurationJPanel = (jI p_automationModuleConfigurationJPanel)
    local l_automationModuleConfigurationJPanel : i64 = p_automationModuleConfigurationJPanel
    (InputAutomationJFrame__uset_automationModuleConfigurationJPanel this (deref l_automationModuleConfigurationJPanel))
    return 0:i64
# jsig InputAutomationJFrame__m_onAdd_1__pO__xInputAutomationRobotChangeEvent i64 i64 -> i64
fn InputAutomationJFrame__m_onAdd_1__pO__xInputAutomationRobotChangeEvent (this p_inputAutomationRobotChangeEvent)
    returning i64
    let this = (jI this)
    let p_inputAutomationRobotChangeEvent = (jI p_inputAutomationRobotChangeEvent)
    local l_inputAutomationRobotChangeEvent : i64 = p_inputAutomationRobotChangeEvent
    loop ()
        (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jgetf_START (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onAdd"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (InputRobotFactory__s_getInstance_0) (jm_getInputRobotInterface_0 (jm_getInputAutomationRobotInterfaceWrapper_0 (deref l_inputAutomationRobotChangeEvent))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onAdd") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_onRemove_1__pO__xInputAutomationRobotChangeEvent i64 i64 -> i64
fn InputAutomationJFrame__m_onRemove_1__pO__xInputAutomationRobotChangeEvent (this p_inputAutomationRobotChangeEvent)
    returning i64
    let this = (jI this)
    let p_inputAutomationRobotChangeEvent = (jI p_inputAutomationRobotChangeEvent)
    local l_inputAutomationRobotChangeEvent : i64 = p_inputAutomationRobotChangeEvent
    loop ()
        (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jgetf_START (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onRemove"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (InputRobotFactory__s_getInstance_0) (jm_getInputRobotInterface_0 (jm_getInputAutomationRobotInterfaceWrapper_0 (deref l_inputAutomationRobotChangeEvent))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onRemove") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_onAdd_1__pO__xInputAutomationConfigurationModuleChangeEvent i64 i64 -> i64
fn InputAutomationJFrame__m_onAdd_1__pO__xInputAutomationConfigurationModuleChangeEvent (this p_inputAutomationConfigurationChangeEvent)
    returning i64
    let this = (jI this)
    let p_inputAutomationConfigurationChangeEvent = (jI p_inputAutomationConfigurationChangeEvent)
    local l_inputAutomationConfigurationChangeEvent : i64 = p_inputAutomationConfigurationChangeEvent
    loop ()
        (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jgetf_START (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onAdd"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (InputAutomationJFrame__uget_inputAutomationModuleConfigurations this) (jm_getInputAutomationModuleConfiguration_0 (deref l_inputAutomationConfigurationChangeEvent)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onAdd") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame__m_onRemove_1__pO__xInputAutomationConfigurationModuleChangeEvent i64 i64 -> i64
fn InputAutomationJFrame__m_onRemove_1__pO__xInputAutomationConfigurationModuleChangeEvent (this p_inputAutomationConfigurationChangeEvent)
    returning i64
    let this = (jI this)
    let p_inputAutomationConfigurationChangeEvent = (jI p_inputAutomationConfigurationChangeEvent)
    local l_inputAutomationConfigurationChangeEvent : i64 = p_inputAutomationConfigurationChangeEvent
    loop ()
        (jm_putF_3__hSOS (InputAutomationJFrame__uget_logUtil this) (jgetf_START (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onRemove"))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputAutomationConfiguration : i64 = (jgetf_inputAutomationConfiguration (InputAutomationConfigurationFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputAutomationModuleConfigurationList : i64 = (jm_getInputAutomationModuleConfigurationList_0 (deref l_inputAutomationConfiguration))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_inputAutomationModuleConfigurationList) == 0:i64)))
            local l_logUtil : i64 = (LogUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (deref l_logUtil) (jr_concat (jr_str "inputAutomationModuleConfigurationList: ") (jr_strOf (deref l_inputAutomationModuleConfigurationList))) this (jgetf_INIT (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            (jthrow (Exception__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_inputAutomationModuleConfigurations : i64 = (InputAutomationModuleConfigurations__new_1 (jm_getInputAutomationModuleConfigurationList_0 (deref l_inputAutomationConfiguration)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hU (deref l_inputAutomationModuleConfigurations) (jm_getInputAutomationModuleConfiguration_0 (deref l_inputAutomationConfigurationChangeEvent)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationJFrame__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationJFrame__uget_commonStrings this)) this (jr_str "onRemove") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_1 extends WindowFocusListener
# jfield InputAutomationJFrame_1 jouter
# jouter InputAutomationJFrame_1 InputAutomationJFrame
# jsig InputAutomationJFrame_1__clinit -> i64
fn InputAutomationJFrame_1__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_1__initFields i64 -> i64
fn InputAutomationJFrame_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_1__new_1 i64 -> i64
fn InputAutomationJFrame_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_1) (deref jsize_InputAutomationJFrame_1))
    (InputAutomationJFrame_1__uset_jouter (deref this) p_jouter)
    (WindowFocusListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_1__m_windowGainedFocus_1__pO__xAwtWindowEvent i64 i64 -> i64
fn InputAutomationJFrame_1__m_windowGainedFocus_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_1__u_formWindowGainedFocus_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame_1__m_windowLostFocus_1__pO__xAwtWindowEvent i64 i64 -> i64
fn InputAutomationJFrame_1__m_windowLostFocus_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_1__u_formWindowLostFocus_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_2 extends FocusAdapter
# jfield InputAutomationJFrame_2 jouter
# jouter InputAutomationJFrame_2 InputAutomationJFrame
# jsig InputAutomationJFrame_2__clinit -> i64
fn InputAutomationJFrame_2__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_2__initFields i64 -> i64
fn InputAutomationJFrame_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_2__new_1 i64 -> i64
fn InputAutomationJFrame_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_2) (deref jsize_InputAutomationJFrame_2))
    (InputAutomationJFrame_2__uset_jouter (deref this) p_jouter)
    (FocusAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_2__m_focusGained_1__pO__xAwtFocusEvent i64 i64 -> i64
fn InputAutomationJFrame_2__m_focusGained_1__pO__xAwtFocusEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_2__u_formFocusGained_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationJFrame_2__m_focusLost_1__pO__xAwtFocusEvent i64 i64 -> i64
fn InputAutomationJFrame_2__m_focusLost_1__pO__xAwtFocusEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_2__u_formFocusLost_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_3 extends ListSelectionListener
# jfield InputAutomationJFrame_3 jouter
# jouter InputAutomationJFrame_3 InputAutomationJFrame
# jsig InputAutomationJFrame_3__clinit -> i64
fn InputAutomationJFrame_3__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_3__initFields i64 -> i64
fn InputAutomationJFrame_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_3__new_1 i64 -> i64
fn InputAutomationJFrame_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_3) (deref jsize_InputAutomationJFrame_3))
    (InputAutomationJFrame_3__uset_jouter (deref this) p_jouter)
    (ListSelectionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_3__m_valueChanged_1__pO__xListSelectionEvent i64 i64 -> i64
fn InputAutomationJFrame_3__m_valueChanged_1__pO__xListSelectionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_3__u_inputAutomationModuleJListValueChanged_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_4 extends ActionListener
# jfield InputAutomationJFrame_4 jouter
# jouter InputAutomationJFrame_4 InputAutomationJFrame
# jsig InputAutomationJFrame_4__clinit -> i64
fn InputAutomationJFrame_4__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_4__initFields i64 -> i64
fn InputAutomationJFrame_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_4__new_1 i64 -> i64
fn InputAutomationJFrame_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_4) (deref jsize_InputAutomationJFrame_4))
    (InputAutomationJFrame_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_4__u_startJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_5 extends ActionListener
# jfield InputAutomationJFrame_5 jouter
# jouter InputAutomationJFrame_5 InputAutomationJFrame
# jsig InputAutomationJFrame_5__clinit -> i64
fn InputAutomationJFrame_5__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_5__initFields i64 -> i64
fn InputAutomationJFrame_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_5__new_1 i64 -> i64
fn InputAutomationJFrame_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_5) (deref jsize_InputAutomationJFrame_5))
    (InputAutomationJFrame_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_5__u_stopJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_6 extends ActionListener
# jfield InputAutomationJFrame_6 jouter
# jouter InputAutomationJFrame_6 InputAutomationJFrame
# jsig InputAutomationJFrame_6__clinit -> i64
fn InputAutomationJFrame_6__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_6__initFields i64 -> i64
fn InputAutomationJFrame_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_6__new_1 i64 -> i64
fn InputAutomationJFrame_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_6) (deref jsize_InputAutomationJFrame_6))
    (InputAutomationJFrame_6__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_6__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_6__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_6__u_optionsJMenuActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_7 extends ActionListener
# jfield InputAutomationJFrame_7 jouter
# jouter InputAutomationJFrame_7 InputAutomationJFrame
# jsig InputAutomationJFrame_7__clinit -> i64
fn InputAutomationJFrame_7__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_7__initFields i64 -> i64
fn InputAutomationJFrame_7__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_7__new_1 i64 -> i64
fn InputAutomationJFrame_7__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_7) (deref jsize_InputAutomationJFrame_7))
    (InputAutomationJFrame_7__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_7__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_7__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_7__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_7__u_stopOnFocusJCheckBoxMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_8 extends ActionListener
# jfield InputAutomationJFrame_8 jouter
# jouter InputAutomationJFrame_8 InputAutomationJFrame
# jsig InputAutomationJFrame_8__clinit -> i64
fn InputAutomationJFrame_8__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_8__initFields i64 -> i64
fn InputAutomationJFrame_8__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_8__new_1 i64 -> i64
fn InputAutomationJFrame_8__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_8) (deref jsize_InputAutomationJFrame_8))
    (InputAutomationJFrame_8__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_8__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_8__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_8__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_8__u_helpJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_9 extends ActionListener
# jfield InputAutomationJFrame_9 jouter
# jouter InputAutomationJFrame_9 InputAutomationJFrame
# jsig InputAutomationJFrame_9__clinit -> i64
fn InputAutomationJFrame_9__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_9__initFields i64 -> i64
fn InputAutomationJFrame_9__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_9__new_1 i64 -> i64
fn InputAutomationJFrame_9__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_9) (deref jsize_InputAutomationJFrame_9))
    (InputAutomationJFrame_9__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_9__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_9__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_9__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_9__u_updatesJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_10 extends ActionListener
# jfield InputAutomationJFrame_10 jouter
# jouter InputAutomationJFrame_10 InputAutomationJFrame
# jsig InputAutomationJFrame_10__clinit -> i64
fn InputAutomationJFrame_10__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_10__initFields i64 -> i64
fn InputAutomationJFrame_10__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_10__new_1 i64 -> i64
fn InputAutomationJFrame_10__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_10) (deref jsize_InputAutomationJFrame_10))
    (InputAutomationJFrame_10__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_10__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_10__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_10__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_10__u_subscriptionJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_11 extends ActionListener
# jfield InputAutomationJFrame_11 jouter
# jouter InputAutomationJFrame_11 InputAutomationJFrame
# jsig InputAutomationJFrame_11__clinit -> i64
fn InputAutomationJFrame_11__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_11__initFields i64 -> i64
fn InputAutomationJFrame_11__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_11__new_1 i64 -> i64
fn InputAutomationJFrame_11__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_11) (deref jsize_InputAutomationJFrame_11))
    (InputAutomationJFrame_11__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_11__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_11__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_11__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_11__u_modulesJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_12 extends ActionListener
# jfield InputAutomationJFrame_12 jouter
# jouter InputAutomationJFrame_12 InputAutomationJFrame
# jsig InputAutomationJFrame_12__clinit -> i64
fn InputAutomationJFrame_12__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_12__initFields i64 -> i64
fn InputAutomationJFrame_12__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_12__new_1 i64 -> i64
fn InputAutomationJFrame_12__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_12) (deref jsize_InputAutomationJFrame_12))
    (InputAutomationJFrame_12__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_12__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_12__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn InputAutomationJFrame_12__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (InputAutomationJFrame_12__u_aboutJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass InputAutomationJFrame_13 extends ARunnable
# jfield InputAutomationJFrame_13 jouter c_inputAutomationBundleActivatorListenerInterface
# jouter InputAutomationJFrame_13 InputAutomationJFrame
# jsig InputAutomationJFrame_13__clinit -> i64
fn InputAutomationJFrame_13__clinit ()
    returning i64
    return 0:i64
# jsig InputAutomationJFrame_13__initFields i64 -> i64
fn InputAutomationJFrame_13__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationJFrame_13__new_2 i64 i64 -> i64
fn InputAutomationJFrame_13__new_2 (p_jouter p_c_inputAutomationBundleActivatorListenerInterface)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_inputAutomationBundleActivatorListenerInterface = (jI p_c_inputAutomationBundleActivatorListenerInterface)
    local this : i64 = (jnew (deref jcid_InputAutomationJFrame_13) (deref jsize_InputAutomationJFrame_13))
    (InputAutomationJFrame_13__uset_jouter (deref this) p_jouter)
    (InputAutomationJFrame_13__uset_c_inputAutomationBundleActivatorListenerInterface (deref this) p_c_inputAutomationBundleActivatorListenerInterface)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationJFrame_13__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationJFrame_13__m_run_0 i64 -> i64
fn InputAutomationJFrame_13__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_putF_3__hSOS (deref l_logUtil) (jr_str "Running") this (jgetf_RUN (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        (InputAutomationJFrame_13__uset_INPUTAUTOMATION_JFRAME this (InputAutomationJFrame__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addListener_1__hU (InputRobotFactory__s_getInstance_0) (InputAutomationJFrame__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((InputAutomationJFrame_13__uget_c_inputAutomationBundleActivatorListenerInterface this) != 0:i64)))
            (jm_registerAsService_0 (InputAutomationJFrame_13__uget_c_inputAutomationBundleActivatorListenerInterface this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_useServices_0 (InputAutomationJFrame_13__uget_c_inputAutomationBundleActivatorListenerInterface this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setVisible_1__hZ (InputAutomationJFrame_13__uget_INPUTAUTOMATION_JFRAME this) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

