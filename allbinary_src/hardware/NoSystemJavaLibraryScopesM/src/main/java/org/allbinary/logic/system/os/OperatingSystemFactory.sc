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
# jclass OperatingSystemFactory extends Object
# jfield OperatingSystemFactory lockObject logUtil genericOperatingSystem
global OperatingSystemFactory__sinit = 0:i64
global OperatingSystemFactory__sv_instance = 0:i64
# jsig OperatingSystemFactory__sget_instance -> i64
fn OperatingSystemFactory__sget_instance ()
    returning i64
    (OperatingSystemFactory__clinit)
    return (deref OperatingSystemFactory__sv_instance)
# jsig OperatingSystemFactory__sset_instance i64 -> i64
fn OperatingSystemFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OperatingSystemFactory__clinit)
    OperatingSystemFactory__sv_instance = v
    return v
# jsig OperatingSystemFactory__clinit -> i64
fn OperatingSystemFactory__clinit ()
    returning i64
    if ((deref OperatingSystemFactory__sinit) != 0:i64)
        return 0:i64
    OperatingSystemFactory__sinit = 1:i64
    (Object__clinit)
    OperatingSystemFactory__sv_instance = (OperatingSystemFactory__new_0)
    return 0:i64
# jsig OperatingSystemFactory__initFields i64 -> i64
fn OperatingSystemFactory__initFields (this)
    returning i64
    let this = (jI this)
    (OperatingSystemFactory__uset_lockObject this (Object__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystemFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystemFactory__uset_genericOperatingSystem this (NoOperatingSystem__sget_NO_OPERATING_SYSTEM))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OperatingSystemFactory__s_getInstance_0 -> i64
fn OperatingSystemFactory__s_getInstance_0 ()
    returning i64
    (OperatingSystemFactory__clinit)
    return (OperatingSystemFactory__sget_instance)
# jsig OperatingSystemFactory__init_0 i64 -> i64
fn OperatingSystemFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OperatingSystemFactory__initFields this)
    return 0:i64
# jsig OperatingSystemFactory__new_0 -> i64
fn OperatingSystemFactory__new_0 ()
    returning i64
    (OperatingSystemFactory__clinit)
    local this : i64 = (jnew (deref jcid_OperatingSystemFactory) (deref jsize_OperatingSystemFactory))
    (OperatingSystemFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OperatingSystemFactory__m_getOperatingSystemInstance_0 i64 -> i64
fn OperatingSystemFactory__m_getOperatingSystemInstance_0 (this)
    returning i64
    let this = (jI this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_osString : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "OperatingSystem Info: ")) (jm_toString_0 (OperatingSystemFactory__uget_genericOperatingSystem this))))
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (deref l_osString))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (OperatingSystemFactory__uget_logUtil this) (deref l_osString) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (OperatingSystemFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OperatingSystemFactory__uget_genericOperatingSystem this)

