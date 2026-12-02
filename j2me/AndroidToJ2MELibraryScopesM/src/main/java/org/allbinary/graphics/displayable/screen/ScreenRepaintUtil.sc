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
# jpackage org.allbinary.graphics.displayable.screen
# jclass ScreenRepaintUtil extends Object
global ScreenRepaintUtil__sinit = 0:i64
# jsig ScreenRepaintUtil__clinit -> i64
fn ScreenRepaintUtil__clinit ()
    returning i64
    if ((deref ScreenRepaintUtil__sinit) != 0:i64)
        return 0:i64
    ScreenRepaintUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ScreenRepaintUtil__initFields i64 -> i64
fn ScreenRepaintUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScreenRepaintUtil__init_0 i64 -> i64
fn ScreenRepaintUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScreenRepaintUtil__initFields this)
# jsig ScreenRepaintUtil__new_0 -> i64
fn ScreenRepaintUtil__new_0 ()
    returning i64
    (ScreenRepaintUtil__clinit)
    local this : i64 = (jnew (deref jcid_ScreenRepaintUtil) (deref jsize_ScreenRepaintUtil))
    (ScreenRepaintUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenRepaintUtil__s_repaint_1__pO i64 -> i64
fn ScreenRepaintUtil__s_repaint_1__pO (p_displayable)
    returning i64
    let p_displayable = (jI p_displayable)
    (ScreenRepaintUtil__clinit)
    local l_displayable : i64 = p_displayable
    local l_canvas : i64 = (deref l_displayable)
    (jm_repaint_0 (deref l_canvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

