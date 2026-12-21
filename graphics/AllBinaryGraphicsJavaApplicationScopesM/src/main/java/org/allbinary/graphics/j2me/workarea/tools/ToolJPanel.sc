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
# jpackage org.allbinary.graphics.j2me.workarea.tools
# jclass ToolJPanel extends JPanel
# jfield ToolJPanel arcJButton charJButton colorJList colorJPanel dottedArcJButton dottedFillArcJButton dottedFillRectJButton dottedFillRountRectJButton dottedLineJButton dottedRectButton fillArcJButton fillRectJButton fillRoundRectJButton imageJButton lineJButton rectJButton roundRectJButton stringJButton
global ToolJPanel__sinit = 0:i64
# jsig ToolJPanel__clinit -> i64
fn ToolJPanel__clinit ()
    returning i64
    if ((deref ToolJPanel__sinit) != 0:i64)
        return 0:i64
    ToolJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ToolJPanel__initFields i64 -> i64
fn ToolJPanel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel__init_0 i64 -> i64
fn ToolJPanel__init_0 (this)
    returning i64
    let this = (jI this)
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__new_0 -> i64
fn ToolJPanel__new_0 ()
    returning i64
    (ToolJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ToolJPanel) (deref jsize_ToolJPanel))
    (ToolJPanel__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel__m_initComponents_0 i64 -> i64
fn ToolJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    (ToolJPanel__uset_lineJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_rectJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_arcJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_stringJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_charJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_roundRectJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_imageJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_fillArcJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_fillRectJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_fillRoundRectJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_dottedLineJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_dottedRectButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_dottedArcJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_dottedFillRectJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_dottedFillArcJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_dottedFillRountRectJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_colorJPanel this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__uset_colorJList this (JList__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout this (GridLayout__new_2 17:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_lineJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_lineJButton this) (LinesGraphicItem__s_getStaticName_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_lineJButton this) (ToolJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_lineJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_rectJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_rectJButton this) (jr_str "Rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_rectJButton this) (ToolJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_rectJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_arcJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_arcJButton this) (jr_str "Arc"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_arcJButton this) (ToolJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_arcJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_stringJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_stringJButton this) (jr_str "String"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_stringJButton this) (ToolJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_stringJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_charJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_charJButton this) (jr_str "Char"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_charJButton this) (ToolJPanel_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_charJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_roundRectJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_roundRectJButton this) (jr_str "Round Rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_roundRectJButton this) (ToolJPanel_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_roundRectJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_imageJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_imageJButton this) (jr_str "Image"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_imageJButton this) (ToolJPanel_7__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_imageJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_fillArcJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_fillArcJButton this) (jr_str "Fill Arc"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_fillArcJButton this) (ToolJPanel_8__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_fillArcJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_fillRectJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_fillRectJButton this) (jr_str "Fill Rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_fillRectJButton this) (ToolJPanel_9__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_fillRectJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_fillRoundRectJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_fillRoundRectJButton this) (jr_str "Fill Rnd Rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_fillRoundRectJButton this) (ToolJPanel_10__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_fillRoundRectJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_dottedLineJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_dottedLineJButton this) (jr_str "Dot Line"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_dottedLineJButton this) (ToolJPanel_11__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_dottedLineJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_dottedRectButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_dottedRectButton this) (jr_str "Dot Rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_dottedRectButton this) (ToolJPanel_12__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_dottedRectButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_dottedArcJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_dottedArcJButton this) (jr_str "Dot Arc"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_dottedArcJButton this) (ToolJPanel_13__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_dottedArcJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_dottedFillRectJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_dottedFillRectJButton this) (jr_str "Dot Fill Rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_dottedFillRectJButton this) (ToolJPanel_14__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_dottedFillRectJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_dottedFillArcJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_dottedFillArcJButton this) (jr_str "Dot Fill Arc"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_dottedFillArcJButton this) (ToolJPanel_15__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_dottedFillArcJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (ToolJPanel__uget_dottedFillRountRectJButton this) (Font__new_3 (jr_str "Dialog") 0:i64 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ToolJPanel__uget_dottedFillRountRectJButton this) (jr_str "Dot Fill Rnd Rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMouseListener_1__hO__xMouseAdapter (ToolJPanel__uget_dottedFillRountRectJButton this) (ToolJPanel_16__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_dottedFillRountRectJButton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGridLayout (ToolJPanel__uget_colorJPanel this) (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ToolJPanel__uget_colorJPanel this) (ToolJPanel__uget_colorJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel__u_add_1__hO this (ToolJPanel__uget_colorJPanel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_dottedFillRountRectJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_dottedFillRountRectJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_dottedFillRountRectJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_dottedFillArcJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_dottedFillArcJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_dottedFillArcJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_dottedFillRectJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_dottedFillRectJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_dottedFillRectJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_dottedArcJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_dottedArcJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_dottedArcJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_dottedRectButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_dottedRectButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_dottedRectButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_dottedLineJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_dottedLineJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_dottedLineJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_fillRoundRectJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_fillRoundRectJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_fillRoundRectJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_fillRectJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_fillRectJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_fillRectJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_fillArcJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_fillArcJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_fillArcJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_imageJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_imageJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_imageJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_roundRectJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_roundRectJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_roundRectJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_charJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_charJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_charJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_stringJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_stringJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_stringJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_arcJButtonMousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_arcJButtonMousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_arcJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_rectJButtonMouseClicked_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_rectJButtonMouseClicked_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_rectJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToolJPanel__m_lineJButtonMouseClicked_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel__m_lineJButtonMouseClicked_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_setSelectedTool_1__hS (ToolFactory__s_getInstance_0) (jm_getText_0 (ToolJPanel__uget_lineJButton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_1 extends MouseAdapter
# jfield ToolJPanel_1 jouter
# jouter ToolJPanel_1 ToolJPanel
# jsig ToolJPanel_1__clinit -> i64
fn ToolJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_1__initFields i64 -> i64
fn ToolJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_1__new_1 i64 -> i64
fn ToolJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_1) (deref jsize_ToolJPanel_1))
    (ToolJPanel_1__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_1__m_mouseClicked_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_1__m_mouseClicked_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_1__u_lineJButtonMouseClicked_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_2 extends MouseAdapter
# jfield ToolJPanel_2 jouter
# jouter ToolJPanel_2 ToolJPanel
# jsig ToolJPanel_2__clinit -> i64
fn ToolJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_2__initFields i64 -> i64
fn ToolJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_2__new_1 i64 -> i64
fn ToolJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_2) (deref jsize_ToolJPanel_2))
    (ToolJPanel_2__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_2__m_mouseClicked_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_2__m_mouseClicked_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_2__u_rectJButtonMouseClicked_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_3 extends MouseAdapter
# jfield ToolJPanel_3 jouter
# jouter ToolJPanel_3 ToolJPanel
# jsig ToolJPanel_3__clinit -> i64
fn ToolJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_3__initFields i64 -> i64
fn ToolJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_3__new_1 i64 -> i64
fn ToolJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_3) (deref jsize_ToolJPanel_3))
    (ToolJPanel_3__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_3__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_3__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_3__u_arcJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_4 extends MouseAdapter
# jfield ToolJPanel_4 jouter
# jouter ToolJPanel_4 ToolJPanel
# jsig ToolJPanel_4__clinit -> i64
fn ToolJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_4__initFields i64 -> i64
fn ToolJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_4__new_1 i64 -> i64
fn ToolJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_4) (deref jsize_ToolJPanel_4))
    (ToolJPanel_4__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_4__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_4__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_4__u_stringJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_5 extends MouseAdapter
# jfield ToolJPanel_5 jouter
# jouter ToolJPanel_5 ToolJPanel
# jsig ToolJPanel_5__clinit -> i64
fn ToolJPanel_5__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_5__initFields i64 -> i64
fn ToolJPanel_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_5__new_1 i64 -> i64
fn ToolJPanel_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_5) (deref jsize_ToolJPanel_5))
    (ToolJPanel_5__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_5__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_5__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_5__u_charJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_6 extends MouseAdapter
# jfield ToolJPanel_6 jouter
# jouter ToolJPanel_6 ToolJPanel
# jsig ToolJPanel_6__clinit -> i64
fn ToolJPanel_6__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_6__initFields i64 -> i64
fn ToolJPanel_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_6__new_1 i64 -> i64
fn ToolJPanel_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_6) (deref jsize_ToolJPanel_6))
    (ToolJPanel_6__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_6__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_6__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_6__u_roundRectJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_7 extends MouseAdapter
# jfield ToolJPanel_7 jouter
# jouter ToolJPanel_7 ToolJPanel
# jsig ToolJPanel_7__clinit -> i64
fn ToolJPanel_7__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_7__initFields i64 -> i64
fn ToolJPanel_7__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_7__new_1 i64 -> i64
fn ToolJPanel_7__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_7) (deref jsize_ToolJPanel_7))
    (ToolJPanel_7__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_7__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_7__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_7__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_7__u_imageJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_8 extends MouseAdapter
# jfield ToolJPanel_8 jouter
# jouter ToolJPanel_8 ToolJPanel
# jsig ToolJPanel_8__clinit -> i64
fn ToolJPanel_8__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_8__initFields i64 -> i64
fn ToolJPanel_8__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_8__new_1 i64 -> i64
fn ToolJPanel_8__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_8) (deref jsize_ToolJPanel_8))
    (ToolJPanel_8__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_8__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_8__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_8__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_8__u_fillArcJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_9 extends MouseAdapter
# jfield ToolJPanel_9 jouter
# jouter ToolJPanel_9 ToolJPanel
# jsig ToolJPanel_9__clinit -> i64
fn ToolJPanel_9__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_9__initFields i64 -> i64
fn ToolJPanel_9__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_9__new_1 i64 -> i64
fn ToolJPanel_9__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_9) (deref jsize_ToolJPanel_9))
    (ToolJPanel_9__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_9__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_9__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_9__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_9__u_fillRectJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_10 extends MouseAdapter
# jfield ToolJPanel_10 jouter
# jouter ToolJPanel_10 ToolJPanel
# jsig ToolJPanel_10__clinit -> i64
fn ToolJPanel_10__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_10__initFields i64 -> i64
fn ToolJPanel_10__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_10__new_1 i64 -> i64
fn ToolJPanel_10__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_10) (deref jsize_ToolJPanel_10))
    (ToolJPanel_10__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_10__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_10__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_10__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_10__u_fillRoundRectJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_11 extends MouseAdapter
# jfield ToolJPanel_11 jouter
# jouter ToolJPanel_11 ToolJPanel
# jsig ToolJPanel_11__clinit -> i64
fn ToolJPanel_11__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_11__initFields i64 -> i64
fn ToolJPanel_11__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_11__new_1 i64 -> i64
fn ToolJPanel_11__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_11) (deref jsize_ToolJPanel_11))
    (ToolJPanel_11__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_11__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_11__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_11__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_11__u_dottedLineJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_12 extends MouseAdapter
# jfield ToolJPanel_12 jouter
# jouter ToolJPanel_12 ToolJPanel
# jsig ToolJPanel_12__clinit -> i64
fn ToolJPanel_12__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_12__initFields i64 -> i64
fn ToolJPanel_12__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_12__new_1 i64 -> i64
fn ToolJPanel_12__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_12) (deref jsize_ToolJPanel_12))
    (ToolJPanel_12__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_12__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_12__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_12__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_12__u_dottedRectButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_13 extends MouseAdapter
# jfield ToolJPanel_13 jouter
# jouter ToolJPanel_13 ToolJPanel
# jsig ToolJPanel_13__clinit -> i64
fn ToolJPanel_13__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_13__initFields i64 -> i64
fn ToolJPanel_13__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_13__new_1 i64 -> i64
fn ToolJPanel_13__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_13) (deref jsize_ToolJPanel_13))
    (ToolJPanel_13__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_13__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_13__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_13__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_13__u_dottedArcJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_14 extends MouseAdapter
# jfield ToolJPanel_14 jouter
# jouter ToolJPanel_14 ToolJPanel
# jsig ToolJPanel_14__clinit -> i64
fn ToolJPanel_14__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_14__initFields i64 -> i64
fn ToolJPanel_14__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_14__new_1 i64 -> i64
fn ToolJPanel_14__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_14) (deref jsize_ToolJPanel_14))
    (ToolJPanel_14__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_14__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_14__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_14__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_14__u_dottedFillRectJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_15 extends MouseAdapter
# jfield ToolJPanel_15 jouter
# jouter ToolJPanel_15 ToolJPanel
# jsig ToolJPanel_15__clinit -> i64
fn ToolJPanel_15__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_15__initFields i64 -> i64
fn ToolJPanel_15__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_15__new_1 i64 -> i64
fn ToolJPanel_15__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_15) (deref jsize_ToolJPanel_15))
    (ToolJPanel_15__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_15__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_15__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_15__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_15__u_dottedFillArcJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ToolJPanel_16 extends MouseAdapter
# jfield ToolJPanel_16 jouter
# jouter ToolJPanel_16 ToolJPanel
# jsig ToolJPanel_16__clinit -> i64
fn ToolJPanel_16__clinit ()
    returning i64
    return 0:i64
# jsig ToolJPanel_16__initFields i64 -> i64
fn ToolJPanel_16__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToolJPanel_16__new_1 i64 -> i64
fn ToolJPanel_16__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ToolJPanel_16) (deref jsize_ToolJPanel_16))
    (ToolJPanel_16__uset_jouter (deref this) p_jouter)
    (MouseAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToolJPanel_16__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToolJPanel_16__m_mousePressed_1__pO__xMouseEvent i64 i64 -> i64
fn ToolJPanel_16__m_mousePressed_1__pO__xMouseEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ToolJPanel_16__u_dottedFillRountRectJButtonMousePressed_1__hU__xMouseEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

