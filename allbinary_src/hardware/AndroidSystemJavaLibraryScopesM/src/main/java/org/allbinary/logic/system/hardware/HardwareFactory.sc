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
# jclass HardwareFactory extends Object
# jfield HardwareFactory logUtil tsUtil
global HardwareFactory__sinit = 0:i64
global HardwareFactory__sv_instance = 0:i64
# jsig HardwareFactory__sget_instance -> i64
fn HardwareFactory__sget_instance ()
    returning i64
    (HardwareFactory__clinit)
    return (deref HardwareFactory__sv_instance)
# jsig HardwareFactory__sset_instance i64 -> i64
fn HardwareFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (HardwareFactory__clinit)
    HardwareFactory__sv_instance = v
    return v
# jsig HardwareFactory__clinit -> i64
fn HardwareFactory__clinit ()
    returning i64
    if ((deref HardwareFactory__sinit) != 0:i64)
        return 0:i64
    HardwareFactory__sinit = 1:i64
    (Object__clinit)
    HardwareFactory__sv_instance = (HardwareFactory__new_0)
    return 0:i64
# jsig HardwareFactory__initFields i64 -> i64
fn HardwareFactory__initFields (this)
    returning i64
    let this = (jI this)
    (HardwareFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HardwareFactory__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HardwareFactory__s_getInstance_0 -> i64
fn HardwareFactory__s_getInstance_0 ()
    returning i64
    (HardwareFactory__clinit)
    return (HardwareFactory__sget_instance)
# jsig HardwareFactory__init_0 i64 -> i64
fn HardwareFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HardwareFactory__initFields this)
    return 0:i64
# jsig HardwareFactory__new_0 -> i64
fn HardwareFactory__new_0 ()
    returning i64
    (HardwareFactory__clinit)
    local this : i64 = (jnew (deref jcid_HardwareFactory) (deref jsize_HardwareFactory))
    (HardwareFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HardwareFactory__m_getInstance_1__pO__xGenericOperatingSystem i64 i64 -> i64
fn HardwareFactory__m_getInstance_1__pO__xGenericOperatingSystem (this p_os)
    returning i64
    let this = (jI this)
    let p_os = (jI p_os)
    local l_os : i64 = p_os
    loop ()
        local l_operatingSystems : i64 = (OperatingSystems__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_2__hSS (HardwareFactory__uget_tsUtil this) (jm_getName_0 (deref l_os)) (jgetf_ANDROID (deref l_operatingSystems))) == 0:i64)))
            return (AndroidHardware__new_0)
        else
            if (jt (jb ((jm_compareTo_2__hSS (HardwareFactory__uget_tsUtil this) (jm_getName_0 (deref l_os)) (jgetf_HARMONY (deref l_operatingSystems))) == 0:i64)))
                return (AndroidHardware__new_0)
            _;
        (jthrow (Exception__new_1 (jr_concat (jr_str "No Hardware Imp for: ") (jm_getName_0 (deref l_os)))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (HardwareFactory__uget_logUtil this) (jr_str "Ignoring Exception Returning NoHardware") this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (NoHardware__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

