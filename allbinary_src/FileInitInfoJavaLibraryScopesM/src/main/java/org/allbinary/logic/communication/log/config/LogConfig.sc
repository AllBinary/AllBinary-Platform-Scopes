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
# jclass LogConfig extends Object
# jfield LogConfig isEnabled name description path fileName
global LogConfig__sinit = 0:i64
# jsig LogConfig__clinit -> i64
fn LogConfig__clinit ()
    returning i64
    if ((deref LogConfig__sinit) != 0:i64)
        return 0:i64
    LogConfig__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LogConfig__initFields i64 -> i64
fn LogConfig__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LogConfig__init_4 i64 i64 i64 i64 i64 -> i64
fn LogConfig__init_4 (this p_aName p_aDescription p_aPath p_aFileName)
    returning i64
    let this = (jI this)
    let p_aName = (jI p_aName)
    let p_aDescription = (jI p_aDescription)
    let p_aPath = (jI p_aPath)
    let p_aFileName = (jI p_aFileName)
    local l_aName : i64 = p_aName
    local l_aDescription : i64 = p_aDescription
    local l_aPath : i64 = p_aPath
    local l_aFileName : i64 = p_aFileName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfig__initFields this)
    (LogConfig__uset_isEnabled this 0:i64)
    (LogConfig__uset_name this (deref l_aName))
    (LogConfig__uset_description this (deref l_aDescription))
    (LogConfig__uset_path this (deref l_aPath))
    (LogConfig__uset_fileName this (deref l_aFileName))
    return 0:i64
# jsig LogConfig__new_4 i64 i64 i64 i64 -> i64
fn LogConfig__new_4 (p_aName p_aDescription p_aPath p_aFileName)
    returning i64
    let p_aName = (jI p_aName)
    let p_aDescription = (jI p_aDescription)
    let p_aPath = (jI p_aPath)
    let p_aFileName = (jI p_aFileName)
    (LogConfig__clinit)
    local this : i64 = (jnew (deref jcid_LogConfig) (deref jsize_LogConfig))
    (LogConfig__init_4 (deref this) p_aName p_aDescription p_aPath p_aFileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogConfig__init_1 i64 i64 -> i64
fn LogConfig__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfig__initFields this)
    local l_enabledValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_ENABLE (EntryData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isEnabledString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_enabledValueNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfig__uset_isEnabled this (jm_getFromString_1__hS (BooleanUtil__s_getInstance_0) (deref l_isEnabledString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logConfigData : i64 = (LogConfigData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (deref l_logConfigData)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfig__uset_name this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_nameValueNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_descriptionValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_DESCRIPTION (deref l_logConfigData)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfig__uset_description this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_descriptionValueNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_FILE (deref l_logConfigData)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfig__uset_fileName this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_fileValueNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfig__new_1 i64 -> i64
fn LogConfig__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (LogConfig__clinit)
    local this : i64 = (jnew (deref jcid_LogConfig) (deref jsize_LogConfig))
    (LogConfig__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogConfig__m_getName_0 i64 -> i64
fn LogConfig__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (LogConfig__uget_name this)
# jsig LogConfig__m_isEnabled_0 i64 -> i64
fn LogConfig__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    return (LogConfig__uget_isEnabled this)
# jsig LogConfig__m_enable_0 i64 -> i64
fn LogConfig__m_enable_0 (this)
    returning i64
    let this = (jI this)
    (LogConfig__uset_isEnabled this 1:i64)
    return 0:i64
# jsig LogConfig__m_disable_0 i64 -> i64
fn LogConfig__m_disable_0 (this)
    returning i64
    let this = (jI this)
    (LogConfig__uset_isEnabled this 0:i64)
    return 0:i64
# jsig LogConfig__m_getDescription_0 i64 -> i64
fn LogConfig__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (LogConfig__uget_description this)
# jsig LogConfig__m_getFileName_0 i64 -> i64
fn LogConfig__m_getFileName_0 (this)
    returning i64
    let this = (jI this)
    return (LogConfig__uget_fileName this)
# jsig LogConfig__m_setName_1__pS i64 i64 -> i64
fn LogConfig__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LogConfig__uset_name this (deref l_value))
    return 0:i64
# jsig LogConfig__m_setDescription_1__pS i64 i64 -> i64
fn LogConfig__m_setDescription_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LogConfig__uset_description this (deref l_value))
    return 0:i64
# jsig LogConfig__m_setPath_1__pS i64 i64 -> i64
fn LogConfig__m_setPath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LogConfig__uset_path this (deref l_value))
    return 0:i64
# jsig LogConfig__m_setFileName_1__pS i64 i64 -> i64
fn LogConfig__m_setFileName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LogConfig__uset_fileName this (deref l_value))
    return 0:i64
# jsig LogConfig__m_getDoc_0 i64 -> i64
fn LogConfig__m_getDoc_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getFileName_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFile_1__hS (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hO__xAbFileLocalInputStream (AbFileLocalInputStream__new_1 (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig LogConfig__m_getTypeVector_0 i64 -> i64
fn LogConfig__m_getTypeVector_0 (this)
    returning i64
    let this = (jI this)
    local l_logKeyVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (jm_getDoc_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logConfigTypesNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (LogConfigTypesData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logConfigTypesNode : i64 = (jm_item_1__hI (deref l_logConfigTypesNodeList) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logConfigTypeNodeVector : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (LogConfigTypeData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_logConfigTypesNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_logConfigTypeNodeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N74381 : bool = true
    loop ()
        if (not (deref jfirst_N74381))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N74381 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_node : i64 = (jm_get_1__hI (deref l_logConfigTypeNodeVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_logType : i64 = (LogConfigTypes__s_getInstance_1__hO__xNode (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xLogConfigType (deref l_logKeyVector) (deref l_logType))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_logKeyVector)

