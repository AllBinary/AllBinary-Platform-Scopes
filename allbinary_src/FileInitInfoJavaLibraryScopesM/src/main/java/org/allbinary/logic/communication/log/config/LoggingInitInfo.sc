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
# jpackage org.allbinary.logic.communication.log.config
# jclass LoggingInitInfo extends Object
global LoggingInitInfo__sinit = 0:i64
global LoggingInitInfo__sv_INITFILENAME = 0:i64
# jsig LoggingInitInfo__sget_INITFILENAME -> i64
fn LoggingInitInfo__sget_INITFILENAME ()
    returning i64
    (LoggingInitInfo__clinit)
    return (deref LoggingInitInfo__sv_INITFILENAME)
# jsig LoggingInitInfo__sset_INITFILENAME i64 -> i64
fn LoggingInitInfo__sset_INITFILENAME (v)
    returning i64
    let v = (jI v)
    (LoggingInitInfo__clinit)
    LoggingInitInfo__sv_INITFILENAME = v
    return v
global LoggingInitInfo__sv_PACKAGE = 0:i64
# jsig LoggingInitInfo__sget_PACKAGE -> i64
fn LoggingInitInfo__sget_PACKAGE ()
    returning i64
    (LoggingInitInfo__clinit)
    return (deref LoggingInitInfo__sv_PACKAGE)
# jsig LoggingInitInfo__sset_PACKAGE i64 -> i64
fn LoggingInitInfo__sset_PACKAGE (v)
    returning i64
    let v = (jI v)
    (LoggingInitInfo__clinit)
    LoggingInitInfo__sv_PACKAGE = v
    return v
global LoggingInitInfo__sv_logConfigInfoList = 0:i64
# jsig LoggingInitInfo__sget_logConfigInfoList -> i64
fn LoggingInitInfo__sget_logConfigInfoList ()
    returning i64
    (LoggingInitInfo__clinit)
    return (deref LoggingInitInfo__sv_logConfigInfoList)
# jsig LoggingInitInfo__sset_logConfigInfoList i64 -> i64
fn LoggingInitInfo__sset_logConfigInfoList (v)
    returning i64
    let v = (jI v)
    (LoggingInitInfo__clinit)
    LoggingInitInfo__sv_logConfigInfoList = v
    return v
global LoggingInitInfo__sv_hasRead = 0:i64
# jsig LoggingInitInfo__sget_hasRead -> i64
fn LoggingInitInfo__sget_hasRead ()
    returning i64
    (LoggingInitInfo__clinit)
    return (deref LoggingInitInfo__sv_hasRead)
# jsig LoggingInitInfo__sset_hasRead i64 -> i64
fn LoggingInitInfo__sset_hasRead (v)
    returning i64
    let v = (jI v)
    (LoggingInitInfo__clinit)
    LoggingInitInfo__sv_hasRead = v
    return v
# jsig LoggingInitInfo__clinit -> i64
fn LoggingInitInfo__clinit ()
    returning i64
    if ((deref LoggingInitInfo__sinit) != 0:i64)
        return 0:i64
    LoggingInitInfo__sinit = 1:i64
    (Object__clinit)
    LoggingInitInfo__sv_INITFILENAME = (jr_str "logConfig.xml")
    LoggingInitInfo__sv_PACKAGE = (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0))
    LoggingInitInfo__sv_logConfigInfoList = 0:i64
    LoggingInitInfo__sv_hasRead = 0:i64
    return 0:i64
# jsig LoggingInitInfo__initFields i64 -> i64
fn LoggingInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LoggingInitInfo__init_0 i64 -> i64
fn LoggingInitInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LoggingInitInfo__initFields this)
    return 0:i64
