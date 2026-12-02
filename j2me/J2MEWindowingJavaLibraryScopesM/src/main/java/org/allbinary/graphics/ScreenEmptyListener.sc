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
# jpackage org.allbinary.graphics
# jclass ScreenEmptyListener extends Object implements ScreenListenerInterface
global ScreenEmptyListener__sinit = 0:i64
# jsig ScreenEmptyListener__clinit -> i64
fn ScreenEmptyListener__clinit ()
    returning i64
    if ((deref ScreenEmptyListener__sinit) != 0:i64)
        return 0:i64
    ScreenEmptyListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ScreenEmptyListener__initFields i64 -> i64
fn ScreenEmptyListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScreenEmptyListener__init_0 i64 -> i64
fn ScreenEmptyListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScreenEmptyListener__initFields this)
# jsig ScreenEmptyListener__new_0 -> i64
fn ScreenEmptyListener__new_0 ()
    returning i64
    (ScreenEmptyListener__clinit)
    local this : i64 = (jnew (deref jcid_ScreenEmptyListener) (deref jsize_ScreenEmptyListener))
    (ScreenEmptyListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenEmptyListener__m_onFullScreen_1__pZ i64 i64 -> i64
fn ScreenEmptyListener__m_onFullScreen_1__pZ (this p_isFullScreen)
    returning i64
    let this = (jI this)
    let p_isFullScreen = (jI p_isFullScreen)
    local l_isFullScreen : i64 = p_isFullScreen
    return 0:i64
# jsig ScreenEmptyListener__m_onFullScreenDisplay_0 i64 -> i64
fn ScreenEmptyListener__m_onFullScreenDisplay_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

