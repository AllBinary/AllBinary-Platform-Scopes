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
# jpackage org.allbinary.logic.system.hardware
# jclass SystemHardwareFactory extends Object
# jfield SystemHardwareFactory logUtil commonStrings hardwareInterface
global SystemHardwareFactory__sinit = 0:i64
global SystemHardwareFactory__sv_instance = 0:i64
# jsig SystemHardwareFactory__sget_instance -> i64
fn SystemHardwareFactory__sget_instance ()
    returning i64
    (SystemHardwareFactory__clinit)
    return (deref SystemHardwareFactory__sv_instance)
# jsig SystemHardwareFactory__sset_instance i64 -> i64
fn SystemHardwareFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SystemHardwareFactory__clinit)
    SystemHardwareFactory__sv_instance = v
    return v
# jsig SystemHardwareFactory__clinit -> i64
fn SystemHardwareFactory__clinit ()
    returning i64
    if ((deref SystemHardwareFactory__sinit) != 0:i64)
        return 0:i64
    SystemHardwareFactory__sinit = 1:i64
    (Object__clinit)
    SystemHardwareFactory__sv_instance = (SystemHardwareFactory__new_0)
    return 0:i64
# jsig SystemHardwareFactory__initFields i64 -> i64
fn SystemHardwareFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SystemHardwareFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SystemHardwareFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SystemHardwareFactory__uset_hardwareInterface this (NoHardware__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SystemHardwareFactory__s_getInstance_0 -> i64
fn SystemHardwareFactory__s_getInstance_0 ()
    returning i64
    (SystemHardwareFactory__clinit)
    return (SystemHardwareFactory__sget_instance)
# jsig SystemHardwareFactory__init_0 i64 -> i64
fn SystemHardwareFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SystemHardwareFactory__initFields this)
    return 0:i64
# jsig SystemHardwareFactory__new_0 -> i64
fn SystemHardwareFactory__new_0 ()
    returning i64
    (SystemHardwareFactory__clinit)
    local this : i64 = (jnew (deref jcid_SystemHardwareFactory) (deref jsize_SystemHardwareFactory))
    (SystemHardwareFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SystemHardwareFactory__m_getInstance_1__pO__xGenericOperatingSystem i64 i64 -> i64
fn SystemHardwareFactory__m_getInstance_1__pO__xGenericOperatingSystem (this p_operatingSystemInterface)
    returning i64
    let this = (jI this)
    let p_operatingSystemInterface = (jI p_operatingSystemInterface)
    local l_operatingSystemInterface : i64 = p_operatingSystemInterface
    loop ()
        if (jt (jb ((SystemHardwareFactory__uget_hardwareInterface this) == (NoHardware__s_getInstance_0))))
            (SystemHardwareFactory__uset_hardwareInterface this (jm_getInstance_1__hO__xGenericOperatingSystem (HardwareFactory__s_getInstance_0) (deref l_operatingSystemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_putF_3__hSOS (SystemHardwareFactory__uget_logUtil this) (jr_str "Found Hardware") this (jgetf_CONSTRUCTOR (SystemHardwareFactory__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (SystemHardwareFactory__uget_logUtil this) (jgetf_EXCEPTION (SystemHardwareFactory__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (SystemHardwareFactory__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SystemHardwareFactory__uget_hardwareInterface this)
# jsig SystemHardwareFactory__s_static_toString_0 -> i64
fn SystemHardwareFactory__s_static_toString_0 ()
    returning i64
    (SystemHardwareFactory__clinit)
    local l_systemHardwareFactory : i64 = (SystemHardwareFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_osBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (jr_str "Hardware Info: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jgetf_hardwareInterface (deref l_systemHardwareFactory)) != 0:i64)))
        (jm_append_1__hS (deref l_osBuffer) (jm_toString_0 (jgetf_hardwareInterface (deref l_systemHardwareFactory))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_osBuffer) (jgetf_NULL_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_osBuffer))

