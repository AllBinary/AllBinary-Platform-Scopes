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
# jclass ScreenListenerHandler extends Object
# jfield ScreenListenerHandler screenListenerInterface
global ScreenListenerHandler__sinit = 0:i64
global ScreenListenerHandler__sv_instance = 0:i64
# jsig ScreenListenerHandler__sget_instance -> i64
fn ScreenListenerHandler__sget_instance ()
    returning i64
    (ScreenListenerHandler__clinit)
    return (deref ScreenListenerHandler__sv_instance)
# jsig ScreenListenerHandler__sset_instance i64 -> i64
fn ScreenListenerHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScreenListenerHandler__clinit)
    ScreenListenerHandler__sv_instance = v
    return v
# jsig ScreenListenerHandler__clinit -> i64
fn ScreenListenerHandler__clinit ()
    returning i64
    if ((deref ScreenListenerHandler__sinit) != 0:i64)
        return 0:i64
    ScreenListenerHandler__sinit = 1:i64
    (Object__clinit)
    ScreenListenerHandler__sv_instance = (ScreenListenerHandler__new_0)
    return 0:i64
# jsig ScreenListenerHandler__initFields i64 -> i64
fn ScreenListenerHandler__initFields (this)
    returning i64
    let this = (jI this)
    (ScreenListenerHandler__uset_screenListenerInterface this (ScreenEmptyListener__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScreenListenerHandler__init_0 i64 -> i64
fn ScreenListenerHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScreenListenerHandler__initFields this)
# jsig ScreenListenerHandler__new_0 -> i64
fn ScreenListenerHandler__new_0 ()
    returning i64
    (ScreenListenerHandler__clinit)
    local this : i64 = (jnew (deref jcid_ScreenListenerHandler) (deref jsize_ScreenListenerHandler))
    (ScreenListenerHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenListenerHandler__s_getInstance_0 -> i64
fn ScreenListenerHandler__s_getInstance_0 ()
    returning i64
    (ScreenListenerHandler__clinit)
    return (ScreenListenerHandler__sget_instance)
# jsig ScreenListenerHandler__m_setListener_1__pO__xScreenListenerInterface i64 i64 -> i64
fn ScreenListenerHandler__m_setListener_1__pO__xScreenListenerInterface (this p_screenListenerInterface)
    returning i64
    let this = (jI this)
    let p_screenListenerInterface = (jI p_screenListenerInterface)
    local l_screenListenerInterface : i64 = p_screenListenerInterface
    (ScreenListenerHandler__uset_screenListenerInterface this (deref l_screenListenerInterface))
    return 0:i64
# jsig ScreenListenerHandler__m_fireWithState_1__pZ i64 i64 -> i64
fn ScreenListenerHandler__m_fireWithState_1__pZ (this p_isFullScreen)
    returning i64
    let this = (jI this)
    let p_isFullScreen = (jI p_isFullScreen)
    local l_isFullScreen : i64 = p_isFullScreen
    (jm_onFullScreen_1__hZ (ScreenListenerHandler__uget_screenListenerInterface this) (deref l_isFullScreen))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScreenListenerHandler__m_fire_0 i64 -> i64
fn ScreenListenerHandler__m_fire_0 (this)
    returning i64
    let this = (jI this)
    (jm_onFullScreenDisplay_0 (ScreenListenerHandler__uget_screenListenerInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

