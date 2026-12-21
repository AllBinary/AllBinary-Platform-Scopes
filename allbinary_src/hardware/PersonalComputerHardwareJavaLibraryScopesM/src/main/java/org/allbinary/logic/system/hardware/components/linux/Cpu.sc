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
# jpackage org.allbinary.logic.system.hardware.components.linux
# jclass Cpu extends Object implements CpuInterface HardwareComponentInterface
# jfield Cpu logUtil commonStrings CPUFILE cpuHashMap
global Cpu__sinit = 0:i64
# jsig Cpu__clinit -> i64
fn Cpu__clinit ()
    returning i64
    if ((deref Cpu__sinit) != 0:i64)
        return 0:i64
    Cpu__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Cpu__initFields i64 -> i64
fn Cpu__initFields (this)
    returning i64
    let this = (jI this)
    (Cpu__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Cpu__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Cpu__uset_CPUFILE this (jr_str "/proc/cpuinfo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Cpu__init_1 i64 i64 -> i64
fn Cpu__init_1 (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Cpu__initFields this)
    (jm_init_1__hS this (deref l_filePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Cpu__new_1 i64 -> i64
fn Cpu__new_1 (p_filePath)
    returning i64
    let p_filePath = (jI p_filePath)
    (Cpu__clinit)
    local this : i64 = (jnew (deref jcid_Cpu) (deref jsize_Cpu))
    (Cpu__init_1 (deref this) p_filePath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Cpu__init_0 i64 -> i64
fn Cpu__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Cpu__initFields this)
    (jm_init_1__hS this (Cpu__uget_CPUFILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Cpu__new_0 -> i64
fn Cpu__new_0 ()
    returning i64
    (Cpu__clinit)
    local this : i64 = (jnew (deref jcid_Cpu) (deref jsize_Cpu))
    (Cpu__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Cpu__m_init_1__pS i64 i64 -> i64
fn Cpu__m_init_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_lineNumberReader : i64 = 0:i64
    loop ()
        (jm_init_2__hOS__xLineNumberReader_String this (deref l_lineNumberReader) (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (Cpu__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Cpu Data: ")) (jm_toString_0 this))) this (jgetf_CONSTRUCTOR (Cpu__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Cpu__m_init_2__pOS__xLineNumberReader_String i64 i64 i64 -> i64
fn Cpu__m_init_2__pOS__xLineNumberReader_String (this p_lineNumberReader p_filePath)
    returning i64
    let this = (jI this)
    let p_lineNumberReader = (jI p_lineNumberReader)
    let p_filePath = (jI p_filePath)
    local l_lineNumberReader : i64 = p_lineNumberReader
    local l_filePath : i64 = p_filePath
    loop ()
        local l_fileReader : i64 = (FileReader__new_1 (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        l_lineNumberReader = (LineNumberReader__new_1 (deref l_fileReader))
        if ((deref jexc) != 0:i64)
            break;
        (Cpu__uset_cpuHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_lineNumberReader) == 0:i64)))
            local l_fileVector : i64 = (jm_search_2__hSU (SubDirectory__s_getInstance_0) (deref l_filePath) (AbFile__s_createAbFile_1__hS (jgetf_PATH_START (FilePathData__s_getInstance_0))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OS (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (Cpu__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Cpu File BasicArrayList Size: ")) (jm_size_0 (deref l_fileVector)))) this (jgetf_CONSTRUCTOR (Cpu__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jnot (jm_isEmpty_0 (deref l_fileVector))))
                local l_file : i64 = (jm_get_1__hI (deref l_fileVector) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                l_lineNumberReader = (LineNumberReader__new_1 (FileReader__new_1 (jm_getPath_0 (deref l_file))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jb ((deref l_lineNumberReader) != 0:i64)))
            local l_nextLine : i64 = (jm_readLine_0 (deref l_lineNumberReader))
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                if (jt (jb ((deref l_nextLine) != 0:i64)))
                    local l_index : i64 = (String__m_indexOfChar_1 (deref l_nextLine) 58:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((deref l_index) >= 0:i64)))
                        local l_key : i64 = (jm_substring_2__hII (deref l_nextLine) 0:i64 (deref l_index))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_valueIndex : i64 = (ji ((deref l_index) + 1:i64))
                        local l_value : i64 = (jm_substring_2__hII (deref l_nextLine) (deref l_valueIndex) (jm_length_0 (deref l_nextLine)))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_PROCESSOR))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_PROCESSOR) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_VENDORID))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_VENDORID) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_CPUFAMILY))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_CPUFAMILY) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_MODEL))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_MODEL) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_MODELNAME))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_MODELNAME) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_STEPPING))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_STEPPING) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_CPUMHZ))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_CPUMHZ) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jm_toString_0 (CpuInfo__sget_CACHESIZE))) >= 0:i64)))
                            (jm_put_2__hUS (Cpu__uget_cpuHashMap this) (CpuInfo__sget_CACHESIZE) (deref l_value))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    l_nextLine = (jm_readLine_0 (deref l_lineNumberReader))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    local jsave_N89445 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_lineNumberReader) != 0:i64)))
        (jm_close_0 (deref l_lineNumberReader))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N89445)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Cpu__m_getProcessor_0 i64 -> i64
fn Cpu__m_getProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_PROCESSOR))
# jsig Cpu__m_getVendorId_0 i64 -> i64
fn Cpu__m_getVendorId_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_VENDORID))
# jsig Cpu__m_getCpuFamily_0 i64 -> i64
fn Cpu__m_getCpuFamily_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_CPUFAMILY))
# jsig Cpu__m_getModel_0 i64 -> i64
fn Cpu__m_getModel_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_MODEL))
# jsig Cpu__m_getModelName_0 i64 -> i64
fn Cpu__m_getModelName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_MODELNAME))
# jsig Cpu__m_getStepping_0 i64 -> i64
fn Cpu__m_getStepping_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_STEPPING))
# jsig Cpu__m_getCpuSpeed_0 i64 -> i64
fn Cpu__m_getCpuSpeed_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_CPUMHZ))
# jsig Cpu__m_getCacheSize_0 i64 -> i64
fn Cpu__m_getCacheSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hU (Cpu__uget_cpuHashMap this) (CpuInfo__sget_CACHESIZE))
# jsig Cpu__m_compareTo_1__pO__xCpuInterface i64 i64 -> i64
fn Cpu__m_compareTo_1__pO__xCpuInterface (this p_cpuInterface)
    returning i64
    let this = (jI this)
    let p_cpuInterface = (jI p_cpuInterface)
    local l_cpuInterface : i64 = p_cpuInterface
    return 1:i64
# jsig Cpu__m_compareTo_1__pO__xHardwareComponentInterface i64 i64 -> i64
fn Cpu__m_compareTo_1__pO__xHardwareComponentInterface (this p_componentInterface)
    returning i64
    let this = (jI this)
    let p_componentInterface = (jI p_componentInterface)
    local l_componentInterface : i64 = p_componentInterface
    return 1:i64
# jsig Cpu__m_toString_0 i64 -> i64
fn Cpu__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_PROCESSOR))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getProcessor_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_VENDORID))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getVendorId_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_CPUFAMILY))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getCpuFamily_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_MODEL))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getModel_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_MODELNAME))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getModelName_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_STEPPING))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getStepping_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_CPUMHZ))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getCpuSpeed_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jm_toString_0 (CpuInfo__sget_CACHESIZE))) (jgetf_COLON_SEP (deref l_commonLabels))) (jr_strOf (jm_getCacheSize_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringMaker))

