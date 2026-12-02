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
# jpackage org.allbinary.game.configuration.feature
# jclass MainFeatureFactory extends Object
# jfield MainFeatureFactory FULL_SCREEN TITLE_BAR STATIC LOAD_ONDEMAND LOAD_ALL
global MainFeatureFactory__sinit = 0:i64
global MainFeatureFactory__sv_instance = 0:i64
# jsig MainFeatureFactory__sget_instance -> i64
fn MainFeatureFactory__sget_instance ()
    returning i64
    (MainFeatureFactory__clinit)
    return (deref MainFeatureFactory__sv_instance)
# jsig MainFeatureFactory__sset_instance i64 -> i64
fn MainFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (MainFeatureFactory__clinit)
    MainFeatureFactory__sv_instance = v
    return v
# jsig MainFeatureFactory__clinit -> i64
fn MainFeatureFactory__clinit ()
    returning i64
    if ((deref MainFeatureFactory__sinit) != 0:i64)
        return 0:i64
    MainFeatureFactory__sinit = 1:i64
    (Object__clinit)
    MainFeatureFactory__sv_instance = (MainFeatureFactory__new_0)
    return 0:i64
# jsig MainFeatureFactory__initFields i64 -> i64
fn MainFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (MainFeatureFactory__uset_FULL_SCREEN this (Feature__new_1 (jr_str "Full Screen")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MainFeatureFactory__uset_TITLE_BAR this (Feature__new_1 (jr_str "Title Bar")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MainFeatureFactory__uset_STATIC this (Feature__new_1 (jr_str "Static Dependent Feature")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MainFeatureFactory__uset_LOAD_ONDEMAND this (Feature__new_1 (jr_str "Load OnDemand")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MainFeatureFactory__uset_LOAD_ALL this (Feature__new_1 (jr_str "Load All")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MainFeatureFactory__init_0 i64 -> i64
fn MainFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MainFeatureFactory__initFields this)
# jsig MainFeatureFactory__new_0 -> i64
fn MainFeatureFactory__new_0 ()
    returning i64
    (MainFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_MainFeatureFactory) (deref jsize_MainFeatureFactory))
    (MainFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MainFeatureFactory__s_getInstance_0 -> i64
fn MainFeatureFactory__s_getInstance_0 ()
    returning i64
    (MainFeatureFactory__clinit)
    return (MainFeatureFactory__sget_instance)

