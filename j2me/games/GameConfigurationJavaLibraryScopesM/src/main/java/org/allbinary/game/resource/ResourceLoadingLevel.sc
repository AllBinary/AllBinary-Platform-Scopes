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
# jpackage org.allbinary.game.resource
# jclass ResourceLoadingLevel extends Object
# jfield ResourceLoadingLevel name level
global ResourceLoadingLevel__sinit = 0:i64
# jsig ResourceLoadingLevel__clinit -> i64
fn ResourceLoadingLevel__clinit ()
    returning i64
    if ((deref ResourceLoadingLevel__sinit) != 0:i64)
        return 0:i64
    ResourceLoadingLevel__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ResourceLoadingLevel__initFields i64 -> i64
fn ResourceLoadingLevel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResourceLoadingLevel__init_2 i64 i64 i64 -> i64
fn ResourceLoadingLevel__init_2 (this p_name p_level)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_level = (jI p_level)
    local l_name : i64 = p_name
    local l_level : i64 = p_level
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceLoadingLevel__initFields this)
    (ResourceLoadingLevel__uset_name this (deref l_name))
    (ResourceLoadingLevel__uset_level this (deref l_level))
    return 0:i64
# jsig ResourceLoadingLevel__new_2 i64 i64 -> i64
fn ResourceLoadingLevel__new_2 (p_name p_level)
    returning i64
    let p_name = (jI p_name)
    let p_level = (jI p_level)
    (ResourceLoadingLevel__clinit)
    local this : i64 = (jnew (deref jcid_ResourceLoadingLevel) (deref jsize_ResourceLoadingLevel))
    (ResourceLoadingLevel__init_2 (deref this) p_name p_level)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResourceLoadingLevel__m_getLevel_0 i64 -> i64
fn ResourceLoadingLevel__m_getLevel_0 (this)
    returning i64
    let this = (jI this)
    return (ResourceLoadingLevel__uget_level this)
# jsig ResourceLoadingLevel__m_getName_0 i64 -> i64
fn ResourceLoadingLevel__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (ResourceLoadingLevel__uget_name this)

