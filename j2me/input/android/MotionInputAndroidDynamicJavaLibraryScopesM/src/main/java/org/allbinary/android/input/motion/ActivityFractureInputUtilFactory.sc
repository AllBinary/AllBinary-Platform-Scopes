#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2009 AllBinary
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
# jpackage org.allbinary.android.input.motion
# jclass ActivityFractureInputUtilFactory extends Object
global ActivityFractureInputUtilFactory__sinit = 0:i64
# jsig ActivityFractureInputUtilFactory__clinit -> i64
fn ActivityFractureInputUtilFactory__clinit ()
    returning i64
    if ((deref ActivityFractureInputUtilFactory__sinit) != 0:i64)
        return 0:i64
    ActivityFractureInputUtilFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ActivityFractureInputUtilFactory__initFields i64 -> i64
fn ActivityFractureInputUtilFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActivityFractureInputUtilFactory__init_0 i64 -> i64
fn ActivityFractureInputUtilFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ActivityFractureInputUtilFactory__initFields this)
# jsig ActivityFractureInputUtilFactory__new_0 -> i64
fn ActivityFractureInputUtilFactory__new_0 ()
    returning i64
    (ActivityFractureInputUtilFactory__clinit)
    local this : i64 = (jnew (deref jcid_ActivityFractureInputUtilFactory) (deref jsize_ActivityFractureInputUtilFactory))
    (ActivityFractureInputUtilFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActivityFractureInputUtilFactory__s_getInstance_0 -> i64
fn ActivityFractureInputUtilFactory__s_getInstance_0 ()
    returning i64
    (ActivityFractureInputUtilFactory__clinit)
    local l_SDK_VERSION : i64 = (jm_getVersion_0 (AndroidInfoFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_SDK_VERSION) <= 4:i64)))
        return (ActivityFractureUtilAPI1__s_getInstance_0)
    else
        if (jt (jb ((deref l_SDK_VERSION) <= 15:i64)))
            return (ActivityFractureUtilAPI5__s_getInstance_0)
        else
            if (jt (jb ((deref l_SDK_VERSION) <= 16:i64)))
                return (ActivityFractureUtilAPI16__s_getInstance_0)
            else
                return (ActivityFractureUtilAPI19__s_getInstance_0)

