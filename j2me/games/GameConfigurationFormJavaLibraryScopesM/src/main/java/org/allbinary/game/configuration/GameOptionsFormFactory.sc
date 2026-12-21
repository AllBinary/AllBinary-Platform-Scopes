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
# jpackage org.allbinary.game.configuration
# jclass GameOptionsFormFactory extends Object
# jfield GameOptionsFormFactory logUtil
global GameOptionsFormFactory__sinit = 0:i64
global GameOptionsFormFactory__sv_instance = 0:i64
# jsig GameOptionsFormFactory__sget_instance -> i64
fn GameOptionsFormFactory__sget_instance ()
    returning i64
    (GameOptionsFormFactory__clinit)
    return (deref GameOptionsFormFactory__sv_instance)
# jsig GameOptionsFormFactory__sset_instance i64 -> i64
fn GameOptionsFormFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameOptionsFormFactory__clinit)
    GameOptionsFormFactory__sv_instance = v
    return v
# jsig GameOptionsFormFactory__clinit -> i64
fn GameOptionsFormFactory__clinit ()
    returning i64
    if ((deref GameOptionsFormFactory__sinit) != 0:i64)
        return 0:i64
    GameOptionsFormFactory__sinit = 1:i64
    (Object__clinit)
    GameOptionsFormFactory__sv_instance = (GameOptionsFormFactory__new_0)
    return 0:i64
# jsig GameOptionsFormFactory__initFields i64 -> i64
fn GameOptionsFormFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameOptionsFormFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameOptionsFormFactory__init_0 i64 -> i64
fn GameOptionsFormFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameOptionsFormFactory__initFields this)
    return 0:i64
# jsig GameOptionsFormFactory__new_0 -> i64
fn GameOptionsFormFactory__new_0 ()
    returning i64
    (GameOptionsFormFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameOptionsFormFactory) (deref jsize_GameOptionsFormFactory))
    (GameOptionsFormFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameOptionsFormFactory__s_getInstance_0 -> i64
fn GameOptionsFormFactory__s_getInstance_0 ()
    returning i64
    (GameOptionsFormFactory__clinit)
    return (GameOptionsFormFactory__sget_instance)
# jsig GameOptionsFormFactory__m_init_4__pOSOO__xCommandListener_String_BasicColor_BasicColor i64 i64 i64 i64 i64 -> i64
fn GameOptionsFormFactory__m_init_4__pOSOO__xCommandListener_String_BasicColor_BasicColor (this p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_commandListener : i64 = p_commandListener
    local l_title : i64 = p_title
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    loop ()
        return (GameOptionsForm__new_4 (deref l_commandListener) (deref l_title) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor))

