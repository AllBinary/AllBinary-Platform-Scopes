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
# jpackage org.allbinary.graphics.j2me.dialog
# jclass RotateJDialog extends JDialog
# jfield RotateJDialog logUtil hashMap angleIncrementJTextField jButton1 jLabel1 jLabel2 jPanel1 totalRotationJTextField
global RotateJDialog__sinit = 0:i64
# jsig RotateJDialog__clinit -> i64
fn RotateJDialog__clinit ()
    returning i64
    if ((deref RotateJDialog__sinit) != 0:i64)
        return 0:i64
    RotateJDialog__sinit = 1:i64
    (JDialog__clinit)
    return 0:i64
# jsig RotateJDialog__initFields i64 -> i64
fn RotateJDialog__initFields (this)
    returning i64
    let this = (jI this)
    (RotateJDialog__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__uset_hashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotateJDialog__init_2 i64 i64 i64 -> i64
fn RotateJDialog__init_2 (this p_parent p_modal)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    local l_parent : i64 = p_parent
    local l_modal : i64 = p_modal
    (JDialog__init_2 this (deref l_parent) (deref l_modal))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotateJDialog__new_2 i64 i64 -> i64
fn RotateJDialog__new_2 (p_parent p_modal)
    returning i64
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    (RotateJDialog__clinit)
    local this : i64 = (jnew (deref jcid_RotateJDialog) (deref jsize_RotateJDialog))
    (RotateJDialog__init_2 (deref this) p_parent p_modal)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotateJDialog__m_initComponents_0 i64 -> i64
fn RotateJDialog__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (RotateJDialog__uset_angleIncrementJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__uset_totalRotationJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__uset_jPanel1 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__uset_jButton1 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__u_setDefaultCloseOperation_1__hU this (WindowConstants__sget_DISPOSE_ON_CLOSE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotateJDialog__uget_angleIncrementJTextField this) (jr_str "36"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotateJDialog__uget_jLabel1 this) (jr_str "Angle Increment:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotateJDialog__uget_totalRotationJTextField this) (jr_str "360"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotateJDialog__uget_jLabel2 this) (jr_str "Total Angular Rotation:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (RotateJDialog__uget_jButton1 this) (jr_str "OK"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (RotateJDialog__uget_jButton1 this) (RotateJDialog_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel1Layout : i64 = (GroupLayout__new_1 (RotateJDialog__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotateJDialog__uget_jPanel1 this) (deref l_jPanel1Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel1Layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_2__hII (jm_addComponent_1__hO__xJButton (jm_addGap_3__hIII (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) 62:i64 62:i64 62:i64) (RotateJDialog__uget_jButton1 this)) 62:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel1Layout) (jm_addComponent_1__hO__xJButton (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (RotateJDialog__uget_jButton1 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 (RotateJDialog__u_getContentPane_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (RotateJDialog__u_getContentPane_0 this) (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addComponent_5__hOUUUI (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (RotateJDialog__uget_jLabel1 this)) (RotateJDialog__uget_jLabel2 this))) (jgetf_UNRELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_5__hOUUIU (jm_addComponent_5__hOUUII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (RotateJDialog__uget_totalRotationJTextField this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 31:i64 (Short__sget_MAX_VALUE)) (RotateJDialog__uget_angleIncrementJTextField this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_PREFERRED_SIZE) 31:i64 (GroupLayout__sget_PREFERRED_SIZE))))) (RotateJDialog__uget_jPanel1 this) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addContainerGap_0 (jm_addComponent_4__hOUUU (jm_addPreferredGap_3__hUII (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_layout))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (RotateJDialog__uget_angleIncrementJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (RotateJDialog__uget_jLabel1 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJLabel (jm_addComponent_4__hOUUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (RotateJDialog__uget_totalRotationJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (RotateJDialog__uget_jLabel2 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 16:i64 (Short__sget_MAX_VALUE)) (RotateJDialog__uget_jPanel1 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog__u_pack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotateJDialog__m_jButton1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotateJDialog__m_jButton1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (jm_put_2__hUU (RotateJDialog__uget_hashMap this) (Integer__s_valueOf_1__hI 0:i64) (Integer__s_valueOfString_1 (jm_getText_0 (RotateJDialog__uget_angleIncrementJTextField this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hUU (RotateJDialog__uget_hashMap this) (Integer__s_valueOf_1__hI 1:i64) (Integer__s_valueOfString_1 (jm_getText_0 (RotateJDialog__uget_totalRotationJTextField this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onHashMap_1__hO (jm_getParent_0 this) (RotateJDialog__uget_hashMap this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (RotateJDialog__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "jButton1ActionPerformed"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotateJDialog__s_main_1__pA i64 -> i64
fn RotateJDialog__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (RotateJDialog__clinit)
    local l_args : i64 = p_args
    (EventQueue__s_invokeLater_1__hO__xARunnable (RotateJDialog_2__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotateJDialog_1 extends ActionListener
# jfield RotateJDialog_1 jouter
# jouter RotateJDialog_1 RotateJDialog
# jsig RotateJDialog_1__clinit -> i64
fn RotateJDialog_1__clinit ()
    returning i64
    return 0:i64
# jsig RotateJDialog_1__initFields i64 -> i64
fn RotateJDialog_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotateJDialog_1__new_1 i64 -> i64
fn RotateJDialog_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotateJDialog_1) (deref jsize_RotateJDialog_1))
    (RotateJDialog_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotateJDialog_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn RotateJDialog_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (RotateJDialog_1__u_jButton1ActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotateJDialog_2 extends ARunnable
# jfield RotateJDialog_2 jouter
# jouter RotateJDialog_2 RotateJDialog
# jsig RotateJDialog_2__clinit -> i64
fn RotateJDialog_2__clinit ()
    returning i64
    return 0:i64
# jsig RotateJDialog_2__initFields i64 -> i64
fn RotateJDialog_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotateJDialog_2__new_1 i64 -> i64
fn RotateJDialog_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotateJDialog_2) (deref jsize_RotateJDialog_2))
    (RotateJDialog_2__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotateJDialog_2__m_run_0 i64 -> i64
fn RotateJDialog_2__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_dialog : i64 = (RotateJDialog__new_2 (JFrame__new_0) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addWindowListener_1__hO__xWindowAdapter (deref l_dialog) (RotateJDialog_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVisible_1__hZ (deref l_dialog) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass RotateJDialog_3 extends WindowAdapter
# jfield RotateJDialog_3 jouter
# jouter RotateJDialog_3 RotateJDialog_2
# jsig RotateJDialog_3__clinit -> i64
fn RotateJDialog_3__clinit ()
    returning i64
    return 0:i64
# jsig RotateJDialog_3__initFields i64 -> i64
fn RotateJDialog_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotateJDialog_3__new_1 i64 -> i64
fn RotateJDialog_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_RotateJDialog_3) (deref jsize_RotateJDialog_3))
    (RotateJDialog_3__uset_jouter (deref this) p_jouter)
    (WindowAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotateJDialog_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotateJDialog_3__m_windowClosing_1__pO__xAwtWindowEvent i64 i64 -> i64
fn RotateJDialog_3__m_windowClosing_1__pO__xAwtWindowEvent (this p_e)
    returning i64
    let this = (jI this)
    let p_e = (jI p_e)
    local l_e : i64 = p_e
    (System__s_exit_1__hI 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

