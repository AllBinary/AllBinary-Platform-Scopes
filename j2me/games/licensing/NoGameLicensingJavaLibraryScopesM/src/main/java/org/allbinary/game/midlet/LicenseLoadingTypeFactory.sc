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
# jclass LicenseLoadingTypeFactory extends Object
# jfield LicenseLoadingTypeFactory INITIAL_LOADING GAME_START LOGIN OTHER
global LicenseLoadingTypeFactory__sinit = 0:i64
global LicenseLoadingTypeFactory__sv_instance = 0:i64
# jsig LicenseLoadingTypeFactory__sget_instance -> i64
fn LicenseLoadingTypeFactory__sget_instance ()
    returning i64
    (LicenseLoadingTypeFactory__clinit)
    return (deref LicenseLoadingTypeFactory__sv_instance)
# jsig LicenseLoadingTypeFactory__sset_instance i64 -> i64
fn LicenseLoadingTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseLoadingTypeFactory__clinit)
    LicenseLoadingTypeFactory__sv_instance = v
    return v
# jsig LicenseLoadingTypeFactory__clinit -> i64
fn LicenseLoadingTypeFactory__clinit ()
    returning i64
    if ((deref LicenseLoadingTypeFactory__sinit) != 0:i64)
        return 0:i64
    LicenseLoadingTypeFactory__sinit = 1:i64
    (Object__clinit)
    LicenseLoadingTypeFactory__sv_instance = (LicenseLoadingTypeFactory__new_0)
    return 0:i64
# jsig LicenseLoadingTypeFactory__initFields i64 -> i64
fn LicenseLoadingTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseLoadingTypeFactory__uset_INITIAL_LOADING this (LicenseLoadingType__new_1 (jr_str "Initial Loading")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseLoadingTypeFactory__uset_GAME_START this (LicenseLoadingType__new_1 (jr_str "Game Start")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseLoadingTypeFactory__uset_LOGIN this (LicenseLoadingType__new_1 (jr_str "Login")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseLoadingTypeFactory__uset_OTHER this (LicenseLoadingType__new_1 (jr_str "Other/Usually The First Non Demo Level")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseLoadingTypeFactory__init_0 i64 -> i64
fn LicenseLoadingTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseLoadingTypeFactory__initFields this)
# jsig LicenseLoadingTypeFactory__new_0 -> i64
fn LicenseLoadingTypeFactory__new_0 ()
    returning i64
    (LicenseLoadingTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_LicenseLoadingTypeFactory) (deref jsize_LicenseLoadingTypeFactory))
    (LicenseLoadingTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseLoadingTypeFactory__s_getIntance_0 -> i64
fn LicenseLoadingTypeFactory__s_getIntance_0 ()
    returning i64
    (LicenseLoadingTypeFactory__clinit)
    return (LicenseLoadingTypeFactory__sget_instance)

