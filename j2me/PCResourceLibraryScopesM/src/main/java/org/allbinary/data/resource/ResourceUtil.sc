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
# jfield ResourceUtil logUtil path ext
global ResourceUtil__sinit = 0:i64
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
    ResourceUtil__sv_instance = (ResourceUtil__new_0)
    return 0:i64
# jsig ResourceUtil__initFields i64 -> i64
fn ResourceUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ResourceUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceUtil__uset_path this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceUtil__uset_ext this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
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
    (ResourceUtil__uset_path this (deref l_path))
    (ResourceUtil__uset_ext this (deref l_ext))
    return 0:i64
# jsig ResourceUtil__m_setClassLoader_1__pO__xClassLoader i64 i64 -> i64
fn ResourceUtil__m_setClassLoader_1__pO__xClassLoader (this p_classLoader)
    returning i64
    let this = (jI this)
    let p_classLoader = (jI p_classLoader)
    local l_classLoader : i64 = p_classLoader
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
    local l_inputStream : i64 = (FileInputStream__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (ResourceUtil__uget_path this)) (deref l_resource)) (ResourceUtil__uget_ext this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputStream) != 0:i64)))
        local l_byteArray : i64 = (jr_newArray (jm_available_0 (deref l_inputStream)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_getByteArray_3__hOOA__xInputStream_ByteArrayOutputStream_byteA (StreamUtil__s_getInstance_0) (deref l_inputStream) (ByteArrayOutputStream__new_0) (deref l_byteArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (ByteArrayInputStream__new_1 (deref l_byteArray))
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

