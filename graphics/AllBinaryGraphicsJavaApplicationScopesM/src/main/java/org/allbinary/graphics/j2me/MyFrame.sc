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
# jpackage org.allbinary.graphics.j2me
# jclass MyFrame extends JFrame implements FileJDialogListenerInterface HashMapJDialogListenerInterface KeyListener
# jfield MyFrame logUtil commonStrings guiLog xslHelper JAVA_TEMPLATE SAVEEXTENSION JAVAEXTENSION fileJDialog rotateJDialog animateJButton autoDamageJMenuItem autoExplodeJMenuItem autoGrowJMenuItem autoRotateGenerationJMenuItem autoSheildMenuItem autoShrinkJMenuItem centerJMenuItem copyJMenuItem1 exitJMenuItem explodeAllJMenuItem exportJMenuItem1 fileJMenu frameJMenu generateJMenu insertAfterJMenuItem insertBeforeJMenuItem jButton1 jButton2 jButton3 jButton4 jButton41 jButton5 jMenu1 jMenuItem1 jPanel1 jTabbedPane jToolBar1 mainJPanel menuJMenuBar newJMenuItem nextFrameJMenuItem objectJMenu openJButton openJMenuItem playJButton previousFrameJMenuItem removeJMenuItem saveAsJMenuItem saveJButton saveJMenuItem statusJPanel stopJjButton viewJMenu zoomInJMenuItem zoomOutJMenuItem
global MyFrame__sinit = 0:i64
global MyFrame__sv_MAXWORKAREAS = 0:i64
# jsig MyFrame__sget_MAXWORKAREAS -> i64
fn MyFrame__sget_MAXWORKAREAS ()
    returning i64
    (MyFrame__clinit)
    return (deref MyFrame__sv_MAXWORKAREAS)
# jsig MyFrame__sset_MAXWORKAREAS i64 -> i64
fn MyFrame__sset_MAXWORKAREAS (v)
    returning i64
    let v = (jI v)
    (MyFrame__clinit)
    MyFrame__sv_MAXWORKAREAS = v
    return v
global MyFrame__sv_numberOfWorkAreas = 0:i64
# jsig MyFrame__sget_numberOfWorkAreas -> i64
fn MyFrame__sget_numberOfWorkAreas ()
    returning i64
    (MyFrame__clinit)
    return (deref MyFrame__sv_numberOfWorkAreas)
# jsig MyFrame__sset_numberOfWorkAreas i64 -> i64
fn MyFrame__sset_numberOfWorkAreas (v)
    returning i64
    let v = (jI v)
    (MyFrame__clinit)
    MyFrame__sv_numberOfWorkAreas = v
    return v
global MyFrame__sv_PATH = 0:i64
# jsig MyFrame__sget_PATH -> i64
fn MyFrame__sget_PATH ()
    returning i64
    (MyFrame__clinit)
    return (deref MyFrame__sv_PATH)
# jsig MyFrame__sset_PATH i64 -> i64
fn MyFrame__sset_PATH (v)
    returning i64
    let v = (jI v)
    (MyFrame__clinit)
    MyFrame__sv_PATH = v
    return v
global MyFrame__sv_SAVE_PATH = 0:i64
# jsig MyFrame__sget_SAVE_PATH -> i64
fn MyFrame__sget_SAVE_PATH ()
    returning i64
    (MyFrame__clinit)
    return (deref MyFrame__sv_SAVE_PATH)
# jsig MyFrame__sset_SAVE_PATH i64 -> i64
fn MyFrame__sset_SAVE_PATH (v)
    returning i64
    let v = (jI v)
    (MyFrame__clinit)
    MyFrame__sv_SAVE_PATH = v
    return v
global MyFrame__sv_TEMPLATE_EXPORT_PATH = 0:i64
# jsig MyFrame__sget_TEMPLATE_EXPORT_PATH -> i64
fn MyFrame__sget_TEMPLATE_EXPORT_PATH ()
    returning i64
    (MyFrame__clinit)
    return (deref MyFrame__sv_TEMPLATE_EXPORT_PATH)
# jsig MyFrame__sset_TEMPLATE_EXPORT_PATH i64 -> i64
fn MyFrame__sset_TEMPLATE_EXPORT_PATH (v)
    returning i64
    let v = (jI v)
    (MyFrame__clinit)
    MyFrame__sv_TEMPLATE_EXPORT_PATH = v
    return v
