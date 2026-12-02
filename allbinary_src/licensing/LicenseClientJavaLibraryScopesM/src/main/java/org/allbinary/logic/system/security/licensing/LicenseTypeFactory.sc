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
# jclass LicenseTypeFactory extends Object
# jfield LicenseTypeFactory UNKNOWN DEMO NORMAL
global LicenseTypeFactory__sinit = 0:i64
global LicenseTypeFactory__sv_instance = 0:i64
# jsig LicenseTypeFactory__sget_instance -> i64
fn LicenseTypeFactory__sget_instance ()
    returning i64
    (LicenseTypeFactory__clinit)
    return (deref LicenseTypeFactory__sv_instance)
# jsig LicenseTypeFactory__sset_instance i64 -> i64
fn LicenseTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseTypeFactory__clinit)
    LicenseTypeFactory__sv_instance = v
    return v
# jsig LicenseTypeFactory__clinit -> i64
fn LicenseTypeFactory__clinit ()
    returning i64
    if ((deref LicenseTypeFactory__sinit) != 0:i64)
        return 0:i64
    LicenseTypeFactory__sinit = 1:i64
    (Object__clinit)
    LicenseTypeFactory__sv_instance = (LicenseTypeFactory__new_0)
    return 0:i64
# jsig LicenseTypeFactory__initFields i64 -> i64
fn LicenseTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseTypeFactory__uset_UNKNOWN this (LicenseType__new_1 (jgetf_UNKNOWN (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseTypeFactory__uset_DEMO this (LicenseType__new_1 (jr_str "Demo")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseTypeFactory__uset_NORMAL this (LicenseType__new_1 (jr_str "Normal")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseTypeFactory__init_0 i64 -> i64
fn LicenseTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseTypeFactory__initFields this)
# jsig LicenseTypeFactory__new_0 -> i64
fn LicenseTypeFactory__new_0 ()
    returning i64
    (LicenseTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_LicenseTypeFactory) (deref jsize_LicenseTypeFactory))
    (LicenseTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseTypeFactory__s_getInstance_0 -> i64
fn LicenseTypeFactory__s_getInstance_0 ()
    returning i64
    (LicenseTypeFactory__clinit)
    return (LicenseTypeFactory__sget_instance)
# jsig LicenseTypeFactory__m_getInstance_1__pS i64 i64 -> i64
fn LicenseTypeFactory__m_getInstance_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (LicenseTypeFactory__uget_DEMO this)) (deref l_name)) == 0:i64)))
        return (LicenseTypeFactory__uget_DEMO this)
    else
        if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (LicenseTypeFactory__uget_NORMAL this)) (deref l_name)) == 0:i64)))
            return (LicenseTypeFactory__uget_NORMAL this)
        _;
    return (LicenseTypeFactory__uget_UNKNOWN this)

