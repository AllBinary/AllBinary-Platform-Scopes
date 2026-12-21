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
# jclass LinesGraphicItemFactory extends Object implements GraphicsItemInterfaceFactoryInterface
global LinesGraphicItemFactory__sinit = 0:i64
# jsig LinesGraphicItemFactory__clinit -> i64
fn LinesGraphicItemFactory__clinit ()
    returning i64
    if ((deref LinesGraphicItemFactory__sinit) != 0:i64)
        return 0:i64
    LinesGraphicItemFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LinesGraphicItemFactory__initFields i64 -> i64
fn LinesGraphicItemFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LinesGraphicItemFactory__init_0 i64 -> i64
fn LinesGraphicItemFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LinesGraphicItemFactory__initFields this)
# jsig LinesGraphicItemFactory__new_0 -> i64
fn LinesGraphicItemFactory__new_0 ()
    returning i64
    (LinesGraphicItemFactory__clinit)
    local this : i64 = (jnew (deref jcid_LinesGraphicItemFactory) (deref jsize_LinesGraphicItemFactory))
    (LinesGraphicItemFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinesGraphicItemFactory__m_getInstance_1__pO__xCanvasJPanel i64 i64 -> i64
fn LinesGraphicItemFactory__m_getInstance_1__pO__xCanvasJPanel (this p_canvasJPanel)
    returning i64
    let this = (jI this)
    let p_canvasJPanel = (jI p_canvasJPanel)
    local l_canvasJPanel : i64 = p_canvasJPanel
    return (LinesGraphicItem__new_0)

