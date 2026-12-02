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
# jpackage org.allbinary.time
# jclass LicenseStupidTimerFactory extends Object
global LicenseStupidTimerFactory__sinit = 0:i64
global LicenseStupidTimerFactory__sv_instance = 0:i64
# jsig LicenseStupidTimerFactory__sget_instance -> i64
fn LicenseStupidTimerFactory__sget_instance ()
    returning i64
    (LicenseStupidTimerFactory__clinit)
    return (deref LicenseStupidTimerFactory__sv_instance)
# jsig LicenseStupidTimerFactory__sset_instance i64 -> i64
fn LicenseStupidTimerFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseStupidTimerFactory__clinit)
    LicenseStupidTimerFactory__sv_instance = v
    return v
# jsig LicenseStupidTimerFactory__clinit -> i64
fn LicenseStupidTimerFactory__clinit ()
    returning i64
    if ((deref LicenseStupidTimerFactory__sinit) != 0:i64)
        return 0:i64
    LicenseStupidTimerFactory__sinit = 1:i64
    (Object__clinit)
    LicenseStupidTimerFactory__sv_instance = (StupidTimer__new_0)
    return 0:i64
# jsig LicenseStupidTimerFactory__initFields i64 -> i64
fn LicenseStupidTimerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseStupidTimerFactory__init_0 i64 -> i64
fn LicenseStupidTimerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseStupidTimerFactory__initFields this)
# jsig LicenseStupidTimerFactory__new_0 -> i64
fn LicenseStupidTimerFactory__new_0 ()
    returning i64
    (LicenseStupidTimerFactory__clinit)
    local this : i64 = (jnew (deref jcid_LicenseStupidTimerFactory) (deref jsize_LicenseStupidTimerFactory))
    (LicenseStupidTimerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseStupidTimerFactory__s_getInstance_0 -> i64
fn LicenseStupidTimerFactory__s_getInstance_0 ()
    returning i64
    (LicenseStupidTimerFactory__clinit)
    return (LicenseStupidTimerFactory__sget_instance)

