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
# jfield ResourceUtil logUtil context resources hashMap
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
    (ResourceUtil__uset_context this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceUtil__uset_resources this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceUtil__uset_hashMap this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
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
# jsig ResourceUtil__m_getContext_0 i64 -> i64
fn ResourceUtil__m_getContext_0 (this)
    returning i64
    let this = (jI this)
    return (ResourceUtil__uget_context this)
# jsig ResourceUtil__m_setContextFromActivity_1__pO__xActivity i64 i64 -> i64
fn ResourceUtil__m_setContextFromActivity_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    (ResourceUtil__uset_context this (deref l_activity))
    return 0:i64
# jsig ResourceUtil__m_setContext_1__pO__xContext i64 i64 -> i64
fn ResourceUtil__m_setContext_1__pO__xContext (this p_aContext)
    returning i64
    let this = (jI this)
    let p_aContext = (jI p_aContext)
    local l_aContext : i64 = p_aContext
    (ResourceUtil__uset_context this (deref l_aContext))
    return 0:i64
# jsig ResourceUtil__m_getResourceId_1__pS i64 i64 -> i64
fn ResourceUtil__m_getResourceId_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_value : i64 = (jm_get_1__hS (ResourceUtil__uget_hashMap this) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((DebugFactory__s_getInstance_0) != (NoDebug__s_getInstance_0))))
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_resource)) (jgetf_COLON (CommonSeps__s_getInstance_0))) (jm_toString_0 (deref l_value)))) this (jr_str "getResourceId"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_value)
# jsig ResourceUtil__m_addResource_2__pSO__xString_Integer i64 i64 i64 -> i64
fn ResourceUtil__m_addResource_2__pSO__xString_Integer (this p_resource p_value)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_value = (jI p_value)
    local l_resource : i64 = p_resource
    local l_value : i64 = p_value
    if (jt (jb ((DebugFactory__s_getInstance_0) != (NoDebug__s_getInstance_0))))
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_resource)) (jgetf_COLON (CommonSeps__s_getInstance_0))) (jm_toString_0 (deref l_value)))) this (jr_str "addResource"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_containsDuplicate_2__hSO__xString_Integer this (deref l_resource) (deref l_value)))
            (ForcedLogUtil__s_log_2__hSO (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Found Duplicate Resource: ")) (deref l_resource))) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_put_2__hSO__xString_Integer (ResourceUtil__uget_hashMap this) (deref l_resource) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceUtil__m_containsDuplicate_2__pSO__xString_Integer i64 i64 i64 -> i64
fn ResourceUtil__m_containsDuplicate_2__pSO__xString_Integer (this p_resource p_value)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_value = (jI p_value)
    local l_resource : i64 = p_resource
    local l_value : i64 = p_value
    local l_objectArray : i64 = (jm_getKeysAsArray_1__hO (HashtableUtil__s_getInstance_0) (ResourceUtil__uget_hashMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (deref l_objectArray))
    local jfirst_N73928 : bool = true
    loop ()
        jfirst_N73928 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_integer : i64 = (jm_get_1__hO__xAny (ResourceUtil__uget_hashMap this) (jr_aget (deref l_objectArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_resource) != (jr_aget (deref l_objectArray) (deref l_index)))))
            if (jt (jb ((deref l_value) != (deref l_integer))))
                if (jt (jb ((jm_intValue_0 (deref l_value)) == (jm_intValue_0 (deref l_integer)))))
                    return 1:i64
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceUtil__m_setResources_1__pO__xResources i64 i64 -> i64
fn ResourceUtil__m_setResources_1__pO__xResources (this p_resources)
    returning i64
    let this = (jI this)
    let p_resources = (jI p_resources)
    local l_resources : i64 = p_resources
    (jm_putF_3__hSOS (ResourceUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Resource Loader: ")) (jr_classNameOf (deref l_resources)))) this (jr_str "setResources"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceUtil__uset_resources this (deref l_resources))
    return 0:i64
# jsig ResourceUtil__m_getResourceAsStream_1__pS i64 i64 -> i64
fn ResourceUtil__m_getResourceAsStream_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_integer : i64 = (jm_get_1__hS (ResourceUtil__uget_hashMap this) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_id : i64 = (jm_intValue_0 (deref l_integer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resources : i64 = (ResourceUtil__uget_resources this)
    local l_inputStream : i64 = (jm_openRawResource_1__hI (deref l_resources) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputStream) != 0:i64)))
        return (deref l_inputStream)
    return (deref l_inputStream)

