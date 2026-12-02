#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.graphics.displayable
# jclass GameTickDisplayInfoSingleton extends Object
# jfield GameTickDisplayInfoSingleton displayInfoSingleton lastWidth lastHeight lastHalfWidth lastHalfHeight
global GameTickDisplayInfoSingleton__sinit = 0:i64
global GameTickDisplayInfoSingleton__sv_instance = 0:i64
# jsig GameTickDisplayInfoSingleton__sget_instance -> i64
fn GameTickDisplayInfoSingleton__sget_instance ()
    returning i64
    (GameTickDisplayInfoSingleton__clinit)
    return (deref GameTickDisplayInfoSingleton__sv_instance)
# jsig GameTickDisplayInfoSingleton__sset_instance i64 -> i64
fn GameTickDisplayInfoSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameTickDisplayInfoSingleton__clinit)
    GameTickDisplayInfoSingleton__sv_instance = v
    return v
# jsig GameTickDisplayInfoSingleton__clinit -> i64
fn GameTickDisplayInfoSingleton__clinit ()
    returning i64
    if ((deref GameTickDisplayInfoSingleton__sinit) != 0:i64)
        return 0:i64
    GameTickDisplayInfoSingleton__sinit = 1:i64
    (Object__clinit)
    GameTickDisplayInfoSingleton__sv_instance = (GameTickDisplayInfoSingleton__new_0)
    return 0:i64
# jsig GameTickDisplayInfoSingleton__initFields i64 -> i64
fn GameTickDisplayInfoSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (GameTickDisplayInfoSingleton__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickDisplayInfoSingleton__uset_lastWidth this (jm_getLastWidth_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickDisplayInfoSingleton__uset_lastHeight this (jm_getLastHeight_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickDisplayInfoSingleton__uset_lastHalfWidth this (jm_getLastHalfWidth_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickDisplayInfoSingleton__uset_lastHalfHeight this (jm_getLastHalfHeight_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameTickDisplayInfoSingleton__init_0 i64 -> i64
fn GameTickDisplayInfoSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameTickDisplayInfoSingleton__initFields this)
# jsig GameTickDisplayInfoSingleton__new_0 -> i64
fn GameTickDisplayInfoSingleton__new_0 ()
    returning i64
    (GameTickDisplayInfoSingleton__clinit)
    local this : i64 = (jnew (deref jcid_GameTickDisplayInfoSingleton) (deref jsize_GameTickDisplayInfoSingleton))
    (GameTickDisplayInfoSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameTickDisplayInfoSingleton__s_getInstance_0 -> i64
fn GameTickDisplayInfoSingleton__s_getInstance_0 ()
    returning i64
    (GameTickDisplayInfoSingleton__clinit)
    return (GameTickDisplayInfoSingleton__sget_instance)
# jsig GameTickDisplayInfoSingleton__m_update_0 i64 -> i64
fn GameTickDisplayInfoSingleton__m_update_0 (this)
    returning i64
    let this = (jI this)
    (GameTickDisplayInfoSingleton__uset_lastWidth this (jm_getLastWidth_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickDisplayInfoSingleton__uset_lastHeight this (jm_getLastHeight_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickDisplayInfoSingleton__uset_lastHalfWidth this (jm_getLastHalfWidth_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickDisplayInfoSingleton__uset_lastHalfHeight this (jm_getLastHalfHeight_0 (GameTickDisplayInfoSingleton__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameTickDisplayInfoSingleton__m_getLastWidth_0 i64 -> i64
fn GameTickDisplayInfoSingleton__m_getLastWidth_0 (this)
    returning i64
    let this = (jI this)
    return (GameTickDisplayInfoSingleton__uget_lastWidth this)
# jsig GameTickDisplayInfoSingleton__m_getLastHeight_0 i64 -> i64
fn GameTickDisplayInfoSingleton__m_getLastHeight_0 (this)
    returning i64
    let this = (jI this)
    return (GameTickDisplayInfoSingleton__uget_lastHeight this)
# jsig GameTickDisplayInfoSingleton__m_getLastHalfWidth_0 i64 -> i64
fn GameTickDisplayInfoSingleton__m_getLastHalfWidth_0 (this)
    returning i64
    let this = (jI this)
    return (GameTickDisplayInfoSingleton__uget_lastHalfWidth this)
# jsig GameTickDisplayInfoSingleton__m_getLastHalfHeight_0 i64 -> i64
fn GameTickDisplayInfoSingleton__m_getLastHalfHeight_0 (this)
    returning i64
    let this = (jI this)
    return (GameTickDisplayInfoSingleton__uget_lastHalfHeight this)

