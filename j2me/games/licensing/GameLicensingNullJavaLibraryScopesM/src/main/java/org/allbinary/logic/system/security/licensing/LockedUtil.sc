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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LockedUtil extends Object implements LockedUtilInterface
global LockedUtil__sinit = 0:i64
global LockedUtil__sv_instance = 0:i64
# jsig LockedUtil__sget_instance -> i64
fn LockedUtil__sget_instance ()
    returning i64
    (LockedUtil__clinit)
    return (deref LockedUtil__sv_instance)
# jsig LockedUtil__sset_instance i64 -> i64
fn LockedUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LockedUtil__clinit)
    LockedUtil__sv_instance = v
    return v
# jsig LockedUtil__clinit -> i64
fn LockedUtil__clinit ()
    returning i64
    if ((deref LockedUtil__sinit) != 0:i64)
        return 0:i64
    LockedUtil__sinit = 1:i64
    (Object__clinit)
    LockedUtil__sv_instance = (LockedUtil__new_0)
    return 0:i64
# jsig LockedUtil__initFields i64 -> i64
fn LockedUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LockedUtil__init_0 i64 -> i64
fn LockedUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LockedUtil__initFields this)
# jsig LockedUtil__new_0 -> i64
fn LockedUtil__new_0 ()
    returning i64
    (LockedUtil__clinit)
    local this : i64 = (jnew (deref jcid_LockedUtil) (deref jsize_LockedUtil))
    (LockedUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LockedUtil__s_getInstance_0 -> i64
fn LockedUtil__s_getInstance_0 ()
    returning i64
    (LockedUtil__clinit)
    return (LockedUtil__sget_instance)
# jsig LockedUtil__m_isLocked_0 i64 -> i64
fn LockedUtil__m_isLocked_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig LockedUtil__m_isLockedFeature_1__pO__xLockableFeature i64 i64 -> i64
fn LockedUtil__m_isLockedFeature_1__pO__xLockableFeature (this p_lockableFeatrue)
    returning i64
    let this = (jI this)
    let p_lockableFeatrue = (jI p_lockableFeatrue)
    local l_lockableFeatrue : i64 = p_lockableFeatrue
    return 1:i64