global MyFrame__sv_statusJLabel = 0:i64
# jsig MyFrame__sget_statusJLabel -> i64
fn MyFrame__sget_statusJLabel ()
    returning i64
    (MyFrame__clinit)
    return (deref MyFrame__sv_statusJLabel)
# jsig MyFrame__sset_statusJLabel i64 -> i64
fn MyFrame__sset_statusJLabel (v)
    returning i64
    let v = (jI v)
    (MyFrame__clinit)
    MyFrame__sv_statusJLabel = v
    return v
# jsig MyFrame__clinit -> i64
fn MyFrame__clinit ()
    returning i64
    if ((deref MyFrame__sinit) != 0:i64)
        return 0:i64
    MyFrame__sinit = 1:i64
    (JFrame__clinit)
    MyFrame__sv_MAXWORKAREAS = 10:i64
    MyFrame__sv_numberOfWorkAreas = 0:i64
    MyFrame__sv_PATH = (jr_str "G:/mnt/bc/mydev/work/graphics/AllBinaryGraphicsJavaApplication")
    MyFrame__sv_SAVE_PATH = (jr_concat (MyFrame__sget_PATH) (jr_str "/save"))
    MyFrame__sv_TEMPLATE_EXPORT_PATH = (jr_concat (MyFrame__sget_PATH) (jr_str "/templates/export"))
    return 0:i64