# jsig LoggingInitInfo__new_0 -> i64
fn LoggingInitInfo__new_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_LoggingInitInfo) (deref jsize_LoggingInitInfo))
    (LoggingInitInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LoggingInitInfo__s_getDoc_0 -> i64
fn LoggingInitInfo__s_getDoc_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    local l_path : i64 = (jr_concat (URLGLOBALS__s_getWebappPath_0) (LoggingInitInfo__sget_PACKAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_FILEABPATH : i64 = (AbPath__new_2 (deref l_path) (LoggingInitInfo__uget_INITFILENAME 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hO__xAbFileLocalInputStream (AbFileLocalInputStream__new_1 (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig LoggingInitInfo__s_write_0 -> i64
fn LoggingInitInfo__s_write_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    loop ()
        (LoggingInitInfo__sset_hasRead 0:i64)
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LoggingInitInfo__s_read_0 -> i64
fn LoggingInitInfo__s_read_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    loop ()
        local l_document : i64 = (LoggingInitInfo__s_getDoc_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_logConfigsNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (LogConfigsData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_logConfigsNode : i64 = (jm_item_1__hI (deref l_logConfigsNodeList) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_logConfigNodeVector : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (LogConfigData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_logConfigsNode)))
        if ((deref jexc) != 0:i64)
            break;
        (LoggingInitInfo__sset_logConfigInfoList (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_logConfigNodeVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = 0:i64
        local jfirst_N73116 : bool = true
        loop ()
            if (not (deref jfirst_N73116))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N73116 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_node : i64 = (jm_get_1__hI (deref l_logConfigNodeVector) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_logConfigInfo : i64 = (LogConfig__new_1 (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xLogConfig (LoggingInitInfo__sget_logConfigInfoList) (deref l_logConfigInfo))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LoggingInitInfo__s_setHasRead_1__pZ i64 -> i64
fn LoggingInitInfo__s_setHasRead_1__pZ (p_value)
    returning i64
    let p_value = (jI p_value)
    (LoggingInitInfo__clinit)
    local l_value : i64 = p_value
    (LoggingInitInfo__sset_hasRead (deref l_value))
    return 0:i64
# jsig LoggingInitInfo__s_updateIfNeeded_0 -> i64
fn LoggingInitInfo__s_updateIfNeeded_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    if (jt (jnot (LoggingInitInfo__sget_hasRead)))
        (LoggingInitInfo__s_read_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (LoggingInitInfo__sset_hasRead 1:i64)
        if (jt (jb ((LoggingInitInfo__sget_logConfigInfoList) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "Read Failed")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig LoggingInitInfo__m_isValid_0 i64 -> i64
fn LoggingInitInfo__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return 1:i64
# jsig LoggingInitInfo__s_set_1__pO i64 -> i64
fn LoggingInitInfo__s_set_1__pO (p_logConfigInfoVector)
    returning i64
    let p_logConfigInfoVector = (jI p_logConfigInfoVector)
    (LoggingInitInfo__clinit)
    local l_logConfigInfoVector : i64 = p_logConfigInfoVector
    (LoggingInitInfo__sset_logConfigInfoList (deref l_logConfigInfoVector))
    return 0:i64
# jsig LoggingInitInfo__s_get_0 -> i64
fn LoggingInitInfo__s_get_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    (LoggingInitInfo__s_updateIfNeeded_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LoggingInitInfo__sget_logConfigInfoList)
# jsig LoggingInitInfo__s_getTypeNameList_0 -> i64
fn LoggingInitInfo__s_getTypeNameList_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    (LoggingInitInfo__s_updateIfNeeded_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allLogTypeVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (LoggingInitInfo__sget_logConfigInfoList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74075 : bool = true
    loop ()
        if (not (deref jfirst_N74075))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74075 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_logConfigInfo : i64 = (jr_aget (jgetf_objectArray (LoggingInitInfo__sget_logConfigInfoList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_logTypeVector : i64 = (jm_getTypeVector_0 (deref l_logConfigInfo))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEnabled_0 (deref l_logConfigInfo)))
            (jm_addAllList_1__hO__xBasicArrayList (deref l_allLogTypeVector) (deref l_logTypeVector))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_allLogTypeVector)
# jsig LoggingInitInfo__s_getTypeList_0 -> i64
fn LoggingInitInfo__s_getTypeList_0 ()
    returning i64
    (LoggingInitInfo__clinit)
    (LoggingInitInfo__s_updateIfNeeded_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allLogTypeVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (LoggingInitInfo__sget_logConfigInfoList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74509 : bool = true
    loop ()
        if (not (deref jfirst_N74509))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74509 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_logConfigInfo : i64 = (jr_aget (jgetf_objectArray (LoggingInitInfo__sget_logConfigInfoList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_logTypeVector : i64 = (jm_getTypeVector_0 (deref l_logConfigInfo))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEnabled_0 (deref l_logConfigInfo)))
            (jm_addAllList_1__hO__xBasicArrayList (deref l_allLogTypeVector) (deref l_logTypeVector))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_allLogTypeVector)
# jsig LoggingInitInfo__m_getNumberOfLogConfigs_0 i64 -> i64
fn LoggingInitInfo__m_getNumberOfLogConfigs_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (LoggingInitInfo__sget_logConfigInfoList))
# jsig LoggingInitInfo__m_toString_0 i64 -> i64
fn LoggingInitInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_document : i64 = (LoggingInitInfo__s_getDoc_0)
        if ((deref jexc) != 0:i64)
            break;
        return (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return (jr_str "Error")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

