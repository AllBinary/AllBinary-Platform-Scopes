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
# jclass ImageJPanel extends JPanel
# jfield ImageJPanel logUtil commonStrings canvasStrings isDrawn bufferedImage
global ImageJPanel__sinit = 0:i64
# jsig ImageJPanel__clinit -> i64
fn ImageJPanel__clinit ()
    returning i64
    if ((deref ImageJPanel__sinit) != 0:i64)
        return 0:i64
    ImageJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ImageJPanel__initFields i64 -> i64
fn ImageJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (ImageJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJPanel__uset_canvasStrings this (CanvasStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJPanel__uset_isDrawn this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageJPanel__init_1 i64 i64 -> i64
fn ImageJPanel__init_1 (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJPanel__uset_bufferedImage this (deref l_bufferedImage))
    (jm_setSize_2__hUU this (jm_getWidth_1__hN (ImageJPanel__uget_bufferedImage this) 0:i64) (jm_getHeight_1__hN (ImageJPanel__uget_bufferedImage this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageJPanel__new_1 i64 -> i64
fn ImageJPanel__new_1 (p_bufferedImage)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    (ImageJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ImageJPanel) (deref jsize_ImageJPanel))
    (ImageJPanel__init_1 (deref this) p_bufferedImage)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageJPanel__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ImageJPanel__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jnot (ImageJPanel__uget_isDrawn this)))
        (jm_putF_3__hSOS (ImageJPanel__uget_logUtil this) (jgetf_START (ImageJPanel__uget_commonStrings this)) this (jgetf_PAINT (ImageJPanel__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drawImage_6__hOIIUUN (deref l_graphics) (ImageJPanel__uget_bufferedImage this) 0:i64 0:i64 (jm_getWidth_1__hN (ImageJPanel__uget_bufferedImage this) 0:i64) (jm_getHeight_1__hN (ImageJPanel__uget_bufferedImage this) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ImageJPanel__uset_isDrawn this 1:i64)
        _;
    return 0:i64
# jsig ImageJPanel__m_initComponents_0 i64 -> i64
fn ImageJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 400:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGap_3__hIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) 0:i64 300:i64 (Short__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

