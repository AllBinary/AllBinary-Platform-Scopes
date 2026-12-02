#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.ag.layer.hud.basic
# jclass NumberStringHudFactory extends Object
# jfield NumberStringHudFactory NULL_NUMBER_STRING_HUD
global NumberStringHudFactory__sinit = 0:i64
global NumberStringHudFactory__sv_instance = 0:i64
# jsig NumberStringHudFactory__sget_instance -> i64
fn NumberStringHudFactory__sget_instance ()
    returning i64
    (NumberStringHudFactory__clinit)
    return (deref NumberStringHudFactory__sv_instance)
# jsig NumberStringHudFactory__sset_instance i64 -> i64
fn NumberStringHudFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (NumberStringHudFactory__clinit)
    NumberStringHudFactory__sv_instance = v
    return v
# jsig NumberStringHudFactory__clinit -> i64
fn NumberStringHudFactory__clinit ()
    returning i64
    if ((deref NumberStringHudFactory__sinit) != 0:i64)
        return 0:i64
    NumberStringHudFactory__sinit = 1:i64
    (Object__clinit)
    NumberStringHudFactory__sv_instance = (NullUtil__s_getInstance_0)
    return 0:i64
# jsig NumberStringHudFactory__initFields i64 -> i64
fn NumberStringHudFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NumberStringHudFactory__uset_NULL_NUMBER_STRING_HUD this (jm_createHud_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberStringHudFactory__init_0 i64 -> i64
fn NumberStringHudFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NumberStringHudFactory__initFields this)
# jsig NumberStringHudFactory__new_0 -> i64
fn NumberStringHudFactory__new_0 ()
    returning i64
    (NumberStringHudFactory__clinit)
    local this : i64 = (jnew (deref jcid_NumberStringHudFactory) (deref jsize_NumberStringHudFactory))
    (NumberStringHudFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NumberStringHudFactory__s_getInstance_0 -> i64
fn NumberStringHudFactory__s_getInstance_0 ()
    returning i64
    (NumberStringHudFactory__clinit)
    if (jt (jb ((NumberStringHudFactory__sget_instance) == (NullUtil__s_getInstance_0))))
        (NumberStringHudFactory__sset_instance (NumberStringHudFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (NumberStringHudFactory__sget_instance)
# jsig NumberStringHudFactory__m_createHud_0 i64 -> i64
fn NumberStringHudFactory__m_createHud_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (NumberStringHud__new_6 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) 9:i64 (jgetf_ABSOLUTE (BasicHudFactory__s_getInstance_0)) 1:i64 0:i64 (jgetf_NULL_COLOR (BasicColorFactory__s_getInstance_0)))

