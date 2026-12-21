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
# jpackage org.allbinary.graphics.j2me.workarea.color
# jclass ColorChooser extends JPanel
# jfield ColorChooser jColorChooser1
global ColorChooser__sinit = 0:i64
# jsig ColorChooser__clinit -> i64
fn ColorChooser__clinit ()
    returning i64
    if ((deref ColorChooser__sinit) != 0:i64)
        return 0:i64
    ColorChooser__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ColorChooser__initFields i64 -> i64
fn ColorChooser__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorChooser__init_0 i64 -> i64
fn ColorChooser__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorChooser__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorChooser__new_0 -> i64
fn ColorChooser__new_0 ()
    returning i64
    (ColorChooser__clinit)
    local this : i64 = (jnew (deref jcid_ColorChooser) (deref jsize_ColorChooser))
    (ColorChooser__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorChooser__m_initComponents_0 i64 -> i64
fn ColorChooser__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ColorChooser__uset_jColorChooser1 this (JColorChooser__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorChooser__u_setLayout_1__hO__xBorderLayout this (BorderLayout__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorChooser__u_add_2__hOU this (ColorChooser__uget_jColorChooser1 this) (BorderLayout__sget_CENTER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

