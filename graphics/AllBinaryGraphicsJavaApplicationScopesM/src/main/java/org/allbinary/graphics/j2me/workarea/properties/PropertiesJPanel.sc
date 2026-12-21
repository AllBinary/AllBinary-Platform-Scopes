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
# jpackage org.allbinary.graphics.j2me.workarea.properties
# jclass PropertiesJPanel extends JPanel
# jfield PropertiesJPanel rotateJButton copyVerticalJButton leftJButton rotateJPanel angleJTextField workAreaPropertiesJPanel modifierJPanel upJButton jPanel8 downJButton jPanel7 rightJButton copyHorizontalJButton
global PropertiesJPanel__sinit = 0:i64
# jsig PropertiesJPanel__clinit -> i64
fn PropertiesJPanel__clinit ()
    returning i64
    if ((deref PropertiesJPanel__sinit) != 0:i64)
        return 0:i64
    PropertiesJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig PropertiesJPanel__initFields i64 -> i64
fn PropertiesJPanel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PropertiesJPanel__init_0 i64 -> i64
fn PropertiesJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PropertiesJPanel__new_0 -> i64
fn PropertiesJPanel__new_0 ()
    returning i64
    (PropertiesJPanel__clinit)
    local this : i64 = (jnew (deref jcid_PropertiesJPanel) (deref jsize_PropertiesJPanel))
    (PropertiesJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PropertiesJPanel__m_set_1__pO__xJPanel i64 i64 -> i64
fn PropertiesJPanel__m_set_1__pO__xJPanel (this p_panel)
    returning i64
    let this = (jI this)
    let p_panel = (jI p_panel)
    local l_panel : i64 = p_panel
    (jm_add_1__hO__xJPanel (PropertiesJPanel__uget_workAreaPropertiesJPanel this) (deref l_panel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PropertiesJPanel__m_initComponents_0 i64 -> i64
fn PropertiesJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (PropertiesJPanel__uset_workAreaPropertiesJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_modifierJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_copyVerticalJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_copyHorizontalJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_rotateJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_rotateJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_angleJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_jPanel7 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_upJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_downJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_jPanel8 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_leftJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__uset_rightJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__u_setLayout_1__hO__xGridLayout this (GridLayout__new_2 2:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (PropertiesJPanel__uget_workAreaPropertiesJPanel this) (GridLayout__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__u_add_1__hO this (PropertiesJPanel__uget_workAreaPropertiesJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (PropertiesJPanel__uget_modifierJPanel this) (GridLayout__new_2 6:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (PropertiesJPanel__uget_copyVerticalJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_copyVerticalJButton this) (jr_str "Copy Vertical"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_modifierJPanel this) (PropertiesJPanel__uget_copyVerticalJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (PropertiesJPanel__uget_copyHorizontalJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_copyHorizontalJButton this) (jr_str "Copy Horizontal"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_modifierJPanel this) (PropertiesJPanel__uget_copyHorizontalJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (PropertiesJPanel__uget_rotateJPanel this) (GridLayout__new_2 1:i64 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (PropertiesJPanel__uget_rotateJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_rotateJButton this) (jr_str "Rotate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_rotateJPanel this) (PropertiesJPanel__uget_rotateJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_angleJTextField this) (jr_str "Angle"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_rotateJPanel this) (PropertiesJPanel__uget_angleJTextField this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_modifierJPanel this) (PropertiesJPanel__uget_rotateJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (PropertiesJPanel__uget_jPanel7 this) (GridLayout__new_2 1:i64 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (PropertiesJPanel__uget_upJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_upJButton this) (jr_str "Up"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_jPanel7 this) (PropertiesJPanel__uget_upJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (PropertiesJPanel__uget_downJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_downJButton this) (jr_str "Down"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_jPanel7 this) (PropertiesJPanel__uget_downJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_modifierJPanel this) (PropertiesJPanel__uget_jPanel7 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (PropertiesJPanel__uget_jPanel8 this) (GridLayout__new_2 1:i64 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (PropertiesJPanel__uget_leftJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_leftJButton this) (jr_str "Left"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_jPanel8 this) (PropertiesJPanel__uget_leftJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (PropertiesJPanel__uget_rightJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (PropertiesJPanel__uget_rightJButton this) (jr_str "Right"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_jPanel8 this) (PropertiesJPanel__uget_rightJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (PropertiesJPanel__uget_modifierJPanel this) (PropertiesJPanel__uget_jPanel8 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesJPanel__u_add_1__hO this (PropertiesJPanel__uget_modifierJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

