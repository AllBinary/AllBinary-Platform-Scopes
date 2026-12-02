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
# jpackage org.allbinary.logic.system.os.windows
# jclass WindowsOperatingSystemFactory extends Object
# jfield WindowsOperatingSystemFactory logUtil
global WindowsOperatingSystemFactory__sinit = 0:i64
global WindowsOperatingSystemFactory__sv_instance = 0:i64
# jsig WindowsOperatingSystemFactory__sget_instance -> i64
fn WindowsOperatingSystemFactory__sget_instance ()
    returning i64
    (WindowsOperatingSystemFactory__clinit)
    return (deref WindowsOperatingSystemFactory__sv_instance)
# jsig WindowsOperatingSystemFactory__sset_instance i64 -> i64
fn WindowsOperatingSystemFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (WindowsOperatingSystemFactory__clinit)
    WindowsOperatingSystemFactory__sv_instance = v
    return v
# jsig WindowsOperatingSystemFactory__clinit -> i64
fn WindowsOperatingSystemFactory__clinit ()
    returning i64
    if ((deref WindowsOperatingSystemFactory__sinit) != 0:i64)
        return 0:i64
    WindowsOperatingSystemFactory__sinit = 1:i64
    (Object__clinit)
    WindowsOperatingSystemFactory__sv_instance = (WindowsOperatingSystemFactory__new_0)
    return 0:i64
# jsig WindowsOperatingSystemFactory__initFields i64 -> i64
fn WindowsOperatingSystemFactory__initFields (this)
    returning i64
    let this = (jI this)
    (WindowsOperatingSystemFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WindowsOperatingSystemFactory__s_getInstance_0 -> i64
fn WindowsOperatingSystemFactory__s_getInstance_0 ()
    returning i64
    (WindowsOperatingSystemFactory__clinit)
    return (WindowsOperatingSystemFactory__sget_instance)
# jsig WindowsOperatingSystemFactory__init_0 i64 -> i64
fn WindowsOperatingSystemFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WindowsOperatingSystemFactory__initFields this)
    return 0:i64
# jsig WindowsOperatingSystemFactory__new_0 -> i64
fn WindowsOperatingSystemFactory__new_0 ()
    returning i64
    (WindowsOperatingSystemFactory__clinit)
    local this : i64 = (jnew (deref jcid_WindowsOperatingSystemFactory) (deref jsize_WindowsOperatingSystemFactory))
    (WindowsOperatingSystemFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WindowsOperatingSystemFactory__m_getOperatingSystemInstance_0 i64 -> i64
fn WindowsOperatingSystemFactory__m_getOperatingSystemInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_operatingSystems : i64 = (OperatingSystems__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_osName : i64 = (jm_getName_0 (SystemProperties__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_operatingSystemInterface : i64 = 0:i64
        if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_WINDOWS_NT (deref l_operatingSystems))) == 0:i64)))
            l_operatingSystemInterface = (WindowsOS__new_0)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_WINDOWS_10 (deref l_operatingSystems))) == 0:i64)))
                l_operatingSystemInterface = (WindowsOS__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_WINDOWS_11 (deref l_operatingSystems))) == 0:i64)))
                    l_operatingSystemInterface = (WindowsOS__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_WINDOWS2000 (deref l_operatingSystems))) == 0:i64)))
                        l_operatingSystemInterface = (WindowsOS__new_0)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_WINDOWS_XP (deref l_operatingSystems))) == 0:i64)))
                            l_operatingSystemInterface = (WindowsOS__new_0)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_WINDOWS_VISTA (deref l_operatingSystems))) == 0:i64)))
                                l_operatingSystemInterface = (WindowsOS__new_0)
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jm_isUnknownSpecificOSAllowed_0 (deref l_operatingSystems)))
                                    l_operatingSystemInterface = (WindowsOS__new_0)
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    (jthrow (Exception__new_1 (jr_concat (jr_str "Specific Windows OS Not Supported: ") (deref l_osName))))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        return (deref l_operatingSystemInterface)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (WindowsOperatingSystemFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (NoOperatingSystem__sget_NO_OPERATING_SYSTEM)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

