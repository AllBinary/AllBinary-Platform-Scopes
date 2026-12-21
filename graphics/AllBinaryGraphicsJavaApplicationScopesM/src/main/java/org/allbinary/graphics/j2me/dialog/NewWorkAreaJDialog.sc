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
# jclass NewWorkAreaJDialog extends JDialog
# jfield NewWorkAreaJDialog parent dimension xSizeJTextField ySizeJTextField nameJTextField
global NewWorkAreaJDialog__sinit = 0:i64
# jsig NewWorkAreaJDialog__clinit -> i64
fn NewWorkAreaJDialog__clinit ()
    returning i64
    if ((deref NewWorkAreaJDialog__sinit) != 0:i64)
        return 0:i64
    NewWorkAreaJDialog__sinit = 1:i64
    (JDialog__clinit)
    return 0:i64
# jsig NewWorkAreaJDialog__initFields i64 -> i64
fn NewWorkAreaJDialog__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewWorkAreaJDialog__init_4 i64 i64 i64 i64 i64 -> i64
fn NewWorkAreaJDialog__init_4 (this p_parent p_modal p_dimension p_newName)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    let p_dimension = (jI p_dimension)
    let p_newName = (jI p_newName)
    local l_parent : i64 = p_parent
    local l_modal : i64 = p_modal
    local l_dimension : i64 = p_dimension
    local l_newName : i64 = p_newName
    (JDialog__init_2 this (deref l_parent) (deref l_modal))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewWorkAreaJDialog__initFields this)
    loop ()
        (jm_initComponents_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (NewWorkAreaJDialog__uset_parent this (deref l_parent))
        (NewWorkAreaJDialog__uset_xSizeJTextField this (JTextField__new_1 (jr_str "12")))
        if ((deref jexc) != 0:i64)
            break;
        (NewWorkAreaJDialog__uset_ySizeJTextField this (JTextField__new_1 (jr_str "12")))
        if ((deref jexc) != 0:i64)
            break;
        (NewWorkAreaJDialog__uset_nameJTextField this (JTextField__new_1 (deref l_newName)))
        if ((deref jexc) != 0:i64)
            break;
        (NewWorkAreaJDialog__uset_dimension this (deref l_dimension))
        local l_submitButton : i64 = (JButton__new_1 (jr_str "Ok"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addActionListener_1__hO__xActionListener (deref l_submitButton) (NewWorkAreaJDialog_1__new_1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setSize_2__hII this 150:i64 100:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setLayout_1__hO__xGridLayout (jm_getContentPane_0 this) (GridLayout__new_2 5:i64 2:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xJLabel (jm_getContentPane_0 this) (JLabel__new_1 (jr_str "Please enter")))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xJLabel (jm_getContentPane_0 this) (JLabel__new_1 (jr_str " the size.")))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xJLabel (jm_getContentPane_0 this) (JLabel__new_1 (jr_str "Name:")))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO (jm_getContentPane_0 this) (NewWorkAreaJDialog__uget_nameJTextField this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xJLabel (jm_getContentPane_0 this) (JLabel__new_1 (jr_str "X: ")))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO (jm_getContentPane_0 this) (NewWorkAreaJDialog__uget_xSizeJTextField this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xJLabel (jm_getContentPane_0 this) (JLabel__new_1 (jr_str "Y: ")))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO (jm_getContentPane_0 this) (NewWorkAreaJDialog__uget_ySizeJTextField this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xJButton (jm_getContentPane_0 this) (deref l_submitButton))
        if ((deref jexc) != 0:i64)
            break;
        (jm_show_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewWorkAreaJDialog__new_4 i64 i64 i64 i64 -> i64
fn NewWorkAreaJDialog__new_4 (p_parent p_modal p_dimension p_newName)
    returning i64
    let p_parent = (jI p_parent)
    let p_modal = (jI p_modal)
    let p_dimension = (jI p_dimension)
    let p_newName = (jI p_newName)
    (NewWorkAreaJDialog__clinit)
    local this : i64 = (jnew (deref jcid_NewWorkAreaJDialog) (deref jsize_NewWorkAreaJDialog))
    (NewWorkAreaJDialog__init_4 (deref this) p_parent p_modal p_dimension p_newName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewWorkAreaJDialog__m_disposeNewDialog_0 i64 -> i64
fn NewWorkAreaJDialog__m_disposeNewDialog_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_canvasWidth : i64 = (Integer__new_1 (jm_getText_0 (NewWorkAreaJDialog__uget_xSizeJTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_canvasHeight : i64 = (Integer__new_1 (jm_getText_0 (NewWorkAreaJDialog__uget_ySizeJTextField this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_newName : i64 = (jm_getText_0 (NewWorkAreaJDialog__uget_nameJTextField this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_newName) == 0:i64)))
            (jthrow (GraphicsException__new_3 (jr_str "No Name") this (jr_str "disposeNewDialog")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_workAreaJPanel : i64 = (WorkAreaJPanel__new_4 (deref l_newName) (NewWorkAreaJDialog__uget_dimension this) (jm_intValue_0 (deref l_canvasWidth)) (jm_intValue_0 (deref l_canvasHeight)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setLayout_1__hO__xGridLayout (deref l_workAreaJPanel) (GridLayout__new_2 1:i64 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xWorkAreaJPanelInterface (NewWorkAreaJDialog__uget_parent this) (deref l_workAreaJPanel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_dispose_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewWorkAreaJDialog__m_initComponents_0 i64 -> i64
fn NewWorkAreaJDialog__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (NewWorkAreaJDialog__u_addWindowListener_1__hO__xWindowAdapter this (NewWorkAreaJDialog_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewWorkAreaJDialog__u_pack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewWorkAreaJDialog__m_closeDialog_1__pO__xAwtWindowEvent i64 i64 -> i64
fn NewWorkAreaJDialog__m_closeDialog_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (NewWorkAreaJDialog__u_setVisible_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewWorkAreaJDialog__u_dispose_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewWorkAreaJDialog__s_main_1__pA i64 -> i64
fn NewWorkAreaJDialog__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (NewWorkAreaJDialog__clinit)
    local l_args : i64 = p_args
    loop ()
        (jm_show_0 (NewWorkAreaJDialog__new_4 (MyFrame__new_0) 1:i64 (Dimension__new_2 100:i64 100:i64) (jr_str "testing")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass NewWorkAreaJDialog_1 extends ActionListener
# jfield NewWorkAreaJDialog_1 jouter
# jouter NewWorkAreaJDialog_1 NewWorkAreaJDialog
# jsig NewWorkAreaJDialog_1__clinit -> i64
fn NewWorkAreaJDialog_1__clinit ()
    returning i64
    return 0:i64
# jsig NewWorkAreaJDialog_1__initFields i64 -> i64
fn NewWorkAreaJDialog_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewWorkAreaJDialog_1__new_1 i64 -> i64
fn NewWorkAreaJDialog_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_NewWorkAreaJDialog_1) (deref jsize_NewWorkAreaJDialog_1))
    (NewWorkAreaJDialog_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewWorkAreaJDialog_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewWorkAreaJDialog_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn NewWorkAreaJDialog_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        (NewWorkAreaJDialog_1__u_disposeNewDialog_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass NewWorkAreaJDialog_2 extends WindowAdapter
# jfield NewWorkAreaJDialog_2 jouter
# jouter NewWorkAreaJDialog_2 NewWorkAreaJDialog
# jsig NewWorkAreaJDialog_2__clinit -> i64
fn NewWorkAreaJDialog_2__clinit ()
    returning i64
    return 0:i64
# jsig NewWorkAreaJDialog_2__initFields i64 -> i64
fn NewWorkAreaJDialog_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewWorkAreaJDialog_2__new_1 i64 -> i64
fn NewWorkAreaJDialog_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_NewWorkAreaJDialog_2) (deref jsize_NewWorkAreaJDialog_2))
    (NewWorkAreaJDialog_2__uset_jouter (deref this) p_jouter)
    (WindowAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewWorkAreaJDialog_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewWorkAreaJDialog_2__m_windowClosing_1__pO__xAwtWindowEvent i64 i64 -> i64
fn NewWorkAreaJDialog_2__m_windowClosing_1__pO__xAwtWindowEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (NewWorkAreaJDialog_2__u_closeDialog_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

