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
# jclass SetLicenseInitInfo extends Object
# jfield SetLicenseInitInfo vector
global SetLicenseInitInfo__sinit = 0:i64
global SetLicenseInitInfo__sv_stdinput = 0:i64
# jsig SetLicenseInitInfo__sget_stdinput -> i64
fn SetLicenseInitInfo__sget_stdinput ()
    returning i64
    (SetLicenseInitInfo__clinit)
    return (deref SetLicenseInitInfo__sv_stdinput)
# jsig SetLicenseInitInfo__sset_stdinput i64 -> i64
fn SetLicenseInitInfo__sset_stdinput (v)
    returning i64
    let v = (jI v)
    (SetLicenseInitInfo__clinit)
    SetLicenseInitInfo__sv_stdinput = v
    return v
# jsig SetLicenseInitInfo__clinit -> i64
fn SetLicenseInitInfo__clinit ()
    returning i64
    if ((deref SetLicenseInitInfo__sinit) != 0:i64)
        return 0:i64
    SetLicenseInitInfo__sinit = 1:i64
    (Object__clinit)
    SetLicenseInitInfo__sv_stdinput = (BufferedReader__new_1 (InputStreamReader__new_1 (System__sget_in)))
    return 0:i64
# jsig SetLicenseInitInfo__initFields i64 -> i64
fn SetLicenseInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    (SetLicenseInitInfo__uset_vector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SetLicenseInitInfo__init_1 i64 i64 -> i64
fn SetLicenseInitInfo__init_1 (this p_options)
    returning i64
    let this = (jI this)
    let p_options = (jI p_options)
    local l_options : i64 = p_options
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SetLicenseInitInfo__initFields this)
    (jm_setFilePath_1__hS (LicenseInitInfoUtil__s_getInstance_0) (jr_concat (PrintLicenseInitInfo__sget_PATH) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N70439 : bool = true
    loop ()
        if (not (deref jfirst_N70439))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70439 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_options))))))
            break;
        (jm_add_1__hS (SetLicenseInitInfo__uget_vector this) (jr_aget (deref l_options) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SetLicenseInitInfo__new_1 i64 -> i64
fn SetLicenseInitInfo__new_1 (p_options)
    returning i64
    let p_options = (jI p_options)
    (SetLicenseInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_SetLicenseInitInfo) (deref jsize_SetLicenseInitInfo))
    (SetLicenseInitInfo__init_1 (deref this) p_options)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SetLicenseInitInfo__m_getLicenseInitInfo_0 i64 -> i64
fn SetLicenseInitInfo__m_getLicenseInitInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_licenseInitInfoUtil : i64 = (LicenseInitInfoUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFile_1__hS (FileFactory__s_getInstance_0) (jgetf_INITFILENAME (deref l_licenseInitInfoUtil))))
        return (jm_read_0 (deref l_licenseInitInfoUtil))
    else
        return (LicenseInitInfo__new_0)
# jsig SetLicenseInitInfo__m_createNewLicenseInitInfo_1__pO__xBasicArrayList i64 i64 -> i64
fn SetLicenseInitInfo__m_createNewLicenseInitInfo_1__pO__xBasicArrayList (this p_licenceServerVector)
    returning i64
    let this = (jI this)
    let p_licenceServerVector = (jI p_licenceServerVector)
    local l_licenceServerVector : i64 = p_licenceServerVector
    loop ()
        if (jt (jb ((deref l_licenceServerVector) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "null BasicArrayList Passed - Just Make Empty if you want")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_licenseInitInfo : i64 = (jm_getLicenseInitInfo_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (jr_str "License Serv Example: http://www.dartstatistics.com/LicServ/serverssl.php"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_clearServers_0 (deref l_licenseInitInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_file : i64 = (File__new_1 (jr_concat (PrintLicenseInitInfo__sget_PATH) (jr_str "licenseservers.txt")))
        if ((deref jexc) != 0:i64)
            break;
        local l_reader : i64 = (FileReader__new_1 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_lineNumberReader : i64 = (LineNumberReader__new_1 (deref l_reader))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_ready_0 (deref l_lineNumberReader)))
                (jm_addServer_1__hU (deref l_licenseInitInfo) (jm_readLine_0 (deref l_lineNumberReader)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_1__hO__xLicenseInitInfo (LicenseInitInfoUtil__s_getInstance_0) (deref l_licenseInitInfo))
        if ((deref jexc) != 0:i64)
            break;
        (jm_read_0 (LicenseInitInfoUtil__s_getInstance_0))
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
# jsig SetLicenseInitInfo__s_main_1__pA i64 -> i64
fn SetLicenseInitInfo__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (SetLicenseInitInfo__clinit)
    local l_args : i64 = p_args
    local l_initInfo : i64 = (SetLicenseInitInfo__new_1 (deref l_args))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createNewLicenseInitInfo_1__hO__xBasicArrayListD (deref l_initInfo) (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

