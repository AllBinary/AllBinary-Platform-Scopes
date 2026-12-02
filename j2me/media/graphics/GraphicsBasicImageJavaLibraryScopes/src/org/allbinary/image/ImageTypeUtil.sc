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
# jpackage org.allbinary.image
# jclass ImageTypeUtil extends Object
# jfield ImageTypeUtil PNG JPG GIF list
global ImageTypeUtil__sinit = 0:i64
global ImageTypeUtil__sv_SINGLETON = 0:i64
# jsig ImageTypeUtil__sget_SINGLETON -> i64
fn ImageTypeUtil__sget_SINGLETON ()
    returning i64
    (ImageTypeUtil__clinit)
    return (deref ImageTypeUtil__sv_SINGLETON)
# jsig ImageTypeUtil__sset_SINGLETON i64 -> i64
fn ImageTypeUtil__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (ImageTypeUtil__clinit)
    ImageTypeUtil__sv_SINGLETON = v
    return v
# jsig ImageTypeUtil__clinit -> i64
fn ImageTypeUtil__clinit ()
    returning i64
    if ((deref ImageTypeUtil__sinit) != 0:i64)
        return 0:i64
    ImageTypeUtil__sinit = 1:i64
    (Object__clinit)
    ImageTypeUtil__sv_SINGLETON = (ImageTypeUtil__new_0)
    return 0:i64
# jsig ImageTypeUtil__initFields i64 -> i64
fn ImageTypeUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageTypeUtil__uset_PNG this (jr_str "png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTypeUtil__uset_JPG this (jr_str "jpg"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTypeUtil__uset_GIF this (jr_str "gif"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTypeUtil__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageTypeUtil__init_0 i64 -> i64
fn ImageTypeUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTypeUtil__initFields this)
    (jm_add_1__hS (ImageTypeUtil__uget_list this) (ImageTypeUtil__uget_JPG this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (ImageTypeUtil__uget_list this) (ImageTypeUtil__uget_GIF this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (ImageTypeUtil__uget_list this) (ImageTypeUtil__uget_PNG this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageTypeUtil__new_0 -> i64
fn ImageTypeUtil__new_0 ()
    returning i64
    (ImageTypeUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageTypeUtil) (deref jsize_ImageTypeUtil))
    (ImageTypeUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageTypeUtil__m_isSupported_1__pS i64 i64 -> i64
fn ImageTypeUtil__m_isSupported_1__pS (this p_mediaFileType)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    local l_mediaFileType : i64 = p_mediaFileType
    l_mediaFileType = (jm_toLowerCase_0 (deref l_mediaFileType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (ImageTypeUtil__uget_list this)) - 1:i64))
    local jfirst_N66647 : bool = true
    loop ()
        if (not (deref jfirst_N66647))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N66647 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_name : i64 = (jr_aget (jgetf_objectArray (ImageTypeUtil__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_mediaFileType) (deref l_name)) == 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageTypeUtil__s_getInstance_0 -> i64
fn ImageTypeUtil__s_getInstance_0 ()
    returning i64
    (ImageTypeUtil__clinit)
    return (ImageTypeUtil__sget_SINGLETON)

