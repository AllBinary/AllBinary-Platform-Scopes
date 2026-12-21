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
# jpackage org.allbinary.android
# jclass ActivityFractureUtil extends Object
global ActivityFractureUtil__sinit = 0:i64
# jsig ActivityFractureUtil__clinit -> i64
fn ActivityFractureUtil__clinit ()
    returning i64
    if ((deref ActivityFractureUtil__sinit) != 0:i64)
        return 0:i64
    ActivityFractureUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ActivityFractureUtil__initFields i64 -> i64
fn ActivityFractureUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActivityFractureUtil__init_0 i64 -> i64
fn ActivityFractureUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ActivityFractureUtil__initFields this)
# jsig ActivityFractureUtil__new_0 -> i64
fn ActivityFractureUtil__new_0 ()
    returning i64
    (ActivityFractureUtil__clinit)
    local this : i64 = (jnew (deref jcid_ActivityFractureUtil) (deref jsize_ActivityFractureUtil))
    (ActivityFractureUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActivityFractureUtil__m_process_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtil__m_process_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    return 0:i64
# jsig ActivityFractureUtil__m_setFullScreen_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtil__m_setFullScreen_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    return 0:i64

