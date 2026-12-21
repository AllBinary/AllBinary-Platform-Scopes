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
# jclass LicenseClientAndServerTest extends Object
# jfield LicenseClientAndServerTest logUtil vector
global LicenseClientAndServerTest__sinit = 0:i64
# jsig LicenseClientAndServerTest__clinit -> i64
fn LicenseClientAndServerTest__clinit ()
    returning i64
    if ((deref LicenseClientAndServerTest__sinit) != 0:i64)
        return 0:i64
    LicenseClientAndServerTest__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicenseClientAndServerTest__initFields i64 -> i64
fn LicenseClientAndServerTest__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseClientAndServerTest__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseClientAndServerTest__uset_vector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseClientAndServerTest__init_1 i64 i64 -> i64
fn LicenseClientAndServerTest__init_1 (this p_options)
    returning i64
    let this = (jI this)
    let p_options = (jI p_options)
    local l_options : i64 = p_options
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseClientAndServerTest__initFields this)
    (jm_setFilePath_1__hS (LicenseInitInfoUtil__s_getInstance_0) (jr_concat (PrintLicenseInitInfo__sget_PATH) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N69568 : bool = true
    loop ()
        if (not (deref jfirst_N69568))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69568 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_options))))))
            break;
        (jm_add_1__hS (LicenseClientAndServerTest__uget_vector this) (jr_aget (deref l_options) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_alen (deref l_options)) < 2:i64)))
        local l_file : i64 = (File__new_1 (jr_concat (PrintLicenseInitInfo__sget_PATH) (jr_str "testlicenseservers.txt")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_reader : i64 = (FileReader__new_1 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_lineNumberReader : i64 = (LineNumberReader__new_1 (deref l_reader))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            if (jt (jm_ready_0 (deref l_lineNumberReader)))
                (jm_add_1__hU (LicenseClientAndServerTest__uget_vector this) (jm_readLine_0 (deref l_lineNumberReader)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LicenseClientAndServerTest__new_1 i64 -> i64
fn LicenseClientAndServerTest__new_1 (p_options)
    returning i64
    let p_options = (jI p_options)
    (LicenseClientAndServerTest__clinit)
    local this : i64 = (jnew (deref jcid_LicenseClientAndServerTest) (deref jsize_LicenseClientAndServerTest))
    (LicenseClientAndServerTest__init_1 (deref this) p_options)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseClientAndServerTest__m_test_0 i64 -> i64
fn LicenseClientAndServerTest__m_test_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_list : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_TESTING : i64 = (jr_str "Testing with new licence:<br/>")
        local l_PROCESSING : i64 = (jr_str "Processing: <br/>")
        local l_END : i64 = (jr_str "<br/>End<br/>")
        local l_RESULT : i64 = (jr_str "Test Result: ")
        local l_size : i64 = (jm_size_0 (LicenseClientAndServerTest__uget_vector this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N70317 : bool = true
        loop ()
            if (not (deref jfirst_N70317))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70317 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_TESTING))
            if ((deref jexc) != 0:i64)
                break;
            local l_serverName : i64 = (jm_get_1__hI (LicenseClientAndServerTest__uget_vector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                local l_licenseInitInfo : i64 = (LicenseInitInfo__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addServer_1__hS (deref l_licenseInitInfo) (deref l_serverName))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_write_1__hO__xLicenseInitInfo (LicenseInitInfoUtil__s_getInstance_0) (deref l_licenseInitInfo))
                if ((deref jexc) != 0:i64)
                    break;
                local l_abeClientInformation : i64 = (AbeClientInformationInterfaceFactory__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                local l_xmlRpcAbeLicenseClient : i64 = (XmlRpcAbeLicenseRetrievalClient__new_1 (deref l_abeClientInformation))
                if ((deref jexc) != 0:i64)
                    break;
                local l_abeLicenseInterface : i64 = (jm_get_1__hN (deref l_xmlRpcAbeLicenseClient) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_abeLicenseInterface) != 0:i64)))
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_PROCESSING))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_abeLicenseInterface)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_END))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (LicenseClientAndServerTest__uget_logUtil this) (jr_concat (deref l_RESULT) (jm_toString_0 (deref l_stringBuffer))) this (jr_str "test"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_add_1__hS (deref l_list) (deref l_serverName))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_4__hSOSU (LicenseClientAndServerTest__uget_logUtil this) (jr_concat (jr_str "Test Error: ") (jm_toString_0 (deref l_stringBuffer))) this (jr_str "test") (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (LicenseClientAndServerTest__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Total Servers Failed: ") (jr_strOfLong (jm_size_0 (deref l_list)))) (jr_str " Failed Servers: ")) (jm_toString_0 (deref l_list))) this (jr_str "test"))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LicenseClientAndServerTest__uget_logUtil this) (jr_concat (jr_str "Test Error: ") (jm_toString_0 (deref l_stringBuffer))) this (jr_str "test") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseClientAndServerTest__s_main_1__pA i64 -> i64
fn LicenseClientAndServerTest__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (LicenseClientAndServerTest__clinit)
    local l_args : i64 = p_args
    loop ()
        local l_licensingTest : i64 = (LicenseClientAndServerTest__new_1 (deref l_args))
        if ((deref jexc) != 0:i64)
            break;
        (jm_test_0 (deref l_licensingTest))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (CommonStrings__s_getInstance_0)) (jr_str "main()") (jr_str "main()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

