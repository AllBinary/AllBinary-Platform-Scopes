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
# jpackage org.allbinary.android.input.motion.button
# jclass TouchButtonAndroidResources extends Init
global TouchButtonAndroidResources__sinit = 0:i64
# jsig TouchButtonAndroidResources__clinit -> i64
fn TouchButtonAndroidResources__clinit ()
    returning i64
    if ((deref TouchButtonAndroidResources__sinit) != 0:i64)
        return 0:i64
    TouchButtonAndroidResources__sinit = 1:i64
    (Init__clinit)
    return 0:i64
# jsig TouchButtonAndroidResources__initFields i64 -> i64
fn TouchButtonAndroidResources__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonAndroidResources__init_0 i64 -> i64
fn TouchButtonAndroidResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Init__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchButtonAndroidResources__initFields this)
# jsig TouchButtonAndroidResources__new_0 -> i64
fn TouchButtonAndroidResources__new_0 ()
    returning i64
    (TouchButtonAndroidResources__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonAndroidResources) (deref jsize_TouchButtonAndroidResources))
    (TouchButtonAndroidResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonAndroidResources__m_init_0 i64 -> i64
fn TouchButtonAndroidResources__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

