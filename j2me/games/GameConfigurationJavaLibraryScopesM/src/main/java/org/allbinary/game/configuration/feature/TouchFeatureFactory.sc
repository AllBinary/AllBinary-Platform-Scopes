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
# jclass TouchFeatureFactory extends Object
# jfield TouchFeatureFactory TOUCH_ENABLED SHOW_SCREEN_BUTTONS AUTO_HIDE_SHOW_SCREEN_BUTTONS HIDE_SCREEN_BUTTONS
global TouchFeatureFactory__sinit = 0:i64
global TouchFeatureFactory__sv_instance = 0:i64
# jsig TouchFeatureFactory__sget_instance -> i64
fn TouchFeatureFactory__sget_instance ()
    returning i64
    (TouchFeatureFactory__clinit)
    return (deref TouchFeatureFactory__sv_instance)
# jsig TouchFeatureFactory__sset_instance i64 -> i64
fn TouchFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchFeatureFactory__clinit)
    TouchFeatureFactory__sv_instance = v
    return v
# jsig TouchFeatureFactory__clinit -> i64
fn TouchFeatureFactory__clinit ()
    returning i64
    if ((deref TouchFeatureFactory__sinit) != 0:i64)
        return 0:i64
    TouchFeatureFactory__sinit = 1:i64
    (Object__clinit)
    TouchFeatureFactory__sv_instance = (TouchFeatureFactory__new_0)
    return 0:i64
# jsig TouchFeatureFactory__initFields i64 -> i64
fn TouchFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TouchFeatureFactory__uset_TOUCH_ENABLED this (TouchFeature__new_1 (jr_str "Touch Enabled")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchFeatureFactory__uset_SHOW_SCREEN_BUTTONS this (TouchFeature__new_1 (jr_str "Show")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchFeatureFactory__uset_AUTO_HIDE_SHOW_SCREEN_BUTTONS this (TouchFeature__new_1 (jr_str "Auto Hide (One Level)")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchFeatureFactory__uset_HIDE_SCREEN_BUTTONS this (TouchFeature__new_1 (jr_str "Hide")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchFeatureFactory__s_getInstance_0 -> i64
fn TouchFeatureFactory__s_getInstance_0 ()
    returning i64
    (TouchFeatureFactory__clinit)
    return (TouchFeatureFactory__sget_instance)
# jsig TouchFeatureFactory__init_0 i64 -> i64
fn TouchFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchFeatureFactory__initFields this)
    return 0:i64
# jsig TouchFeatureFactory__new_0 -> i64
fn TouchFeatureFactory__new_0 ()
    returning i64
    (TouchFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchFeatureFactory) (deref jsize_TouchFeatureFactory))
    (TouchFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

