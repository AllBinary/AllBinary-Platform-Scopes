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
# jpackage org.allbinary.input.media.image
# jclass InputImageType extends Object
# jfield InputImageType name index
global InputImageType__sinit = 0:i64
global InputImageType__sv_hashMap = 0:i64
# jsig InputImageType__sget_hashMap -> i64
fn InputImageType__sget_hashMap ()
    returning i64
    (InputImageType__clinit)
    return (deref InputImageType__sv_hashMap)
# jsig InputImageType__sset_hashMap i64 -> i64
fn InputImageType__sset_hashMap (v)
    returning i64
    let v = (jI v)
    (InputImageType__clinit)
    InputImageType__sv_hashMap = v
    return v
global InputImageType__sv_TYPE_VECTOR = 0:i64
# jsig InputImageType__sget_TYPE_VECTOR -> i64
fn InputImageType__sget_TYPE_VECTOR ()
    returning i64
    (InputImageType__clinit)
    return (deref InputImageType__sv_TYPE_VECTOR)
# jsig InputImageType__sset_TYPE_VECTOR i64 -> i64
fn InputImageType__sset_TYPE_VECTOR (v)
    returning i64
    let v = (jI v)
    (InputImageType__clinit)
    InputImageType__sv_TYPE_VECTOR = v
    return v
global InputImageType__sv_CAPTURE = 0:i64
# jsig InputImageType__sget_CAPTURE -> i64
fn InputImageType__sget_CAPTURE ()
    returning i64
    (InputImageType__clinit)
    return (deref InputImageType__sv_CAPTURE)
# jsig InputImageType__sset_CAPTURE i64 -> i64
fn InputImageType__sset_CAPTURE (v)
    returning i64
    let v = (jI v)
    (InputImageType__clinit)
    InputImageType__sv_CAPTURE = v
    return v
global InputImageType__sv_COMPARISON = 0:i64
# jsig InputImageType__sget_COMPARISON -> i64
fn InputImageType__sget_COMPARISON ()
    returning i64
    (InputImageType__clinit)
    return (deref InputImageType__sv_COMPARISON)
# jsig InputImageType__sset_COMPARISON i64 -> i64
fn InputImageType__sset_COMPARISON (v)
    returning i64
    let v = (jI v)
    (InputImageType__clinit)
    InputImageType__sv_COMPARISON = v
    return v
global InputImageType__sv_MOTION = 0:i64
# jsig InputImageType__sget_MOTION -> i64
fn InputImageType__sget_MOTION ()
    returning i64
    (InputImageType__clinit)
    return (deref InputImageType__sv_MOTION)
# jsig InputImageType__sset_MOTION i64 -> i64
fn InputImageType__sset_MOTION (v)
    returning i64
    let v = (jI v)
    (InputImageType__clinit)
    InputImageType__sv_MOTION = v
    return v
# jsig InputImageType__clinit -> i64
fn InputImageType__clinit ()
    returning i64
    if ((deref InputImageType__sinit) != 0:i64)
        return 0:i64
    InputImageType__sinit = 1:i64
    (Object__clinit)
    InputImageType__sv_hashMap = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    InputImageType__sv_TYPE_VECTOR = (BasicArrayListD__new_0)
    InputImageType__sv_CAPTURE = (InputImageType__new_2 (jr_str "Capture") 0:i64)
    InputImageType__sv_COMPARISON = (InputImageType__new_2 (jr_str "Comparison") 1:i64)
    InputImageType__sv_MOTION = (InputImageType__new_2 (jr_str "Motion") 2:i64)
    return 0:i64
# jsig InputImageType__initFields i64 -> i64
fn InputImageType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputImageType__init_2 i64 i64 i64 -> i64
fn InputImageType__init_2 (this p_name p_index)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_index = (jI p_index)
    local l_name : i64 = p_name
    local l_index : i64 = p_index
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputImageType__initFields this)
    (InputImageType__uset_name this (deref l_name))
    (InputImageType__uset_index this (deref l_index))
    (jm_add_1__hO (InputImageType__sget_TYPE_VECTOR) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (InputImageType__sget_hashMap) (jm_getName_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputImageType__new_2 i64 i64 -> i64
fn InputImageType__new_2 (p_name p_index)
    returning i64
    let p_name = (jI p_name)
    let p_index = (jI p_index)
    (InputImageType__clinit)
    local this : i64 = (jnew (deref jcid_InputImageType) (deref jsize_InputImageType))
    (InputImageType__init_2 (deref this) p_name p_index)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputImageType__m_toString_0 i64 -> i64
fn InputImageType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_str "ImageType: ") (jm_getName_0 this))
# jsig InputImageType__m_getName_0 i64 -> i64
fn InputImageType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (InputImageType__uget_name this)
# jsig InputImageType__s_getInstance_1__pS i64 -> i64
fn InputImageType__s_getInstance_1__pS (p_imageTypeString)
    returning i64
    let p_imageTypeString = (jI p_imageTypeString)
    (InputImageType__clinit)
    local l_imageTypeString : i64 = p_imageTypeString
    return (jm_get_1__hS (InputImageType__sget_hashMap) (deref l_imageTypeString))
# jsig InputImageType__s_getAllAsVector_0 -> i64
fn InputImageType__s_getAllAsVector_0 ()
    returning i64
    (InputImageType__clinit)
    return (InputImageType__sget_TYPE_VECTOR)
# jsig InputImageType__m_getIndex_0 i64 -> i64
fn InputImageType__m_getIndex_0 (this)
    returning i64
    let this = (jI this)
    return (InputImageType__uget_index this)

