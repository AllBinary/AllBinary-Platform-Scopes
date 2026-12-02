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
# jclass PrintLicenseInitInfo extends Object
global PrintLicenseInitInfo__sinit = 0:i64
global PrintLicenseInitInfo__sv_PATH = 0:i64
# jsig PrintLicenseInitInfo__sget_PATH -> i64
fn PrintLicenseInitInfo__sget_PATH ()
    returning i64
    (PrintLicenseInitInfo__clinit)
    return (deref PrintLicenseInitInfo__sv_PATH)
# jsig PrintLicenseInitInfo__sset_PATH i64 -> i64
fn PrintLicenseInitInfo__sset_PATH (v)
    returning i64
    let v = (jI v)
    (PrintLicenseInitInfo__clinit)
    PrintLicenseInitInfo__sv_PATH = v
    return v
# jsig PrintLicenseInitInfo__clinit -> i64
fn PrintLicenseInitInfo__clinit ()
    returning i64
    if ((deref PrintLicenseInitInfo__sinit) != 0:i64)
        return 0:i64
    PrintLicenseInitInfo__sinit = 1:i64
    (Object__clinit)
    PrintLicenseInitInfo__sv_PATH = (jr_str "G:\\mnt\\bc\\mydev\\work\\allbinary_src\\licensing\\data\\")
    return 0:i64
# jsig PrintLicenseInitInfo__initFields i64 -> i64
fn PrintLicenseInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PrintLicenseInitInfo__init_1 i64 i64 -> i64
fn PrintLicenseInitInfo__init_1 (this p_options)
    returning i64
    let this = (jI this)
    let p_options = (jI p_options)
    local l_options : i64 = p_options
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrintLicenseInitInfo__initFields this)
    (jm_setFilePath_1__hS (LicenseInitInfoUtil__s_getInstance_0) (jr_concat (PrintLicenseInitInfo__sget_PATH) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrintLicenseInitInfo__new_1 i64 -> i64
fn PrintLicenseInitInfo__new_1 (p_options)
    returning i64
    let p_options = (jI p_options)
    (PrintLicenseInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_PrintLicenseInitInfo) (deref jsize_PrintLicenseInitInfo))
    (PrintLicenseInitInfo__init_1 (deref this) p_options)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrintLicenseInitInfo__m_getLicenseInitInfo_0 i64 -> i64
fn PrintLicenseInitInfo__m_getLicenseInitInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_licenseInitInfoUtil : i64 = (LicenseInitInfoUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFile_1__hS (FileFactory__s_getInstance_0) (jm_getFilePath_0 (deref l_licenseInitInfoUtil))))
        return (jm_read_0 (deref l_licenseInitInfoUtil))
    else
        (jr_println (jr_concat (jr_str "No Licence File at: ") (jm_getFilePath_0 (deref l_licenseInitInfoUtil))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (LicenseInitInfo__new_0)
# jsig PrintLicenseInitInfo__m_printInitInfo_0 i64 -> i64
fn PrintLicenseInitInfo__m_printInitInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_licenseInitInfo : i64 = (jm_getLicenseInitInfo_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (jr_concat (jr_str "License ID: ") (jm_getLicenseId_0 (deref l_licenseInitInfo))))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getServerList_0 (deref l_licenseInitInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N68497 : bool = true
        loop ()
            if (not (deref jfirst_N68497))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68497 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jr_println (jr_concat (jr_str "Lic Serv: ") (jr_strOf (jm_get_1__hI (deref l_list) (deref l_index)))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jr_print (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrintLicenseInitInfo__s_main_1__pA i64 -> i64
fn PrintLicenseInitInfo__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (PrintLicenseInitInfo__clinit)
    local l_args : i64 = p_args
    local l_initInfo : i64 = (PrintLicenseInitInfo__new_1 (deref l_args))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_printInitInfo_0 (deref l_initInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

