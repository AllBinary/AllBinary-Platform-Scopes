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
# jpackage org.allbinary.input.motion.button
# jclass TouchScreenTypesFactory extends Object
# jfield TouchScreenTypesFactory FINGER NOTOUCH STYLUS UNDEFINED
global TouchScreenTypesFactory__sinit = 0:i64
global TouchScreenTypesFactory__sv_instance = 0:i64
# jsig TouchScreenTypesFactory__sget_instance -> i64
fn TouchScreenTypesFactory__sget_instance ()
    returning i64
    (TouchScreenTypesFactory__clinit)
    return (deref TouchScreenTypesFactory__sv_instance)
# jsig TouchScreenTypesFactory__sset_instance i64 -> i64
fn TouchScreenTypesFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchScreenTypesFactory__clinit)
    TouchScreenTypesFactory__sv_instance = v
    return v
# jsig TouchScreenTypesFactory__clinit -> i64
fn TouchScreenTypesFactory__clinit ()
    returning i64
    if ((deref TouchScreenTypesFactory__sinit) != 0:i64)
        return 0:i64
    TouchScreenTypesFactory__sinit = 1:i64
    (Object__clinit)
    TouchScreenTypesFactory__sv_instance = (TouchScreenTypesFactory__new_0)
    return 0:i64
# jsig TouchScreenTypesFactory__initFields i64 -> i64
fn TouchScreenTypesFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TouchScreenTypesFactory__uset_FINGER this (TouchScreenType__new_1 (jr_str "Finger")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchScreenTypesFactory__uset_NOTOUCH this (TouchScreenType__new_1 (jr_str "No Touch")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchScreenTypesFactory__uset_STYLUS this (TouchScreenType__new_1 (jr_str "Stylus")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchScreenTypesFactory__uset_UNDEFINED this (TouchScreenType__new_1 (jr_str "Undefined")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchScreenTypesFactory__init_0 i64 -> i64
fn TouchScreenTypesFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchScreenTypesFactory__initFields this)
# jsig TouchScreenTypesFactory__new_0 -> i64
fn TouchScreenTypesFactory__new_0 ()
    returning i64
    (TouchScreenTypesFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchScreenTypesFactory) (deref jsize_TouchScreenTypesFactory))
    (TouchScreenTypesFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchScreenTypesFactory__s_getInstance_0 -> i64
fn TouchScreenTypesFactory__s_getInstance_0 ()
    returning i64
    (TouchScreenTypesFactory__clinit)
    return (TouchScreenTypesFactory__sget_instance)

