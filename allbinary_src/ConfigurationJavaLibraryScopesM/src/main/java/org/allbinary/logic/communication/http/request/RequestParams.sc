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
# jpackage org.allbinary.logic.communication.http.request
# jclass RequestParams extends Object
# jfield RequestParams logUtil commonStrings map KEY VALUE
global RequestParams__sinit = 0:i64
# jsig RequestParams__clinit -> i64
fn RequestParams__clinit ()
    returning i64
    if ((deref RequestParams__sinit) != 0:i64)
        return 0:i64
    RequestParams__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RequestParams__initFields i64 -> i64
fn RequestParams__initFields (this)
    returning i64
    let this = (jI this)
    (RequestParams__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestParams__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestParams__uset_KEY this (jr_str "Key: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestParams__uset_VALUE this (jr_str " Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestParams__init_0 i64 -> i64
fn RequestParams__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestParams__initFields this)
    (jm_putF_3__hSOS (RequestParams__uget_logUtil this) (jr_str "New RequestParams Size: 0") this (jgetf_CONSTRUCTOR (RequestParams__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestParams__new_0 -> i64
fn RequestParams__new_0 ()
    returning i64
    (RequestParams__clinit)
    local this : i64 = (jnew (deref jcid_RequestParams) (deref jsize_RequestParams))
    (RequestParams__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RequestParams__init_1 i64 i64 -> i64
fn RequestParams__init_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestParams__initFields this)
    (RequestParams__uset_map this (jm_getParameterMap_0 (deref l_request)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RequestParams__uget_logUtil this) (jr_concat (jr_str "RequestParams Size: ") (jr_strOfLong (jm_size_0 (jm_keySet_0 (jm_getMap_0 this))))) this (jgetf_CONSTRUCTOR (RequestParams__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestParams__new_1 i64 -> i64
fn RequestParams__new_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (RequestParams__clinit)
    local this : i64 = (jnew (deref jcid_RequestParams) (deref jsize_RequestParams))
    (RequestParams__init_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RequestParams__init_b_1 i64 i64 -> i64
fn RequestParams__init_b_1 (this p_pageContext)
    returning i64
    let this = (jI this)
    let p_pageContext = (jI p_pageContext)
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestParams__initFields this)
    (RequestParams__uset_map this (jm_getParameterMap_0 (jm_getRequest_0 (deref l_pageContext))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RequestParams__uget_logUtil this) (jr_concat (jr_str "Request Params Size: ") (jr_strOfLong (jm_size_0 (jm_keySet_0 (jm_getMap_0 this))))) this (jgetf_CONSTRUCTOR (RequestParams__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestParams__new_b_1 i64 -> i64
fn RequestParams__new_b_1 (p_pageContext)
    returning i64
    let p_pageContext = (jI p_pageContext)
    (RequestParams__clinit)
    local this : i64 = (jnew (deref jcid_RequestParams) (deref jsize_RequestParams))
    (RequestParams__init_b_1 (deref this) p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RequestParams__m_setMap_1__pO__xMap i64 i64 -> i64
fn RequestParams__m_setMap_1__pO__xMap (this p_map)
    returning i64
    let this = (jI this)
    let p_map = (jI p_map)
    local l_map : i64 = p_map
    (RequestParams__uset_map this (deref l_map))
    return 0:i64
# jsig RequestParams__m_getMap_0 i64 -> i64
fn RequestParams__m_getMap_0 (this)
    returning i64
    let this = (jI this)
    return (RequestParams__uget_map this)
# jsig RequestParams__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn RequestParams__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (RequestData__sget_REQUEST))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keys : i64 = (jm_keySet_0 (RequestParams__uget_map this))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyArray : i64 = (jm_toArray_0 (deref l_keys))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_i : i64 = 0:i64
        local jfirst_N71672 : bool = true
        loop ()
            if (not (deref jfirst_N71672))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N71672 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_key : i64 = (jr_aget (deref l_keyArray) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_values : i64 = (jm_get_1__hS (RequestParams__uget_map this) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (RequestParams__uget_KEY this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (RequestParams__uget_VALUE this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_aget (deref l_values) 0:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (RequestParams__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "toXmlNode(document)"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_4__hOSOO__xDocument_String_String_String (deref l_document) (RequestData__sget_PARAMETER) (jr_newString1 (deref l_key)) (jr_newString1 (jr_aget (deref l_values) 0:i64))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RequestParams__uget_logUtil this) (jgetf_EXCEPTION (RequestParams__uget_commonStrings this)) this (jr_str "toXmlNode(document)") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestParams__m_toHashMap_0 i64 -> i64
fn RequestParams__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keys : i64 = (jm_keySet_0 (RequestParams__uget_map this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keys))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N72624 : bool = true
    loop ()
        if (not (deref jfirst_N72624))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N72624 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_key : i64 = (jr_aget (deref l_keyArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_values : i64 = (jm_get_1__hS (RequestParams__uget_map this) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hOO__xString_String (deref l_hashMap) (jr_newString1 (deref l_key)) (jr_newString1 (jr_aget (deref l_values) 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "RequestParams: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (RequestParams__uget_map this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AtoHashMap: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RequestParams__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)

