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
# jpackage org.allbinary.logic.io
# jclass CloudStreamUtil extends Object
# jfield CloudStreamUtil logUtil
global CloudStreamUtil__sinit = 0:i64
global CloudStreamUtil__sv_instance = 0:i64
# jsig CloudStreamUtil__sget_instance -> i64
fn CloudStreamUtil__sget_instance ()
    returning i64
    (CloudStreamUtil__clinit)
    return (deref CloudStreamUtil__sv_instance)
# jsig CloudStreamUtil__sset_instance i64 -> i64
fn CloudStreamUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (CloudStreamUtil__clinit)
    CloudStreamUtil__sv_instance = v
    return v
# jsig CloudStreamUtil__clinit -> i64
fn CloudStreamUtil__clinit ()
    returning i64
    if ((deref CloudStreamUtil__sinit) != 0:i64)
        return 0:i64
    CloudStreamUtil__sinit = 1:i64
    (Object__clinit)
    CloudStreamUtil__sv_instance = (CloudStreamUtil__new_0)
    return 0:i64
# jsig CloudStreamUtil__initFields i64 -> i64
fn CloudStreamUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CloudStreamUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CloudStreamUtil__init_0 i64 -> i64
fn CloudStreamUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CloudStreamUtil__initFields this)
# jsig CloudStreamUtil__new_0 -> i64
fn CloudStreamUtil__new_0 ()
    returning i64
    (CloudStreamUtil__clinit)
    local this : i64 = (jnew (deref jcid_CloudStreamUtil) (deref jsize_CloudStreamUtil))
    (CloudStreamUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CloudStreamUtil__s_getInstance_0 -> i64
fn CloudStreamUtil__s_getInstance_0 ()
    returning i64
    (CloudStreamUtil__clinit)
    return (CloudStreamUtil__sget_instance)
# jsig CloudStreamUtil__m_getFile_1__pO__xAbFile i64 i64 -> i64
fn CloudStreamUtil__m_getFile_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_inputStream : i64 = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_available : i64 = (jm_available_0 (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_available) > 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CloudStreamUtil__uget_logUtil this) (jr_concat (jr_str "Cloud File Bytes: ") (jr_strOfLong (deref l_available))) this (jr_str "processRequest()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_inputStream)
# jsig CloudStreamUtil__m_getFileAnyWhere_1__pO__xAbFile i64 i64 -> i64
fn CloudStreamUtil__m_getFileAnyWhere_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_inputStream : i64 = (AbFileLocalInputStream__new_1 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_available : i64 = (jm_available_0 (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_available) > 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CloudStreamUtil__uget_logUtil this) (jr_concat (jr_str "Local File Bytes: ") (jr_strOfLong (deref l_available))) this (jr_str "processRequest()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        l_inputStream = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_available = (jm_available_0 (deref l_inputStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_available) > 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (CloudStreamUtil__uget_logUtil this) (jr_concat (jr_str "Cloud File Bytes: ") (jr_strOfLong (deref l_available))) this (jr_str "processRequest()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (deref l_inputStream)
# jsig CloudStreamUtil__m_getFileLocal_1__pO__xAbFile i64 i64 -> i64
fn CloudStreamUtil__m_getFileLocal_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_inputStream : i64 = (AbFileLocalInputStream__new_1 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_available : i64 = (jm_available_0 (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_available) > 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CloudStreamUtil__uget_logUtil this) (jr_concat (jr_str "Local File Bytes: ") (jr_strOfLong (deref l_available))) this (jr_str "processRequest()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_inputStream)

