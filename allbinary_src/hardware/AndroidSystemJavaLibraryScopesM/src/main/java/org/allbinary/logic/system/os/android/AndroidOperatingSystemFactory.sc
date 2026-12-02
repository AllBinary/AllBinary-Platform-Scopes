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
# jpackage org.allbinary.logic.system.os.android
# jclass AndroidOperatingSystemFactory extends Object
# jfield AndroidOperatingSystemFactory logUtil tsUtil
global AndroidOperatingSystemFactory__sinit = 0:i64
global AndroidOperatingSystemFactory__sv_instance = 0:i64
# jsig AndroidOperatingSystemFactory__sget_instance -> i64
fn AndroidOperatingSystemFactory__sget_instance ()
    returning i64
    (AndroidOperatingSystemFactory__clinit)
    return (deref AndroidOperatingSystemFactory__sv_instance)
# jsig AndroidOperatingSystemFactory__sset_instance i64 -> i64
fn AndroidOperatingSystemFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AndroidOperatingSystemFactory__clinit)
    AndroidOperatingSystemFactory__sv_instance = v
    return v
# jsig AndroidOperatingSystemFactory__clinit -> i64
fn AndroidOperatingSystemFactory__clinit ()
    returning i64
    if ((deref AndroidOperatingSystemFactory__sinit) != 0:i64)
        return 0:i64
    AndroidOperatingSystemFactory__sinit = 1:i64
    (Object__clinit)
    AndroidOperatingSystemFactory__sv_instance = (AndroidOperatingSystemFactory__new_0)
    return 0:i64
# jsig AndroidOperatingSystemFactory__initFields i64 -> i64
fn AndroidOperatingSystemFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidOperatingSystemFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidOperatingSystemFactory__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidOperatingSystemFactory__s_getInstance_0 -> i64
fn AndroidOperatingSystemFactory__s_getInstance_0 ()
    returning i64
    (AndroidOperatingSystemFactory__clinit)
    return (AndroidOperatingSystemFactory__sget_instance)
# jsig AndroidOperatingSystemFactory__init_0 i64 -> i64
fn AndroidOperatingSystemFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidOperatingSystemFactory__initFields this)
    return 0:i64
# jsig AndroidOperatingSystemFactory__new_0 -> i64
fn AndroidOperatingSystemFactory__new_0 ()
    returning i64
    (AndroidOperatingSystemFactory__clinit)
    local this : i64 = (jnew (deref jcid_AndroidOperatingSystemFactory) (deref jsize_AndroidOperatingSystemFactory))
    (AndroidOperatingSystemFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidOperatingSystemFactory__m_getOperatingSystemInstance_0 i64 -> i64
fn AndroidOperatingSystemFactory__m_getOperatingSystemInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_GenericOperatingSystem : i64 = 0:i64
        local l_systemProperties : i64 = (SystemProperties__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_osName : i64 = (jm_getName_0 (deref l_systemProperties))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_2__hSS (AndroidOperatingSystemFactory__uget_tsUtil this) (deref l_osName) (jgetf_ANDROID (OperatingSystems__s_getInstance_0))) == 0:i64)))
            l_GenericOperatingSystem = (AndroidOS__new_0)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jm_isUnknownSpecificOSAllowed_0 (OperatingSystems__s_getInstance_0)))
                l_GenericOperatingSystem = (AndroidOS__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jthrow (Exception__new_1 (jr_concat (jr_str "Specific Android OS Not Supported: ") (deref l_osName))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        return (deref l_GenericOperatingSystem)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (AndroidOperatingSystemFactory__uget_logUtil this) (jr_str "Failed to get OperatingSystem returning NoOperatingSystem") this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (NoOperatingSystem__sget_NO_OPERATING_SYSTEM)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

