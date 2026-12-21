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
# jclass BasicTextJDialog extends JDialog
# jfield BasicTextJDialog closeListenerInterface jButton1 textJLabel
global BasicTextJDialog__sinit = 0:i64
# jsig BasicTextJDialog__clinit -> i64
fn BasicTextJDialog__clinit ()
    returning i64
    if ((deref BasicTextJDialog__sinit) != 0:i64)
        return 0:i64
    BasicTextJDialog__sinit = 1:i64
    (JDialog__clinit)
    return 0:i64
# jsig BasicTextJDialog__initFields i64 -> i64
fn BasicTextJDialog__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicTextJDialog__init_3 i64 i64 i64 i64 -> i64
fn BasicTextJDialog__init_3 (this p_parent p_modal p_text)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    let p_text = (jI p_text)
    local l_parent : i64 = p_parent
    local l_modal : i64 = p_modal
    local l_text : i64 = p_text
    (JDialog__init_2 this (deref l_parent) (deref l_modal))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextJDialog__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS this (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTextJDialog__new_3 i64 i64 i64 -> i64
fn BasicTextJDialog__new_3 (p_parent p_modal p_text)
    returning i64
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    let p_text = (jI p_text)
    (BasicTextJDialog__clinit)
    local this : i64 = (jnew (deref jcid_BasicTextJDialog) (deref jsize_BasicTextJDialog))
    (BasicTextJDialog__init_3 (deref this) p_parent p_modal p_text)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTextJDialog__m_setText_1__pS i64 i64 -> i64
fn BasicTextJDialog__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    (jm_setText_1__hS (BasicTextJDialog__uget_textJLabel this) (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTextJDialog__m_addCloseListener_1__pO__xCloseJDialogListenerInterface i64 i64 -> i64
fn BasicTextJDialog__m_addCloseListener_1__pO__xCloseJDialogListenerInterface (this p_closeListenerInterface)
    returning i64
    let this = (jI this)
    let p_closeListenerInterface = (jI p_closeListenerInterface)
    local l_closeListenerInterface : i64 = p_closeListenerInterface
    (BasicTextJDialog__uset_closeListenerInterface this (deref l_closeListenerInterface))
    return 0:i64
# jsig BasicTextJDialog__init_1 i64 i64 -> i64
fn BasicTextJDialog__init_1 (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    (JDialog__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextJDialog__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (BasicTextJDialog__uget_textJLabel this) (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTextJDialog__new_1 i64 -> i64
fn BasicTextJDialog__new_1 (p_text)
    returning i64
    let p_text = (jI p_text)
    (BasicTextJDialog__clinit)
    local this : i64 = (jnew (deref jcid_BasicTextJDialog) (deref jsize_BasicTextJDialog))
    (BasicTextJDialog__init_1 (deref this) p_text)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTextJDialog__m_initComponents_0 i64 -> i64
fn BasicTextJDialog__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (BasicTextJDialog__uset_jButton1 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextJDialog__uset_textJLabel this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextJDialog__u_setDefaultCloseOperation_1__hU this (WindowConstants__sget_DISPOSE_ON_CLOSE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (BasicTextJDialog__uget_jButton1 this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (BasicTextJDialog__uget_jButton1 this) (BasicTextJDialog_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (BasicTextJDialog__uget_textJLabel this) (jr_str "No Text Set"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 (BasicTextJDialog__u_getContentPane_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (BasicTextJDialog__u_getContentPane_0 this) (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addGroup_1__hU (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_layout)) 80:i64 80:i64 80:i64) (BasicTextJDialog__uget_jButton1 this))) (jm_addComponent_4__hOUII (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (BasicTextJDialog__uget_textJLabel this) (GroupLayout__sget_DEFAULT_SIZE) 184:i64 (Short__sget_MAX_VALUE)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_addComponent_4__hOUIU (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_layout)) 20:i64 20:i64 20:i64) (BasicTextJDialog__uget_textJLabel this) (GroupLayout__sget_PREFERRED_SIZE) 20:i64 (GroupLayout__sget_PREFERRED_SIZE)) 30:i64 30:i64 30:i64) (BasicTextJDialog__uget_jButton1 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextJDialog__u_pack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTextJDialog__m_jButton1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn BasicTextJDialog__m_jButton1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setVisible_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((BasicTextJDialog__uget_closeListenerInterface this) != 0:i64)))
        (jm_onClose_0 (BasicTextJDialog__uget_closeListenerInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicTextJDialog__s_main_1__pA i64 -> i64
fn BasicTextJDialog__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (BasicTextJDialog__clinit)
    local l_args : i64 = p_args
    (EventQueue__s_invokeLater_1__hO__xARunnable (BasicTextJDialog_2__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass BasicTextJDialog_1 extends ActionListener
# jfield BasicTextJDialog_1 jouter
# jouter BasicTextJDialog_1 BasicTextJDialog
# jsig BasicTextJDialog_1__clinit -> i64
fn BasicTextJDialog_1__clinit ()
    returning i64
    return 0:i64
# jsig BasicTextJDialog_1__initFields i64 -> i64
fn BasicTextJDialog_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicTextJDialog_1__new_1 i64 -> i64
fn BasicTextJDialog_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_BasicTextJDialog_1) (deref jsize_BasicTextJDialog_1))
    (BasicTextJDialog_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextJDialog_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTextJDialog_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn BasicTextJDialog_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (BasicTextJDialog_1__u_jButton1ActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass BasicTextJDialog_2 extends ARunnable
# jfield BasicTextJDialog_2 jouter
# jouter BasicTextJDialog_2 BasicTextJDialog
# jsig BasicTextJDialog_2__clinit -> i64
fn BasicTextJDialog_2__clinit ()
    returning i64
    return 0:i64
# jsig BasicTextJDialog_2__initFields i64 -> i64
fn BasicTextJDialog_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicTextJDialog_2__new_1 i64 -> i64
fn BasicTextJDialog_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_BasicTextJDialog_2) (deref jsize_BasicTextJDialog_2))
    (BasicTextJDialog_2__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextJDialog_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTextJDialog_2__m_run_0 i64 -> i64
fn BasicTextJDialog_2__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (BasicTextJDialog__new_3 (JFrame__new_0) 1:i64 (jr_str "Test")) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

