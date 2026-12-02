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
# jclass GameFeatureEvent extends AllBinaryEventObject
# jfield GameFeatureEvent whatChanged
global GameFeatureEvent__sinit = 0:i64
# jsig GameFeatureEvent__clinit -> i64
fn GameFeatureEvent__clinit ()
    returning i64
    if ((deref GameFeatureEvent__sinit) != 0:i64)
        return 0:i64
    GameFeatureEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig GameFeatureEvent__initFields i64 -> i64
fn GameFeatureEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameFeatureEvent__init_2 i64 i64 i64 -> i64
fn GameFeatureEvent__init_2 (this p_anyType p_whatChanged)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_whatChanged = (jI p_whatChanged)
    local l_anyType : i64 = p_anyType
    local l_whatChanged : i64 = p_whatChanged
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureEvent__initFields this)
    (GameFeatureEvent__uset_whatChanged this (deref l_whatChanged))
    return 0:i64
# jsig GameFeatureEvent__new_2 i64 i64 -> i64
fn GameFeatureEvent__new_2 (p_anyType p_whatChanged)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_whatChanged = (jI p_whatChanged)
    (GameFeatureEvent__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureEvent) (deref jsize_GameFeatureEvent))
    (GameFeatureEvent__init_2 (deref this) p_anyType p_whatChanged)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureEvent__m_getWhatChanged_0 i64 -> i64
fn GameFeatureEvent__m_getWhatChanged_0 (this)
    returning i64
    let this = (jI this)
    return (GameFeatureEvent__uget_whatChanged this)
# jsig GameFeatureEvent__m_getGameOption_0 i64 -> i64
fn GameFeatureEvent__m_getGameOption_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSource_0 this)

