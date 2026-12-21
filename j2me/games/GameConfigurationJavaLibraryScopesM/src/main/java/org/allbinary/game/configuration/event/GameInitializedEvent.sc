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
# jpackage org.allbinary.game.configuration.event
# jclass GameInitializedEvent extends AllBinaryEventObject
# jfield GameInitializedEvent resourceLoadingLevel level
global GameInitializedEvent__sinit = 0:i64
# jsig GameInitializedEvent__clinit -> i64
fn GameInitializedEvent__clinit ()
    returning i64
    if ((deref GameInitializedEvent__sinit) != 0:i64)
        return 0:i64
    GameInitializedEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig GameInitializedEvent__initFields i64 -> i64
fn GameInitializedEvent__initFields (this)
    returning i64
    let this = (jI this)
    (GameInitializedEvent__uset_resourceLoadingLevel this (jgetf_LEVEL (ResourceLoadingLevelFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInitializedEvent__init_1 i64 i64 -> i64
fn GameInitializedEvent__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInitializedEvent__initFields this)
    return 0:i64
# jsig GameInitializedEvent__new_1 i64 -> i64
fn GameInitializedEvent__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (GameInitializedEvent__clinit)
    local this : i64 = (jnew (deref jcid_GameInitializedEvent) (deref jsize_GameInitializedEvent))
    (GameInitializedEvent__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInitializedEvent__m_setLevel_1__pI i64 i64 -> i64
fn GameInitializedEvent__m_setLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (GameInitializedEvent__uset_level this (deref l_level))
    (GameInitializedEvent__uset_resourceLoadingLevel this (jgetf_LEVEL (ResourceLoadingLevelFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInitializedEvent__m_getLevel_0 i64 -> i64
fn GameInitializedEvent__m_getLevel_0 (this)
    returning i64
    let this = (jI this)
    return (GameInitializedEvent__uget_level this)
# jsig GameInitializedEvent__m_setResourceLoadingLevel_1__pO__xResourceLoadingLevel i64 i64 -> i64
fn GameInitializedEvent__m_setResourceLoadingLevel_1__pO__xResourceLoadingLevel (this p_resourceLoadingLevel)
    returning i64
    let this = (jI this)
    let p_resourceLoadingLevel = (jI p_resourceLoadingLevel)
    local l_resourceLoadingLevel : i64 = p_resourceLoadingLevel
    (GameInitializedEvent__uset_resourceLoadingLevel this (deref l_resourceLoadingLevel))
    (GameInitializedEvent__uset_level this (jm_getLevel_0 (GameInitializedEvent__uget_resourceLoadingLevel this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInitializedEvent__m_getResourceLoadingLevel_0 i64 -> i64
fn GameInitializedEvent__m_getResourceLoadingLevel_0 (this)
    returning i64
    let this = (jI this)
    return (GameInitializedEvent__uget_resourceLoadingLevel this)

