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
# jpackage org.allbinary.logic.visual.transform.template.util
# jclass TransformTemplateCustomizerUtil extends Object
# jfield TransformTemplateCustomizerUtil logUtil CUSTOMIZER_NAME BODY_VIEWNAMEKEY TITLE_VIEWNAMEKEY GLOBALS_NEW GLOBALS_INSERT GLOBALS_DELETE GLOBALS_EDIT GLOBALS_UPDATE
global TransformTemplateCustomizerUtil__sinit = 0:i64
global TransformTemplateCustomizerUtil__sv_instance = 0:i64
# jsig TransformTemplateCustomizerUtil__sget_instance -> i64
fn TransformTemplateCustomizerUtil__sget_instance ()
    returning i64
    (TransformTemplateCustomizerUtil__clinit)
    return (deref TransformTemplateCustomizerUtil__sv_instance)
# jsig TransformTemplateCustomizerUtil__sset_instance i64 -> i64
fn TransformTemplateCustomizerUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformTemplateCustomizerUtil__clinit)
    TransformTemplateCustomizerUtil__sv_instance = v
    return v
# jsig TransformTemplateCustomizerUtil__clinit -> i64
fn TransformTemplateCustomizerUtil__clinit ()
    returning i64
    if ((deref TransformTemplateCustomizerUtil__sinit) != 0:i64)
        return 0:i64
    TransformTemplateCustomizerUtil__sinit = 1:i64
    (Object__clinit)
    TransformTemplateCustomizerUtil__sv_instance = (TransformTemplateCustomizerUtil__new_0)
    return 0:i64
# jsig TransformTemplateCustomizerUtil__initFields i64 -> i64
fn TransformTemplateCustomizerUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TransformTemplateCustomizerUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformTemplateCustomizerUtil__s_getInstance_0 -> i64
fn TransformTemplateCustomizerUtil__s_getInstance_0 ()
    returning i64
    (TransformTemplateCustomizerUtil__clinit)
    return (TransformTemplateCustomizerUtil__sget_instance)
# jsig TransformTemplateCustomizerUtil__init_0 i64 -> i64
fn TransformTemplateCustomizerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTemplateCustomizerUtil__initFields this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_SPACE : i64 = (jgetf_SPACE (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTemplateCustomizerUtil__uset_CUSTOMIZER_NAME this (jr_concat (deref l_SPACE) (CustomizerTransformInfoData__sget_NAME)))
    (TransformTemplateCustomizerUtil__uset_BODY_VIEWNAMEKEY this (jr_concat (deref l_SPACE) (jgetf_VIEWNAMEKEY (BodyData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTemplateCustomizerUtil__uset_TITLE_VIEWNAMEKEY this (jr_concat (deref l_SPACE) (jgetf_VIEWNAMEKEY (TitleData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTemplateCustomizerUtil__uset_GLOBALS_NEW this (jr_concat (GLOBALS2__sget_NEW) (deref l_SPACE)))
    (TransformTemplateCustomizerUtil__uset_GLOBALS_INSERT this (jr_concat (jgetf_INSERT (deref l_commonStrings)) (deref l_SPACE)))
    (TransformTemplateCustomizerUtil__uset_GLOBALS_DELETE this (jr_concat (jgetf_DELETE (deref l_commonStrings)) (deref l_SPACE)))
    (TransformTemplateCustomizerUtil__uset_GLOBALS_EDIT this (jr_concat (GLOBALS2__sget_EDIT) (deref l_SPACE)))
    (TransformTemplateCustomizerUtil__uset_GLOBALS_UPDATE this (jr_concat (jgetf_UPDATE (deref l_commonStrings)) (deref l_SPACE)))
    return 0:i64
# jsig TransformTemplateCustomizerUtil__new_0 -> i64
fn TransformTemplateCustomizerUtil__new_0 ()
    returning i64
    (TransformTemplateCustomizerUtil__clinit)
    local this : i64 = (jnew (deref jcid_TransformTemplateCustomizerUtil) (deref jsize_TransformTemplateCustomizerUtil))
    (TransformTemplateCustomizerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformTemplateCustomizerUtil__m_getPageNameHack_2__pSS i64 i64 i64 -> i64
fn TransformTemplateCustomizerUtil__m_getPageNameHack_2__pSS (this p_viewName p_storeName)
    returning i64
    let this = (jI this)
    let p_viewName = (jI p_viewName)
    let p_storeName = (jI p_storeName)
    local l_viewName : i64 = p_viewName
    local l_storeName : i64 = p_storeName
    local l_SPACE : i64 = (jgetf_SPACE (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ONE_EMPTY_STRING_ARRAY : i64 = (jgetf_ONE_EMPTY_STRING_ARRAY (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (jr_concat (deref l_viewName) (deref l_SPACE))) ja1) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja2 = (jr_newArray 1:i64)) (jr_aput ja2 0:i64 (jr_concat (deref l_storeName) (deref l_SPACE))) ja2) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja3 = (jr_newArray 1:i64)) (jr_aput ja3 0:i64 (TransformTemplateCustomizerUtil__uget_CUSTOMIZER_NAME this)) ja3) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja4 = (jr_newArray 1:i64)) (jr_aput ja4 0:i64 (TransformTemplateCustomizerUtil__uget_BODY_VIEWNAMEKEY this)) ja4) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja5 = (jr_newArray 1:i64)) (jr_aput ja5 0:i64 (TransformTemplateCustomizerUtil__uget_TITLE_VIEWNAMEKEY this)) ja5) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja6 = (jr_newArray 1:i64)) (jr_aput ja6 0:i64 (TransformTemplateCustomizerUtil__uget_GLOBALS_NEW this)) ja6) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja7 = (jr_newArray 1:i64)) (jr_aput ja7 0:i64 (TransformTemplateCustomizerUtil__uget_GLOBALS_INSERT this)) ja7) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja8 = (jr_newArray 1:i64)) (jr_aput ja8 0:i64 (TransformTemplateCustomizerUtil__uget_GLOBALS_DELETE this)) ja8) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja9 = (jr_newArray 1:i64)) (jr_aput ja9 0:i64 (TransformTemplateCustomizerUtil__uget_GLOBALS_EDIT this)) ja9) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (deref l_hashMap) (do (let ja10 = (jr_newArray 1:i64)) (jr_aput ja10 0:i64 (TransformTemplateCustomizerUtil__uget_GLOBALS_UPDATE this)) ja10) (deref l_ONE_EMPTY_STRING_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_replace : i64 = 0:i64
    local l_rootViewName : i64 = (jm_all_1__hS (deref l_replace) (deref l_viewName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformTemplateCustomizerUtil__uget_logUtil this) (jr_concat (jr_str "RootViewName for ObjectConfig: ") (deref l_rootViewName)) this (jr_str "getPageNameHack"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_rootViewName)

