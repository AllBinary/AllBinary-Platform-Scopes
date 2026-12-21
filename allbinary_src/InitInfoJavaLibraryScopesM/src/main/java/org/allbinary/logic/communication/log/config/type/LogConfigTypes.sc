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
# jpackage org.allbinary.logic.communication.log.config.type
# jclass LogConfigTypes extends Object
global LogConfigTypes__sinit = 0:i64
global LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION = 0:i64
# jsig LogConfigTypes__sget_JSP_ERROR_NO_FUNCTION -> i64
fn LogConfigTypes__sget_JSP_ERROR_NO_FUNCTION ()
    returning i64
    (LogConfigTypes__clinit)
    return (deref LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION)
# jsig LogConfigTypes__sset_JSP_ERROR_NO_FUNCTION i64 -> i64
fn LogConfigTypes__sset_JSP_ERROR_NO_FUNCTION (v)
    returning i64
    let v = (jI v)
    (LogConfigTypes__clinit)
    LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION = v
    return v
global LogConfigTypes__sv_LOGGING = 0:i64
# jsig LogConfigTypes__sget_LOGGING -> i64
fn LogConfigTypes__sget_LOGGING ()
    returning i64
    (LogConfigTypes__clinit)
    return (deref LogConfigTypes__sv_LOGGING)
# jsig LogConfigTypes__sset_LOGGING i64 -> i64
fn LogConfigTypes__sset_LOGGING (v)
    returning i64
    let v = (jI v)
    (LogConfigTypes__clinit)
    LogConfigTypes__sv_LOGGING = v
    return v
# jsig LogConfigTypes__clinit -> i64
fn LogConfigTypes__clinit ()
    returning i64
    if ((deref LogConfigTypes__sinit) != 0:i64)
        return 0:i64
    LogConfigTypes__sinit = 1:i64
    (Object__clinit)
    LogConfigTypes__sv_JSP_ERROR_NO_FUNCTION = (jr_str "in JSP Not In Function")
    LogConfigTypes__sv_LOGGING = (BasicArrayListD__new_0)
    (LogConfigTypes__s_init_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigTypes__initFields i64 -> i64
fn LogConfigTypes__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LogConfigTypes__init_0 i64 -> i64
fn LogConfigTypes__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypes__initFields this)
    return 0:i64
# jsig LogConfigTypes__new_0 -> i64
fn LogConfigTypes__new_0 ()
    returning i64
    (LogConfigTypes__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigTypes) (deref jsize_LogConfigTypes))
    (LogConfigTypes__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogConfigTypes__s_init_0 -> i64
fn LogConfigTypes__s_init_0 ()
    returning i64
    (LogConfigTypes__clinit)
    loop ()
        (PreLogUtil__s_put_3__hSSS (jr_str "Initialize LogconfigTypes") (jr_str "LogConfigTypes") (jr_str "init()"))
        if ((deref jexc) != 0:i64)
            break;
        (LogConfigTypeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_loggingInitInfo : i64 = (LoggingInitInfo__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_logConfigTypeVector : i64 = (jm_getTypeList_0 (deref l_loggingInitInfo))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSSS (jr_concat (jr_str "Number Of Log Configs: ") (jr_strOfLong (jm_getNumberOfLogConfigs_0 (deref l_loggingInitInfo)))) (jr_str "LogConfigTypes") (jr_str "init()"))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSSS (jr_concat (jr_str "Number Of Log Config Type Names: ") (jr_strOfLong (jm_size_0 (deref l_logConfigTypeVector)))) (jr_str "LogConfigTypes") (jr_str "init()"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hO__xBasicArrayList (LogConfigTypes__sget_LOGGING) (deref l_logConfigTypeVector))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_NETBEANS_MODULE (LogConfigTypeFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putSE_4__hSSSU (jr_str "Unable to initialize LogConfigTypes") (jr_str "LogConfigTypes") (jr_str "init()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigTypes__s_getInstance_1__pO i64 -> i64
fn LogConfigTypes__s_getInstance_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (LogConfigTypes__clinit)
    local l_node : i64 = p_node
    local l_nameValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (LogConfigTypeData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_nameValueNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_descriptionValueNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (jgetf_DESCRIPTION (LogConfigTypeData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_descriptionValueNode) != 0:i64)))
        local l_description : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_descriptionValueNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_availableLogConfigTypes : i64 = (LogConfigType__sget_availableLogConfigTypes)
    local l_size : i64 = (jm_size_0 (deref l_availableLogConfigTypes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logConfigType : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70397 : bool = true
    loop ()
        if (not (deref jfirst_N70397))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70397 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_logConfigType = (jm_get_1__hI (deref l_availableLogConfigTypes) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (deref l_logConfigType)) (deref l_name)) == 0:i64)))
            return (deref l_logConfigType)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_concat (jr_str "No Such LogConfigType: ") (deref l_name))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

