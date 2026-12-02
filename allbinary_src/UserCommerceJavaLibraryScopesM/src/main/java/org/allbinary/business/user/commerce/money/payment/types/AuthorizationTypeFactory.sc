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
# jpackage org.allbinary.business.user.commerce.money.payment.types
# jclass AuthorizationTypeFactory extends Object
# jfield AuthorizationTypeFactory NONE VOICE RETINAL IMAGE DNA PRINT CHIP
global AuthorizationTypeFactory__sinit = 0:i64
global AuthorizationTypeFactory__sv_instance = 0:i64
# jsig AuthorizationTypeFactory__sget_instance -> i64
fn AuthorizationTypeFactory__sget_instance ()
    returning i64
    (AuthorizationTypeFactory__clinit)
    return (deref AuthorizationTypeFactory__sv_instance)
# jsig AuthorizationTypeFactory__sset_instance i64 -> i64
fn AuthorizationTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AuthorizationTypeFactory__clinit)
    AuthorizationTypeFactory__sv_instance = v
    return v
# jsig AuthorizationTypeFactory__clinit -> i64
fn AuthorizationTypeFactory__clinit ()
    returning i64
    if ((deref AuthorizationTypeFactory__sinit) != 0:i64)
        return 0:i64
    AuthorizationTypeFactory__sinit = 1:i64
    (Object__clinit)
    AuthorizationTypeFactory__sv_instance = (AuthorizationTypeFactory__new_0)
    return 0:i64
# jsig AuthorizationTypeFactory__initFields i64 -> i64
fn AuthorizationTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AuthorizationTypeFactory__uset_NONE this (AuthorizationType__new_1 (jr_str "None")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthorizationTypeFactory__uset_VOICE this (AuthorizationType__new_1 (jr_str "Voice")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthorizationTypeFactory__uset_RETINAL this (AuthorizationType__new_1 (jr_str "Retinal")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthorizationTypeFactory__uset_IMAGE this (AuthorizationType__new_1 (jr_str "Image")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthorizationTypeFactory__uset_DNA this (AuthorizationType__new_1 (jr_str "DNA")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthorizationTypeFactory__uset_PRINT this (AuthorizationType__new_1 (jr_str "Print")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthorizationTypeFactory__uset_CHIP this (AuthorizationType__new_1 (jr_str "Chip")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthorizationTypeFactory__init_0 i64 -> i64
fn AuthorizationTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AuthorizationTypeFactory__initFields this)
# jsig AuthorizationTypeFactory__new_0 -> i64
fn AuthorizationTypeFactory__new_0 ()
    returning i64
    (AuthorizationTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_AuthorizationTypeFactory) (deref jsize_AuthorizationTypeFactory))
    (AuthorizationTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthorizationTypeFactory__s_getInstance_0 -> i64
fn AuthorizationTypeFactory__s_getInstance_0 ()
    returning i64
    (AuthorizationTypeFactory__clinit)
    return (AuthorizationTypeFactory__sget_instance)

