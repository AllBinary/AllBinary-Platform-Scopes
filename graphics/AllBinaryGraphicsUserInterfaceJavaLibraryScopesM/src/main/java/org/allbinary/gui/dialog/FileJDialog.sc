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
# jpackage org.allbinary.gui.dialog
# jclass FileJDialog extends JDialog
# jfield FileJDialog logUtil finishedListenerInterface jFileChooser1
global FileJDialog__sinit = 0:i64
# jsig FileJDialog__clinit -> i64
fn FileJDialog__clinit ()
    returning i64
    if ((deref FileJDialog__sinit) != 0:i64)
        return 0:i64
    FileJDialog__sinit = 1:i64
    (JDialog__clinit)
    return 0:i64
# jsig FileJDialog__initFields i64 -> i64
fn FileJDialog__initFields (this)
    returning i64
    let this = (jI this)
    (FileJDialog__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileJDialog__init_0 i64 -> i64
fn FileJDialog__init_0 (this)
    returning i64
    let this = (jI this)
    (JDialog__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileJDialog__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMultiSelectionEnabled_1__hZ (jm_getJFileChooser1_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileJDialog__new_0 -> i64
fn FileJDialog__new_0 ()
    returning i64
    (FileJDialog__clinit)
    local this : i64 = (jnew (deref jcid_FileJDialog) (deref jsize_FileJDialog))
    (FileJDialog__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileJDialog__init_2 i64 i64 i64 -> i64
fn FileJDialog__init_2 (this p_parent p_modal)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    local l_parent : i64 = p_parent
    local l_modal : i64 = p_modal
    (JDialog__init_2 this (deref l_parent) (deref l_modal))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileJDialog__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMultiSelectionEnabled_1__hZ (jm_getJFileChooser1_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileJDialog__new_2 i64 i64 -> i64
fn FileJDialog__new_2 (p_parent p_modal)
    returning i64
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    (FileJDialog__clinit)
    local this : i64 = (jnew (deref jcid_FileJDialog) (deref jsize_FileJDialog))
    (FileJDialog__init_2 (deref this) p_parent p_modal)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileJDialog__m_addFinishedListener_1__pO__xFileJDialogListenerInterface i64 i64 -> i64
fn FileJDialog__m_addFinishedListener_1__pO__xFileJDialogListenerInterface (this p_finishedListenerInterface)
    returning i64
    let this = (jI this)
    let p_finishedListenerInterface = (jI p_finishedListenerInterface)
    local l_finishedListenerInterface : i64 = p_finishedListenerInterface
    (FileJDialog__uset_finishedListenerInterface this (deref l_finishedListenerInterface))
    return 0:i64
# jsig FileJDialog__m_initComponents_0 i64 -> i64
fn FileJDialog__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (FileJDialog__uset_jFileChooser1 this (JFileChooser__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileJDialog__u_setDefaultCloseOperation_1__hU this (WindowConstants__sget_DISPOSE_ON_CLOSE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (FileJDialog__uget_jFileChooser1 this) (FileJDialog_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 (FileJDialog__u_getContentPane_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (FileJDialog__u_getContentPane_0 this) (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_add_2__hUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_TRAILING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jm_addContainerGap_0 (jm_add_4__hOUUU (jm_addContainerGap_2__hUI (jm_createSequentialGroup_0 (deref l_layout)) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE)) (FileJDialog__uget_jFileChooser1 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_add_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jm_addContainerGap_2__hUI (jm_add_4__hOUIU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (FileJDialog__uget_jFileChooser1 this) (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) 357:i64 (jgetf_PREFERRED_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop))))) (jgetf_DEFAULT_SIZE (jgetf_GroupLayout (jgetf_layout (org__sget_jdesktop)))) (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileJDialog__u_pack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileJDialog__m_jFileChooser1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn FileJDialog__m_jFileChooser1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_putF_3__hSOS (FileJDialog__uget_logUtil this) (jr_concat (jr_str "Starting Action Command: ") (jr_strOf (jm_getActionCommand_0 (deref l_evt)))) this (jr_str "ActionPerformed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_files : i64 = (jm_getSelectedFiles_0 (jm_getJFileChooser1_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getActionCommand_0 (deref l_evt)) == (jgetf_CANCEL_SELECTION (jm_getJFileChooser1_0 this)))))
        (jm_setVisible_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getActionCommand_0 (deref l_evt)) == (jgetf_APPROVE_SELECTION (jm_getJFileChooser1_0 this)))))
        if (jt (jb ((jt (jb ((deref l_files) != 0:i64))) and (jt (jb ((jr_alen (deref l_files)) > 0:i64))))))
            (jm_onFiles_1__hA__xFileA (FileJDialog__uget_finishedListenerInterface this) (deref l_files))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig FileJDialog__s_main_1__pA i64 -> i64
fn FileJDialog__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (FileJDialog__clinit)
    local l_args : i64 = p_args
    (EventQueue__s_invokeLater_1__hO__xARunnable (FileJDialog_2__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileJDialog__m_getJFileChooser1_0 i64 -> i64
fn FileJDialog__m_getJFileChooser1_0 (this)
    returning i64
    let this = (jI this)
    return (FileJDialog__uget_jFileChooser1 this)
# jsig FileJDialog__m_setJFileChooser1_1__pO__xJFileChooser i64 i64 -> i64
fn FileJDialog__m_setJFileChooser1_1__pO__xJFileChooser (this p_jFileChooser1)
    returning i64
    let this = (jI this)
    let p_jFileChooser1 = (jI p_jFileChooser1)
    local l_jFileChooser1 : i64 = p_jFileChooser1
    (FileJDialog__uset_jFileChooser1 this (deref l_jFileChooser1))
    return 0:i64
# jclass FileJDialog_1 extends ActionListener
# jfield FileJDialog_1 jouter
# jouter FileJDialog_1 FileJDialog
# jsig FileJDialog_1__clinit -> i64
fn FileJDialog_1__clinit ()
    returning i64
    return 0:i64
# jsig FileJDialog_1__initFields i64 -> i64
fn FileJDialog_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileJDialog_1__new_1 i64 -> i64
fn FileJDialog_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_FileJDialog_1) (deref jsize_FileJDialog_1))
    (FileJDialog_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileJDialog_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileJDialog_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn FileJDialog_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (FileJDialog_1__u_jFileChooser1ActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass FileJDialog_2 extends ARunnable
# jfield FileJDialog_2 jouter
# jouter FileJDialog_2 FileJDialog
# jsig FileJDialog_2__clinit -> i64
fn FileJDialog_2__clinit ()
    returning i64
    return 0:i64
# jsig FileJDialog_2__initFields i64 -> i64
fn FileJDialog_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileJDialog_2__new_1 i64 -> i64
fn FileJDialog_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_FileJDialog_2) (deref jsize_FileJDialog_2))
    (FileJDialog_2__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileJDialog_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileJDialog_2__m_run_0 i64 -> i64
fn FileJDialog_2__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (FileJDialog__new_2 (JFrame__new_0) 1:i64) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

