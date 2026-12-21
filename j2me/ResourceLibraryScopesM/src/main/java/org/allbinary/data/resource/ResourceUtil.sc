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
# jpackage org.allbinary.data.resource
# jclass ResourceUtil extends Object
# jfield ResourceUtil logUtil
global ResourceUtil__sinit = 0:i64
global ResourceUtil__sv_classLoader = 0:i64
# jsig ResourceUtil__sget_classLoader -> i64
fn ResourceUtil__sget_classLoader ()
    returning i64
    (ResourceUtil__clinit)
    return (deref ResourceUtil__sv_classLoader)
# jsig ResourceUtil__sset_classLoader i64 -> i64
fn ResourceUtil__sset_classLoader (v)
    returning i64
    let v = (jI v)
    (ResourceUtil__clinit)
    ResourceUtil__sv_classLoader = v
    return v
global ResourceUtil__sv_instance = 0:i64
# jsig ResourceUtil__sget_instance -> i64
fn ResourceUtil__sget_instance ()
    returning i64
    (ResourceUtil__clinit)
    return (deref ResourceUtil__sv_instance)
# jsig ResourceUtil__sset_instance i64 -> i64
fn ResourceUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ResourceUtil__clinit)
    ResourceUtil__sv_instance = v
    return v
# jsig ResourceUtil__clinit -> i64
fn ResourceUtil__clinit ()
    returning i64
    if ((deref ResourceUtil__sinit) != 0:i64)
        return 0:i64
    ResourceUtil__sinit = 1:i64
    (Object__clinit)
    ResourceUtil__sv_classLoader = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    ResourceUtil__sv_instance = (ResourceUtil__new_0)
    return 0:i64
# jsig ResourceUtil__initFields i64 -> i64
fn ResourceUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ResourceUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceUtil__s_getInstance_0 -> i64
fn ResourceUtil__s_getInstance_0 ()
    returning i64
    (ResourceUtil__clinit)
    return (ResourceUtil__sget_instance)
# jsig ResourceUtil__init_0 i64 -> i64
fn ResourceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceUtil__initFields this)
    return 0:i64
# jsig ResourceUtil__new_0 -> i64
fn ResourceUtil__new_0 ()
    returning i64
    (ResourceUtil__clinit)
    local this : i64 = (jnew (deref jcid_ResourceUtil) (deref jsize_ResourceUtil))
    (ResourceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResourceUtil__m_setLoadingPaths_2__pSS i64 i64 i64 -> i64
fn ResourceUtil__m_setLoadingPaths_2__pSS (this p_path p_ext)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_ext = (jI p_ext)
    local l_path : i64 = p_path
    local l_ext : i64 = p_ext
    (jm_putF_3__hSOS (ResourceUtil__uget_logUtil this) (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0)) this (jr_str "setLoadingPaths"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceUtil__m_setClassLoader_1__pO__xClassLoader i64 i64 -> i64
fn ResourceUtil__m_setClassLoader_1__pO__xClassLoader (this p_classLoader)
    returning i64
    let this = (jI this)
    let p_classLoader = (jI p_classLoader)
    local l_classLoader : i64 = p_classLoader
    (jm_putF_3__hSOS (ResourceUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Resource Loader: ")) (jr_classNameOf (deref l_classLoader)))) this (jr_str "setClassLoader"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceUtil__sset_classLoader (deref l_classLoader))
    return 0:i64
# jsig ResourceUtil__m_getResourceAsStream_1__pS i64 i64 -> i64
fn ResourceUtil__m_getResourceAsStream_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_inputStream : i64 = (jm_getResourceAsStreamAtStart_2__hSI this (deref l_resource) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputStream) == 0:i64)))
        l_inputStream = (jm_getResourceAsStreamAtStart_2__hSI this (deref l_resource) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_inputStream) == 0:i64)))
            (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Unable to obtain: ")) (deref l_resource)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_inputStream)
# jsig ResourceUtil__m_getResourceAsStreamAtStart_2__pSI i64 i64 i64 -> i64
fn ResourceUtil__m_getResourceAsStreamAtStart_2__pSI (this p_resource p_startIndex)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_startIndex = (jI p_startIndex)
    local l_resource : i64 = p_resource
    local l_startIndex : i64 = p_startIndex
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_indexOf_1__hS (deref l_resource) (jgetf_COLON (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourcePath : i64 = (jm_substring_1__hI (deref l_resource) (ji ((deref l_index) + (deref l_startIndex))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputStream : i64 = (jm_getResourceAsStream_1__hS (jr_classNameOf (deref l_resource)) (deref l_resourcePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputStream) != 0:i64)))
        return (deref l_inputStream)
    local l_classLoader : i64 = (ResourceUtil__sget_classLoader)
    l_inputStream = (jm_getResourceAsStream_1__hS (deref l_classLoader) (deref l_resourcePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputStream) != 0:i64)))
        return (deref l_inputStream)
    l_inputStream = (jm_getResourceAsStream_1__hS (jm_getContextClassLoader_0 (Thread__s_currentThread_0)) (deref l_resourcePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputStream) != 0:i64)))
        return (deref l_inputStream)
    return (deref l_inputStream)
# jsig ResourceUtil__m_addResource_2__pSO__xString_Integer i64 i64 i64 -> i64
fn ResourceUtil__m_addResource_2__pSO__xString_Integer (this p_resource p_value)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_value = (jI p_value)
    local l_resource : i64 = p_resource
    local l_value : i64 = p_value
    return 0:i64

