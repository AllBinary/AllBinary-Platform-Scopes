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
# jclass ChangedGameFeatureListener extends BaseChangedGameFeatureListener
global ChangedGameFeatureListener__sinit = 0:i64
global ChangedGameFeatureListener__sv_gameFeatureListener = 0:i64
# jsig ChangedGameFeatureListener__sget_gameFeatureListener -> i64
fn ChangedGameFeatureListener__sget_gameFeatureListener ()
    returning i64
    (ChangedGameFeatureListener__clinit)
    return (deref ChangedGameFeatureListener__sv_gameFeatureListener)
# jsig ChangedGameFeatureListener__sset_gameFeatureListener i64 -> i64
fn ChangedGameFeatureListener__sset_gameFeatureListener (v)
    returning i64
    let v = (jI v)
    (ChangedGameFeatureListener__clinit)
    ChangedGameFeatureListener__sv_gameFeatureListener = v
    return v
# jsig ChangedGameFeatureListener__clinit -> i64
fn ChangedGameFeatureListener__clinit ()
    returning i64
    if ((deref ChangedGameFeatureListener__sinit) != 0:i64)
        return 0:i64
    ChangedGameFeatureListener__sinit = 1:i64
    (BaseChangedGameFeatureListener__clinit)
    ChangedGameFeatureListener__sv_gameFeatureListener = (ChangedGameFeatureListener__new_0)
    return 0:i64
# jsig ChangedGameFeatureListener__initFields i64 -> i64
fn ChangedGameFeatureListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ChangedGameFeatureListener__init_0 i64 -> i64
fn ChangedGameFeatureListener__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseChangedGameFeatureListener__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ChangedGameFeatureListener__initFields this)
# jsig ChangedGameFeatureListener__new_0 -> i64
fn ChangedGameFeatureListener__new_0 ()
    returning i64
    (ChangedGameFeatureListener__clinit)
    local this : i64 = (jnew (deref jcid_ChangedGameFeatureListener) (deref jsize_ChangedGameFeatureListener))
    (ChangedGameFeatureListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ChangedGameFeatureListener__s_getInstance_0 -> i64
fn ChangedGameFeatureListener__s_getInstance_0 ()
    returning i64
    (ChangedGameFeatureListener__clinit)
    return (ChangedGameFeatureListener__sget_gameFeatureListener)
# jsig ChangedGameFeatureListener__m_isChangedGameConfiguration_1__pO__xGameConfiguration i64 i64 -> i64
fn ChangedGameFeatureListener__m_isChangedGameConfiguration_1__pO__xGameConfiguration (this p_gameConfiguration)
    returning i64
    let this = (jI this)
    let p_gameConfiguration = (jI p_gameConfiguration)
    local l_gameConfiguration : i64 = p_gameConfiguration
    return (jm_contains_1__hO__xGameConfiguration (ChangedGameFeatureListener__uget_list this) (deref l_gameConfiguration))