# jsig MyFrame__initFields i64 -> i64
fn MyFrame__initFields (this)
    returning i64
    let this = (jI this)
    (MyFrame__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_guiLog this (GuiLog__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_xslHelper this (XslHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_JAVA_TEMPLATE this (jr_str "svgExport.xsl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_SAVEEXTENSION this (jr_str ".gxml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_JAVAEXTENSION this (jr_str ".javax"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__init_0 i64 -> i64
fn MyFrame__init_0 (this)
    returning i64
    let this = (jI this)
    (JFrame__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hO__xDimension this (Dimension__new_2 550:i64 400:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hO__xDimension (MyFrame__uget_mainJPanel this) (Dimension__new_2 550:i64 400:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hO__xDimension (MyFrame__uget_jTabbedPane this) (Dimension__new_2 550:i64 400:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_fileJDialog this (FileJDialog__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addFinishedListener_1__hO (MyFrame__uget_fileJDialog this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_rotateJDialog this (RotateJDialog__new_2 this 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__new_0 -> i64
fn MyFrame__new_0 ()
    returning i64
    (MyFrame__clinit)
    local this : i64 = (jnew (deref jcid_MyFrame) (deref jsize_MyFrame))
    (MyFrame__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame__m_initComponents_0 i64 -> i64
fn MyFrame__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (MyFrame__uset_jToolBar1 this (JToolBar__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jButton2 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_saveJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jButton1 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_openJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jButton3 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jButton4 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jButton41 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jButton5 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_animateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_playJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_stopJjButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jPanel1 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_mainJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jTabbedPane this (JTabbedPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_statusJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__sset_statusJLabel (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_menuJMenuBar this (JMenuBar__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_fileJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_newJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_openJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_saveJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_saveAsJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_exportJMenuItem1 this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_exitJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_viewJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_zoomInJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_zoomOutJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_objectJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_explodeAllJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_frameJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_previousFrameJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_nextFrameJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_removeJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_copyJMenuItem1 this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_insertAfterJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_insertBeforeJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_generateJMenu this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_centerJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_autoDamageJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_autoExplodeJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_autoGrowJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jMenuItem1 this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_autoRotateGenerationJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_autoSheildMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_autoShrinkJMenuItem this (JMenuItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__uset_jMenu1 this (JMenu__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__u_addWindowListener_1__hO__xWindowAdapter this (MyFrame_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jButton2 this) (jr_str "New"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_jButton2 this) (MyFrame_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_jButton2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_saveJButton this) (jr_str "Save"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_saveJButton this) (MyFrame_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_saveJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jButton1 this) (jr_str "Export"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_jButton1 this) (MyFrame_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_jButton1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_openJButton this) (jr_str "Open"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_openJButton this) (MyFrame_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_openJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jButton3 this) (jr_str "Copy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_jButton3 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jButton4 this) (jr_str "Insert Before"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_jButton4 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jButton41 this) (jr_str "Insert After"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_jButton41 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jButton5 this) (jr_str "Delete"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_jButton5 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_animateJButton this) (jr_str "AnimateEdit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_animateJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_playJButton this) (jr_str "Play"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_playJButton this) (MyFrame_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_playJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_stopJjButton this) (jr_str "Stop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_stopJjButton this) (MyFrame_7__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jToolBar1 this) (MyFrame__uget_stopJjButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hOU (MyFrame__u_getContentPane_0 this) (MyFrame__uget_jToolBar1 this) (BorderLayout__sget_NORTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (MyFrame__uget_jPanel1 this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (MyFrame__uget_mainJPanel this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (MyFrame__uget_jTabbedPane this) (Dimension__new_2 550:i64 400:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addChangeListener_1__hO__xChangeListener (MyFrame__uget_jTabbedPane this) (MyFrame_8__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_mainJPanel this) (MyFrame__uget_jTabbedPane this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_jPanel1 this) (MyFrame__uget_mainJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hOU (MyFrame__u_getContentPane_0 this) (MyFrame__uget_jPanel1 this) (BorderLayout__sget_CENTER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (MyFrame__uget_statusJPanel this) (GridLayout__new_2 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__sget_statusJLabel) (jr_str "Status Bar"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_statusJPanel this) (MyFrame__sget_statusJLabel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hOU (MyFrame__u_getContentPane_0 this) (MyFrame__uget_statusJPanel this) (BorderLayout__sget_SOUTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_fileJMenu this) (jr_str "File"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_fileJMenu this) (MyFrame_9__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_newJMenuItem this) (jr_str "New"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_newJMenuItem this) (MyFrame_10__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_fileJMenu this) (MyFrame__uget_newJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_openJMenuItem this) (jr_str "Open"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_openJMenuItem this) (MyFrame_11__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_fileJMenu this) (MyFrame__uget_openJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_saveJMenuItem this) (jr_str "Save"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_saveJMenuItem this) (MyFrame_12__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_fileJMenu this) (MyFrame__uget_saveJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_saveAsJMenuItem this) (jr_str "SaveAs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_fileJMenu this) (MyFrame__uget_saveAsJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_exportJMenuItem1 this) (jr_str "Export"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_exportJMenuItem1 this) (MyFrame_13__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_fileJMenu this) (MyFrame__uget_exportJMenuItem1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_exitJMenuItem this) (jr_str "Exit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_exitJMenuItem this) (MyFrame_14__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_fileJMenu this) (MyFrame__uget_exitJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_menuJMenuBar this) (MyFrame__uget_fileJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_viewJMenu this) (jr_str "View"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_zoomInJMenuItem this) (jr_str "Zoom In"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_zoomInJMenuItem this) (MyFrame_15__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_viewJMenu this) (MyFrame__uget_zoomInJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_zoomOutJMenuItem this) (jr_str "Zoom Out"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_zoomOutJMenuItem this) (MyFrame_16__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_viewJMenu this) (MyFrame__uget_zoomOutJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_menuJMenuBar this) (MyFrame__uget_viewJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_objectJMenu this) (jr_str "Objects"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_explodeAllJMenuItem this) (jr_str "Explode All"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_explodeAllJMenuItem this) (MyFrame_17__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_objectJMenu this) (MyFrame__uget_explodeAllJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_menuJMenuBar this) (MyFrame__uget_objectJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_frameJMenu this) (jr_str "Frame"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_frameJMenu this) (MyFrame_18__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_previousFrameJMenuItem this) (jr_str "Previous"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_frameJMenu this) (MyFrame__uget_previousFrameJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_nextFrameJMenuItem this) (jgetf_NEXT (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_frameJMenu this) (MyFrame__uget_nextFrameJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_removeJMenuItem this) (jr_str "Remove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_frameJMenu this) (MyFrame__uget_removeJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_copyJMenuItem1 this) (jr_str "Copy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_frameJMenu this) (MyFrame__uget_copyJMenuItem1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_insertAfterJMenuItem this) (jr_str "Ins After"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_frameJMenu this) (MyFrame__uget_insertAfterJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_insertBeforeJMenuItem this) (jr_str "Ins Before"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_frameJMenu this) (MyFrame__uget_insertBeforeJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_menuJMenuBar this) (MyFrame__uget_frameJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_generateJMenu this) (jr_str "Generate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_centerJMenuItem this) (jr_str "Center"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_centerJMenuItem this) (MyFrame_19__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_centerJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_autoDamageJMenuItem this) (jr_str "Damage"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_autoDamageJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_autoExplodeJMenuItem this) (jr_str "Explode"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_autoExplodeJMenuItem this) (MyFrame_20__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_autoExplodeJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_autoGrowJMenuItem this) (jr_str "Grow"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_autoGrowJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jMenuItem1 this) (jr_str "Mirror"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (MyFrame__uget_jMenuItem1 this) (MyFrame_21__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_jMenuItem1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_autoRotateGenerationJMenuItem this) (jr_str "Rotate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (MyFrame__uget_autoRotateGenerationJMenuItem this) (MyFrame_22__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_autoRotateGenerationJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_autoSheildMenuItem this) (jr_str "Shield"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_autoSheildMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_autoShrinkJMenuItem this) (jr_str "Shrink"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_generateJMenu this) (MyFrame__uget_autoShrinkJMenuItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_menuJMenuBar this) (MyFrame__uget_generateJMenu this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (MyFrame__uget_jMenu1 this) (jr_str "Help"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (MyFrame__uget_menuJMenuBar this) (MyFrame__uget_jMenu1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__u_setJMenuBar_1__hO this (MyFrame__uget_menuJMenuBar this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame__u_pack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_explodeAllJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_explodeAllJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (MyCanvasEventService__s_fire_1__hO__xMyCanvasEvent (MyCanvasEvent__new_1 (MyCanvasEventSource__new_2 (MyCanvasEventService__sget_EXPLODE) 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (MyFrame__uget_logUtil this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "explodeAllJMenuItemMousePressed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_autoExplodeJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_autoExplodeJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (MyCanvasEventService__s_fire_1__hO__xMyCanvasEvent (MyCanvasEvent__new_1 (MyCanvasEventSource__new_2 (MyCanvasEventService__sget_AUTOEXPLODE) 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (MyFrame__uget_logUtil this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "autoExplodeJMenuItemMousePressed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_stopJjButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_stopJjButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_stop_0 (jm_getSelectedWorkArea_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_playJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_playJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_play_0 (jm_getSelectedWorkArea_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_autoRotateGenerationJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_autoRotateGenerationJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ (MyFrame__uget_rotateJDialog this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_zoomOutJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_zoomOutJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_changeZoom_1__hI (jm_getSelectedWorkArea_0 this) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_zoomInJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_zoomInJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_changeZoom_1__hI (jm_getSelectedWorkArea_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_openJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_openJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_openGraphics_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_exportJMenuItem1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_exportJMenuItem1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_export_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_saveJMenuItemMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame__m_saveJMenuItemMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_save_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_jTabbedPaneStateChanged_1__pO__xChangeEvent i64 i64 -> i64
fn MyFrame__m_jTabbedPaneStateChanged_1__pO__xChangeEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateSelectedWorkArea_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_frameJMenuActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_frameJMenuActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig MyFrame__m_exitJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_exitJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (System__s_exit_1__hI 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_newJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_newJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_newGraphics_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_fileJMenuActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_fileJMenuActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig MyFrame__m_exitForm_1__pO__xAwtWindowEvent i64 i64 -> i64
fn MyFrame__m_exitForm_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (System__s_exit_1__hI 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_openJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_openJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_openGraphics_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_jButton2ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_jButton2ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_newGraphics_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_centerJMenuItemActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_centerJMenuItemActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (MyCanvasEventService__s_fire_1__hO__xMyCanvasEvent (MyCanvasEvent__new_1 (MyCanvasEventSource__new_2 (MyCanvasEventService__sget_CENTER) 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (MyFrame__uget_logUtil this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "centerJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_saveJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_saveJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_save_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_jButton1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_jButton1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_export_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_jMenuItem1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame__m_jMenuItem1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_autoMirror_0 (jm_getSelectedWorkArea_0 this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (MyFrame__uget_logUtil this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "centerJMenuItemActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_onFiles_1__pA__xFileA i64 i64 -> i64
fn MyFrame__m_onFiles_1__pA__xFileA (this p_files)
    returning i64
    let this = (jI this)
    let p_files = (jI p_files)
    local l_files : i64 = p_files
    loop ()
        (jm_putF_3__hSOS (MyFrame__uget_logUtil this) (jr_concat (jr_str "Reading: ") (jr_strOf (deref l_files))) this (jr_str "onFiles"))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N89371 : bool = true
        loop ()
            if (not (deref jfirst_N89371))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N89371 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_files))))))
                break;
            local l_document : i64 = (jm_createDocument_1__hO (DomHelper__s_getInstance_0) (jr_aget (deref l_files) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_workAreaJPanel : i64 = (WorkAreaJPanel__new_2 (WorkAreaDom__new_1 (deref l_document)) (jm_getSize_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setLayout_1__hO__xGridLayout (deref l_workAreaJPanel) (GridLayout__new_2 1:i64 1:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xWorkAreaJPanelInterface this (deref l_workAreaJPanel))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (MyFrame__uget_fileJDialog this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (MyFrame__uget_logUtil this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "onFiles") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_newGraphics_0 i64 -> i64
fn MyFrame__m_newGraphics_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_newName : i64 = (jr_concat (jr_str "graphic") (jr_strOfLong (MyFrame__sget_numberOfWorkAreas)))
        local l_dim : i64 = (jm_getSize_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_newDialog : i64 = (NewWorkAreaJDialog__new_4 this 0:i64 (deref l_dim) (deref l_newName))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_MENUEVENT)))
            (jm_put_4__hSOSU (MyFrame__uget_guiLog this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "newJMenuItemActionPerformed") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_openGraphics_0 i64 -> i64
fn MyFrame__m_openGraphics_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (MyFrame__uget_logUtil this) (jr_str "Starting") this (jr_str "openImageJMenuItemActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (MyFrame__uget_fileJDialog this) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_MENUEVENT)))
            (jm_put_4__hSOSU (MyFrame__uget_guiLog this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "open") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_export_0 i64 -> i64
fn MyFrame__m_export_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_workAreaJPanel : i64 = (jm_getSelectedComponent_0 (MyFrame__uget_jTabbedPane this))
        if ((deref jexc) != 0:i64)
            break;
        local l_file : i64 = (File__new_1 (jr_concat (jr_concat (jr_concat (MyFrame__uget_SAVE_PATH this) (jr_str "/")) (jm_getName_0 (deref l_workAreaJPanel))) (MyFrame__uget_JAVAEXTENSION this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_document : i64 = (jm_toDocument_0 (deref l_workAreaJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (MyFrame__uget_logUtil this) (jr_concat (jr_str "Export: ") (jm_toString_1__hO__xDocument (DomHelper__s_getInstance_0) (deref l_document))) this (jr_str "exportJMenuItem1ActionPerformed"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_export_3__hOSO__xFile_String_Document (MyFrame__uget_xslHelper this) (deref l_file) (jr_concat (jr_concat (MyFrame__sget_TEMPLATE_EXPORT_PATH) (jr_str "/")) (MyFrame__uget_JAVA_TEMPLATE this)) (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_MENUEVENT)))
            (jm_put_4__hSOSU (MyFrame__uget_guiLog this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "export") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_save_0 i64 -> i64
fn MyFrame__m_save_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_workAreaJPanel : i64 = (jm_getSelectedComponent_0 (MyFrame__uget_jTabbedPane this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_save_2__hOU (DomHelper__s_getInstance_0) (File__new_1 (jr_concat (jr_concat (jr_concat (MyFrame__uget_SAVE_PATH this) (jr_str "/")) (jm_getName_0 (deref l_workAreaJPanel))) (MyFrame__uget_SAVEEXTENSION this))) (jm_toDocument_0 (deref l_workAreaJPanel)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_MENUEVENT)))
            (jm_put_4__hSOSU (MyFrame__uget_guiLog this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jgetf_SAVE (MyFrame__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_onHashMap_1__pO__xHashMap i64 i64 -> i64
fn MyFrame__m_onHashMap_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    local l_angleIncrementInteger : i64 = (jm_get_1__hU (deref l_hashMap) (Integer__s_valueOf_1__hI 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalRotationInteger : i64 = (jm_get_1__hU (deref l_hashMap) (Integer__s_valueOf_1__hI 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_autoRotate_2__hII (jm_getSelectedWorkArea_0 this) (jm_intValue_0 (deref l_angleIncrementInteger)) (jm_intValue_0 (deref l_totalRotationInteger)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_getSelectedWorkArea_0 i64 -> i64
fn MyFrame__m_getSelectedWorkArea_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSelectedComponent_0 (MyFrame__uget_jTabbedPane this))
# jsig MyFrame__m_updateSelectedWorkArea_0 i64 -> i64
fn MyFrame__m_updateSelectedWorkArea_0 (this)
    returning i64
    let this = (jI this)
    local l_numberOfTabs : i64 = (jm_getTabCount_0 (MyFrame__uget_jTabbedPane this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N91714 : bool = true
    loop ()
        if (not (deref jfirst_N91714))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N91714 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfTabs)))))
            break;
        local l_workAreaJPanel : i64 = (jm_getComponentAt_1__hI (MyFrame__uget_jTabbedPane this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_deselect_0 (deref l_workAreaJPanel))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_workAreaJPanel : i64 = (jm_getSelectedComponent_0 (MyFrame__uget_jTabbedPane this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_workAreaJPanel) != 0:i64)))
        (jm_select_0 (deref l_workAreaJPanel))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MyFrame__m_add_1__pO__xWorkAreaJPanelInterface i64 i64 -> i64
fn MyFrame__m_add_1__pO__xWorkAreaJPanelInterface (this p_newCanvasInterface)
    returning i64
    let this = (jI this)
    let p_newCanvasInterface = (jI p_newCanvasInterface)
    local l_newCanvasInterface : i64 = p_newCanvasInterface
    loop ()
        (MyFrame__uset_numberOfWorkAreas this (ji ((MyFrame__uget_numberOfWorkAreas this) + 1:i64)))
        if (jt (jb ((MyFrame__uget_numberOfWorkAreas this) == (MyFrame__sget_MAXWORKAREAS))))
            (jthrow (Exception__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_addTab_2__hSO__xString_JPanel (MyFrame__uget_jTabbedPane this) (jm_getName_0 (deref l_newCanvasInterface)) (deref l_newCanvasInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setSelectedComponent_1__hO__xJPanel (MyFrame__uget_jTabbedPane this) (deref l_newCanvasInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_animationThread : i64 = (Thread__new_1 (deref l_newCanvasInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_start_0 (deref l_animationThread))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateSelectedWorkArea_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (LOGGING__s_contains_1__hU (LOGGING__sget_GRAPHICSCREATION)))
            (jm_put_4__hSOSU (MyFrame__uget_guiLog this) (jgetf_EXCEPTION (MyFrame__uget_commonStrings this)) this (jr_str "addNewCanvas") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_keyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn MyFrame__m_keyPressed_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    (jm_keyPressed_1__hO__xAwtKeyEvent (jm_getSelectedWorkArea_0 this) (deref l_keyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFrame__m_keyReleased_1__pO__xAwtKeyEvent i64 i64 -> i64
fn MyFrame__m_keyReleased_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig MyFrame__m_keyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn MyFrame__m_keyTyped_1__pO__xAwtKeyEvent (this p_keyEvent)
    returning i64
    let this = (jI this)
    let p_keyEvent = (jI p_keyEvent)
    local l_keyEvent : i64 = p_keyEvent
    return 0:i64
# jsig MyFrame__s_main_1__pA i64 -> i64
fn MyFrame__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (MyFrame__clinit)
    local l_args : i64 = p_args
    loop ()
        (AngleFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_0 (SmallIntegerSingletonFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_show_0 (MyFrame__new_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSNSU (deref l_logUtil) (jgetf_EXCEPTION (CommonStrings__s_getInstance_0)) 0:i64 (jr_str "main") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_1 extends WindowAdapter
# jfield MyFrame_1 jouter
# jouter MyFrame_1 MyFrame
# jsig MyFrame_1__clinit -> i64
fn MyFrame_1__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_1__initFields i64 -> i64
fn MyFrame_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_1__new_1 i64 -> i64
fn MyFrame_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_1) (deref jsize_MyFrame_1))
    (MyFrame_1__uset_jouter (deref this) p_jouter)
    (WindowAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_1__m_windowClosing_1__pO__xAwtWindowEvent i64 i64 -> i64
fn MyFrame_1__m_windowClosing_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_1__u_exitForm_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_2 extends ActionListener
# jfield MyFrame_2 jouter
# jouter MyFrame_2 MyFrame
# jsig MyFrame_2__clinit -> i64
fn MyFrame_2__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_2__initFields i64 -> i64
fn MyFrame_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_2__new_1 i64 -> i64
fn MyFrame_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_2) (deref jsize_MyFrame_2))
    (MyFrame_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_2__u_jButton2ActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_3 extends ActionListener
# jfield MyFrame_3 jouter
# jouter MyFrame_3 MyFrame
# jsig MyFrame_3__clinit -> i64
fn MyFrame_3__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_3__initFields i64 -> i64
fn MyFrame_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_3__new_1 i64 -> i64
fn MyFrame_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_3) (deref jsize_MyFrame_3))
    (MyFrame_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_3__u_saveJButtonActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_4 extends ActionListener
# jfield MyFrame_4 jouter
# jouter MyFrame_4 MyFrame
# jsig MyFrame_4__clinit -> i64
fn MyFrame_4__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_4__initFields i64 -> i64
fn MyFrame_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_4__new_1 i64 -> i64
fn MyFrame_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_4) (deref jsize_MyFrame_4))
    (MyFrame_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_4__u_jButton1ActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_5 extends ActionListener
# jfield MyFrame_5 jouter
# jouter MyFrame_5 MyFrame
# jsig MyFrame_5__clinit -> i64
fn MyFrame_5__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_5__initFields i64 -> i64
fn MyFrame_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_5__new_1 i64 -> i64
fn MyFrame_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_5) (deref jsize_MyFrame_5))
    (MyFrame_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_5__u_openJButtonActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_6 extends MouseAdapter
# jfield MyFrame_6 jouter
# jouter MyFrame_6 MyFrame
# jsig MyFrame_6__clinit -> i64
fn MyFrame_6__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_6__initFields i64 -> i64
fn MyFrame_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_6__new_1 i64 -> i64
fn MyFrame_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_6) (deref jsize_MyFrame_6))
    (MyFrame_6__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_6__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_6__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_6__u_playJButtonMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_7 extends MouseAdapter
# jfield MyFrame_7 jouter
# jouter MyFrame_7 MyFrame
# jsig MyFrame_7__clinit -> i64
fn MyFrame_7__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_7__initFields i64 -> i64
fn MyFrame_7__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_7__new_1 i64 -> i64
fn MyFrame_7__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_7) (deref jsize_MyFrame_7))
    (MyFrame_7__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_7__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_7__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_7__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_7__u_stopJjButtonMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_8 extends ChangeListener
# jfield MyFrame_8 jouter
# jouter MyFrame_8 MyFrame
# jsig MyFrame_8__clinit -> i64
fn MyFrame_8__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_8__initFields i64 -> i64
fn MyFrame_8__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_8__new_1 i64 -> i64
fn MyFrame_8__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_8) (deref jsize_MyFrame_8))
    (MyFrame_8__uset_jouter (deref this) p_jouter)
    (ChangeListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_8__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_8__m_stateChanged_1__pO__xChangeEvent i64 i64 -> i64
fn MyFrame_8__m_stateChanged_1__pO__xChangeEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_8__u_jTabbedPaneStateChanged_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_9 extends ActionListener
# jfield MyFrame_9 jouter
# jouter MyFrame_9 MyFrame
# jsig MyFrame_9__clinit -> i64
fn MyFrame_9__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_9__initFields i64 -> i64
fn MyFrame_9__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_9__new_1 i64 -> i64
fn MyFrame_9__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_9) (deref jsize_MyFrame_9))
    (MyFrame_9__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_9__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_9__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_9__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_9__u_fileJMenuActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_10 extends ActionListener
# jfield MyFrame_10 jouter
# jouter MyFrame_10 MyFrame
# jsig MyFrame_10__clinit -> i64
fn MyFrame_10__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_10__initFields i64 -> i64
fn MyFrame_10__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_10__new_1 i64 -> i64
fn MyFrame_10__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_10) (deref jsize_MyFrame_10))
    (MyFrame_10__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_10__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_10__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_10__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_10__u_newJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_11 extends ActionListener
# jfield MyFrame_11 jouter
# jouter MyFrame_11 MyFrame
# jsig MyFrame_11__clinit -> i64
fn MyFrame_11__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_11__initFields i64 -> i64
fn MyFrame_11__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_11__new_1 i64 -> i64
fn MyFrame_11__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_11) (deref jsize_MyFrame_11))
    (MyFrame_11__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_11__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_11__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_11__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_11__u_openJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_12 extends MouseAdapter
# jfield MyFrame_12 jouter
# jouter MyFrame_12 MyFrame
# jsig MyFrame_12__clinit -> i64
fn MyFrame_12__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_12__initFields i64 -> i64
fn MyFrame_12__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_12__new_1 i64 -> i64
fn MyFrame_12__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_12) (deref jsize_MyFrame_12))
    (MyFrame_12__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_12__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_12__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_12__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_12__u_saveJMenuItemMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_13 extends ActionListener
# jfield MyFrame_13 jouter
# jouter MyFrame_13 MyFrame
# jsig MyFrame_13__clinit -> i64
fn MyFrame_13__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_13__initFields i64 -> i64
fn MyFrame_13__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_13__new_1 i64 -> i64
fn MyFrame_13__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_13) (deref jsize_MyFrame_13))
    (MyFrame_13__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_13__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_13__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_13__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_13__u_exportJMenuItem1ActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_14 extends ActionListener
# jfield MyFrame_14 jouter
# jouter MyFrame_14 MyFrame
# jsig MyFrame_14__clinit -> i64
fn MyFrame_14__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_14__initFields i64 -> i64
fn MyFrame_14__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_14__new_1 i64 -> i64
fn MyFrame_14__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_14) (deref jsize_MyFrame_14))
    (MyFrame_14__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_14__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_14__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_14__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_14__u_exitJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_15 extends MouseAdapter
# jfield MyFrame_15 jouter
# jouter MyFrame_15 MyFrame
# jsig MyFrame_15__clinit -> i64
fn MyFrame_15__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_15__initFields i64 -> i64
fn MyFrame_15__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_15__new_1 i64 -> i64
fn MyFrame_15__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_15) (deref jsize_MyFrame_15))
    (MyFrame_15__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_15__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_15__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_15__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_15__u_zoomInJMenuItemMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_16 extends MouseAdapter
# jfield MyFrame_16 jouter
# jouter MyFrame_16 MyFrame
# jsig MyFrame_16__clinit -> i64
fn MyFrame_16__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_16__initFields i64 -> i64
fn MyFrame_16__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_16__new_1 i64 -> i64
fn MyFrame_16__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_16) (deref jsize_MyFrame_16))
    (MyFrame_16__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_16__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_16__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_16__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_16__u_zoomOutJMenuItemMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_17 extends MouseAdapter
# jfield MyFrame_17 jouter
# jouter MyFrame_17 MyFrame
# jsig MyFrame_17__clinit -> i64
fn MyFrame_17__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_17__initFields i64 -> i64
fn MyFrame_17__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_17__new_1 i64 -> i64
fn MyFrame_17__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_17) (deref jsize_MyFrame_17))
    (MyFrame_17__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_17__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_17__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_17__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_17__u_explodeAllJMenuItemMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_18 extends ActionListener
# jfield MyFrame_18 jouter
# jouter MyFrame_18 MyFrame
# jsig MyFrame_18__clinit -> i64
fn MyFrame_18__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_18__initFields i64 -> i64
fn MyFrame_18__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_18__new_1 i64 -> i64
fn MyFrame_18__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_18) (deref jsize_MyFrame_18))
    (MyFrame_18__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_18__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_18__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_18__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_18__u_frameJMenuActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_19 extends ActionListener
# jfield MyFrame_19 jouter
# jouter MyFrame_19 MyFrame
# jsig MyFrame_19__clinit -> i64
fn MyFrame_19__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_19__initFields i64 -> i64
fn MyFrame_19__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_19__new_1 i64 -> i64
fn MyFrame_19__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_19) (deref jsize_MyFrame_19))
    (MyFrame_19__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_19__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_19__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_19__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_19__u_centerJMenuItemActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_20 extends MouseAdapter
# jfield MyFrame_20 jouter
# jouter MyFrame_20 MyFrame
# jsig MyFrame_20__clinit -> i64
fn MyFrame_20__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_20__initFields i64 -> i64
fn MyFrame_20__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_20__new_1 i64 -> i64
fn MyFrame_20__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_20) (deref jsize_MyFrame_20))
    (MyFrame_20__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_20__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_20__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_20__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_20__u_autoExplodeJMenuItemMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_21 extends ActionListener
# jfield MyFrame_21 jouter
# jouter MyFrame_21 MyFrame
# jsig MyFrame_21__clinit -> i64
fn MyFrame_21__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_21__initFields i64 -> i64
fn MyFrame_21__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_21__new_1 i64 -> i64
fn MyFrame_21__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_21) (deref jsize_MyFrame_21))
    (MyFrame_21__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_21__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_21__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn MyFrame_21__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_21__u_jMenuItem1ActionPerformed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MyFrame_22 extends MouseAdapter
# jfield MyFrame_22 jouter
# jouter MyFrame_22 MyFrame
# jsig MyFrame_22__clinit -> i64
fn MyFrame_22__clinit ()
    returning i64
    return 0:i64
# jsig MyFrame_22__initFields i64 -> i64
fn MyFrame_22__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFrame_22__new_1 i64 -> i64
fn MyFrame_22__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MyFrame_22) (deref jsize_MyFrame_22))
    (MyFrame_22__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFrame_22__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFrame_22__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn MyFrame_22__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (MyFrame_22__u_autoRotateGenerationJMenuItemMousePressed_1__hU__xAwtWindowEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

