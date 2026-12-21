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
# jpackage org.allbinary.logic.visual.media
# jclass MediaData extends Object
# jfield MediaData name type extension
global MediaData__sinit = 0:i64
global MediaData__sv_hashMap = 0:i64
# jsig MediaData__sget_hashMap -> i64
fn MediaData__sget_hashMap ()
    returning i64
    (MediaData__clinit)
    return (deref MediaData__sv_hashMap)
# jsig MediaData__sset_hashMap i64 -> i64
fn MediaData__sset_hashMap (v)
    returning i64
    let v = (jI v)
    (MediaData__clinit)
    MediaData__sv_hashMap = v
    return v
# jsig MediaData__clinit -> i64
fn MediaData__clinit ()
    returning i64
    if ((deref MediaData__sinit) != 0:i64)
        return 0:i64
    MediaData__sinit = 1:i64
    (Object__clinit)
    MediaData__sv_hashMap = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig MediaData__initFields i64 -> i64
fn MediaData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MediaData__init_1 i64 i64 -> i64
fn MediaData__init_1 (this p_a_Name)
    returning i64
    let this = (jI this)
    let p_a_Name = (jI p_a_Name)
    local l_a_Name : i64 = p_a_Name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaData__initFields this)
    (MediaData__uset_name this (deref l_a_Name))
    (MediaData__uset_extension this (jr_concat (jr_str ".") (MediaData__uget_name this)))
    (MediaData__uset_type this (jgetf_NOT_RESIZABLE_MEDIA (MediaTypeData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (MediaData__sget_hashMap) (deref l_a_Name) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MediaData__new_1 i64 -> i64
fn MediaData__new_1 (p_a_Name)
    returning i64
    let p_a_Name = (jI p_a_Name)
    (MediaData__clinit)
    local this : i64 = (jnew (deref jcid_MediaData) (deref jsize_MediaData))
    (MediaData__init_1 (deref this) p_a_Name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaData__m_getName_0 i64 -> i64
fn MediaData__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (MediaData__uget_name this)
# jsig MediaData__m_getType_0 i64 -> i64
fn MediaData__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (MediaData__uget_type this)
# jsig MediaData__m_getExtension_0 i64 -> i64
fn MediaData__m_getExtension_0 (this)
    returning i64
    let this = (jI this)
    return (MediaData__uget_extension this)
# jsig MediaData__m_isConvertableTo_1__pO__xMediaData i64 i64 -> i64
fn MediaData__m_isConvertableTo_1__pO__xMediaData (this p_mediaData)
    returning i64
    let this = (jI this)
    let p_mediaData = (jI p_mediaData)
    local l_mediaData : i64 = p_mediaData
    if (jt (jb ((jt (jb (this == (jgetf_GIF (MediaDataFactory__s_getInstance_0))))) and (jt (jb ((deref l_mediaData) == (jgetf_JPG (MediaDataFactory__s_getInstance_0))))))))
        return 1:i64
    return 0:i64
# jsig MediaData__m_toString_0 i64 -> i64
fn MediaData__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)
# jsig MediaData__s_get_1__pS i64 -> i64
fn MediaData__s_get_1__pS (p_a_Name)
    returning i64
    let p_a_Name = (jI p_a_Name)
    (MediaData__clinit)
    local l_a_Name : i64 = p_a_Name
    local l_mediaData : i64 = (jm_get_1__hS (MediaData__sget_hashMap) (deref l_a_Name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_mediaData) != 0:i64)))
        return (deref l_mediaData)
    else
        (jthrow (Exception__new_1 (jr_str "No Such MediaData")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MediaData__s_getDefault_0 -> i64
fn MediaData__s_getDefault_0 ()
    returning i64
    (MediaData__clinit)
    return (jgetf_JPG (MediaDataFactory__s_getInstance_0))
# jsig MediaData__s_toHashMap_0 -> i64
fn MediaData__s_toHashMap_0 ()
    returning i64
    (MediaData__clinit)
    return (MediaData__sget_hashMap)

