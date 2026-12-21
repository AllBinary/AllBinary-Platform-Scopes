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
# jpackage org.allbinary.game.tracking
# jclass Tracking extends Object
global Tracking__sinit = 0:i64
# jsig Tracking__clinit -> i64
fn Tracking__clinit ()
    returning i64
    if ((deref Tracking__sinit) != 0:i64)
        return 0:i64
    Tracking__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Tracking__initFields i64 -> i64
fn Tracking__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Tracking__init_0 i64 -> i64
fn Tracking__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Tracking__initFields this)
    return 0:i64
# jsig Tracking__new_0 -> i64
fn Tracking__new_0 ()
    returning i64
    (Tracking__clinit)
    local this : i64 = (jnew (deref jcid_Tracking) (deref jsize_Tracking))
    (Tracking__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Tracking__m_paint_1__pO__xGraphics i64 i64 -> i64
fn Tracking__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

