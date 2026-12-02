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
# jpackage org.allbinary.logic.system.os
# jclass NoOperatingSystem extends GenericOperatingSystem
global NoOperatingSystem__sinit = 0:i64
global NoOperatingSystem__sv_NO_OPERATING_SYSTEM = 0:i64
# jsig NoOperatingSystem__sget_NO_OPERATING_SYSTEM -> i64
fn NoOperatingSystem__sget_NO_OPERATING_SYSTEM ()
    returning i64
    (NoOperatingSystem__clinit)
    return (deref NoOperatingSystem__sv_NO_OPERATING_SYSTEM)
# jsig NoOperatingSystem__sset_NO_OPERATING_SYSTEM i64 -> i64
fn NoOperatingSystem__sset_NO_OPERATING_SYSTEM (v)
    returning i64
    let v = (jI v)
    (NoOperatingSystem__clinit)
    NoOperatingSystem__sv_NO_OPERATING_SYSTEM = v
    return v
# jsig NoOperatingSystem__clinit -> i64
fn NoOperatingSystem__clinit ()
    returning i64
    if ((deref NoOperatingSystem__sinit) != 0:i64)
        return 0:i64
    NoOperatingSystem__sinit = 1:i64
    (GenericOperatingSystem__clinit)
    NoOperatingSystem__sv_NO_OPERATING_SYSTEM = (GenericOperatingSystem__new_0)
    return 0:i64
# jsig NoOperatingSystem__initFields i64 -> i64
fn NoOperatingSystem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoOperatingSystem__init_0 i64 -> i64
fn NoOperatingSystem__init_0 (this)
    returning i64
    let this = (jI this)
    (GenericOperatingSystem__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoOperatingSystem__initFields this)
    return 0:i64
# jsig NoOperatingSystem__new_0 -> i64
fn NoOperatingSystem__new_0 ()
    returning i64
    (NoOperatingSystem__clinit)
    local this : i64 = (jnew (deref jcid_NoOperatingSystem) (deref jsize_NoOperatingSystem))
    (NoOperatingSystem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

