#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.waypoint
# jclass FlagGameResources extends BasicGameResources
# jfield FlagGameResources NAME RESOURCE_ICON_ANIMATION RESOURCE_ICON_BUILD RESOURCE_ICON ICON_SIZE
global FlagGameResources__sinit = 0:i64
global FlagGameResources__sv_ICON = 0:i64
# jsig FlagGameResources__sget_ICON -> i64
fn FlagGameResources__sget_ICON ()
    returning i64
    (FlagGameResources__clinit)
    return (deref FlagGameResources__sv_ICON)
# jsig FlagGameResources__sset_ICON i64 -> i64
fn FlagGameResources__sset_ICON (v)
    returning i64
    let v = (jI v)
    (FlagGameResources__clinit)
    FlagGameResources__sv_ICON = v
    return v
global FlagGameResources__sv_BUILD = 0:i64
# jsig FlagGameResources__sget_BUILD -> i64
fn FlagGameResources__sget_BUILD ()
    returning i64
    (FlagGameResources__clinit)
    return (deref FlagGameResources__sv_BUILD)
# jsig FlagGameResources__sset_BUILD i64 -> i64
fn FlagGameResources__sset_BUILD (v)
    returning i64
    let v = (jI v)
    (FlagGameResources__clinit)
    FlagGameResources__sv_BUILD = v
    return v
global FlagGameResources__sv_DESTROY = 0:i64
# jsig FlagGameResources__sget_DESTROY -> i64
fn FlagGameResources__sget_DESTROY ()
    returning i64
    (FlagGameResources__clinit)
    return (deref FlagGameResources__sv_DESTROY)
# jsig FlagGameResources__sset_DESTROY i64 -> i64
fn FlagGameResources__sset_DESTROY (v)
    returning i64
    let v = (jI v)
    (FlagGameResources__clinit)
    FlagGameResources__sv_DESTROY = v
    return v
global FlagGameResources__sv_ICON_BUILD = 0:i64
# jsig FlagGameResources__sget_ICON_BUILD -> i64
fn FlagGameResources__sget_ICON_BUILD ()
    returning i64
    (FlagGameResources__clinit)
    return (deref FlagGameResources__sv_ICON_BUILD)
# jsig FlagGameResources__sset_ICON_BUILD i64 -> i64
fn FlagGameResources__sset_ICON_BUILD (v)
    returning i64
    let v = (jI v)
    (FlagGameResources__clinit)
    FlagGameResources__sv_ICON_BUILD = v
    return v
# jsig FlagGameResources__clinit -> i64
fn FlagGameResources__clinit ()
    returning i64
    if ((deref FlagGameResources__sinit) != 0:i64)
        return 0:i64
    FlagGameResources__sinit = 1:i64
    (BasicGameResources__clinit)
    FlagGameResources__sv_ICON = (jr_str "_icon")
    FlagGameResources__sv_BUILD = (jr_str "_build")
    FlagGameResources__sv_DESTROY = (jr_str "_destroy")
    FlagGameResources__sv_ICON_BUILD = (jr_concat (jr_str "_icon") (FlagGameResources__sget_BUILD))
    return 0:i64
# jsig FlagGameResources__initFields i64 -> i64
fn FlagGameResources__initFields (this)
    returning i64
    let this = (jI this)
    (FlagGameResources__uset_NAME this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_RESOURCE_ICON_ANIMATION this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_RESOURCE_ICON_BUILD this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_RESOURCE_ICON this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_ICON_SIZE this (jr_str "_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FlagGameResources__init_0 i64 -> i64
fn FlagGameResources__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicGameResources__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__initFields this)
    return 0:i64
# jsig FlagGameResources__new_0 -> i64
fn FlagGameResources__new_0 ()
    returning i64
    (FlagGameResources__clinit)
    local this : i64 = (jnew (deref jcid_FlagGameResources) (deref jsize_FlagGameResources))
    (FlagGameResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FlagGameResources__m_append_2__pSS i64 i64 i64 -> i64
fn FlagGameResources__m_append_2__pSS (this p_ROOT p_sizeString)
    returning i64
    let this = (jI this)
    let p_ROOT = (jI p_ROOT)
    let p_sizeString = (jI p_sizeString)
    local l_ROOT : i64 = p_ROOT
    local l_sizeString : i64 = p_sizeString
    (BasicGameResources__m_append_2__hSS this (deref l_ROOT) (deref l_sizeString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jm_getName_0 (GameGraphicsResourceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (FlagGameResources__sget_DESTROY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_sizeString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_RESOURCE_DESTROY this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (FlagGameResources__sget_ICON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_RESOURCE_ICON_ANIMATION this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (FlagGameResources__sget_ICON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (FlagGameResources__uget_ICON_SIZE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_RESOURCE_ICON this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (FlagGameResources__sget_ICON_BUILD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (FlagGameResources__uget_ICON_SIZE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlagGameResources__uset_RESOURCE_ICON_BUILD this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

