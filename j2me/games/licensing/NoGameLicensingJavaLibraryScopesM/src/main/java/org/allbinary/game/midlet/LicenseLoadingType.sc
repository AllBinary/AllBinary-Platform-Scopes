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
# jpackage org.allbinary.game.midlet
# jclass LicenseLoadingType extends Object
global LicenseLoadingType__sinit = 0:i64
# jsig LicenseLoadingType__clinit -> i64
fn LicenseLoadingType__clinit ()
    returning i64
    if ((deref LicenseLoadingType__sinit) != 0:i64)
        return 0:i64
    LicenseLoadingType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicenseLoadingType__initFields i64 -> i64
fn LicenseLoadingType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseLoadingType__init_1 i64 i64 -> i64
fn LicenseLoadingType__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseLoadingType__initFields this)
    return 0:i64
# jsig LicenseLoadingType__new_1 i64 -> i64
fn LicenseLoadingType__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (LicenseLoadingType__clinit)
    local this : i64 = (jnew (deref jcid_LicenseLoadingType) (deref jsize_LicenseLoadingType))
    (LicenseLoadingType__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

