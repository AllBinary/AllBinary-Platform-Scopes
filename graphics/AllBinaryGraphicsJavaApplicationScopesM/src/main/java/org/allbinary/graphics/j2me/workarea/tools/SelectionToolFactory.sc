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
# jclass SelectionToolFactory extends Object implements GraphicsItemInterfaceFactoryInterface
global SelectionToolFactory__sinit = 0:i64
# jsig SelectionToolFactory__clinit -> i64
fn SelectionToolFactory__clinit ()
    returning i64
    if ((deref SelectionToolFactory__sinit) != 0:i64)
        return 0:i64
    SelectionToolFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SelectionToolFactory__initFields i64 -> i64
fn SelectionToolFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionToolFactory__init_0 i64 -> i64
fn SelectionToolFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SelectionToolFactory__initFields this)
# jsig SelectionToolFactory__new_0 -> i64
fn SelectionToolFactory__new_0 ()
    returning i64
    (SelectionToolFactory__clinit)
    local this : i64 = (jnew (deref jcid_SelectionToolFactory) (deref jsize_SelectionToolFactory))
    (SelectionToolFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectionToolFactory__m_getInstance_1__pO__xCanvasJPanel i64 i64 -> i64
fn SelectionToolFactory__m_getInstance_1__pO__xCanvasJPanel (this p_canvasJPanel)
    returning i64
    let this = (jI this)
    let p_canvasJPanel = (jI p_canvasJPanel)
    local l_canvasJPanel : i64 = p_canvasJPanel
    return (SelectionTool__new_1 (deref l_canvasJPanel))

