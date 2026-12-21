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
# jclass ImageCacheBase extends Object
# jfield ImageCacheBase logUtil imageFactory hashtable SIZE widths heights listOfList availableListOfList volume nextIndex
global ImageCacheBase__sinit = 0:i64
# jsig ImageCacheBase__clinit -> i64
fn ImageCacheBase__clinit ()
    returning i64
    if ((deref ImageCacheBase__sinit) != 0:i64)
        return 0:i64
    ImageCacheBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageCacheBase__initFields i64 -> i64
fn ImageCacheBase__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCacheBase__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_imageFactory this (ImageFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_SIZE this 128:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_widths this (jr_newArray (ImageCacheBase__uget_SIZE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_heights this (jr_newArray (ImageCacheBase__uget_SIZE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_listOfList this (jr_newArray (ImageCacheBase__uget_SIZE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_availableListOfList this (jr_newArray (ImageCacheBase__uget_SIZE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_volume this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__uset_nextIndex this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCacheBase__init_0 i64 -> i64
fn ImageCacheBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCacheBase__initFields this)
    local l_index : i64 = (ji ((jr_alen (ImageCacheBase__uget_listOfList this)) - 1:i64))
    local jfirst_N74894 : bool = true
    loop ()
        if (not (deref jfirst_N74894))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N74894 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (ImageCacheBase__uget_listOfList this) (deref l_index) (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (ImageCacheBase__uget_availableListOfList this)) - 1:i64))
    local jfirst_N75036 : bool = true
    loop ()
        if (not (deref jfirst_N75036))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N75036 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (ImageCacheBase__uget_availableListOfList this) (deref l_index) (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCacheBase__new_0 -> i64
fn ImageCacheBase__new_0 ()
    returning i64
    (ImageCacheBase__clinit)
    local this : i64 = (jnew (deref jcid_ImageCacheBase) (deref jsize_ImageCacheBase))
    (ImageCacheBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCacheBase__m_getImage_1__pO__xAny i64 i64 -> i64
fn ImageCacheBase__m_getImage_1__pO__xAny (this p_resourceId)
    returning i64
    let this = (jI this)
    let p_resourceId = (jI p_resourceId)
    local l_resourceId : i64 = p_resourceId
    local l_imageCanBeNull : i64 = (jm_get_1__hO__xAny (ImageCacheBase__uget_hashtable this) (deref l_resourceId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_imageCanBeNull) == 0:i64)))
        return (NullImage__sget_NULL_IMAGE)
    return (deref l_imageCanBeNull)
# jsig ImageCacheBase__m_releaseAll_0 i64 -> i64
fn ImageCacheBase__m_releaseAll_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (ji ((jr_alen (ImageCacheBase__uget_listOfList this)) - 1:i64))
    local jfirst_N75392 : bool = true
    loop ()
        if (not (deref jfirst_N75392))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N75392 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_clear_0 (jr_aget (ImageCacheBase__uget_availableListOfList this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hO (jr_aget (ImageCacheBase__uget_availableListOfList this) (deref l_index)) (jr_aget (ImageCacheBase__uget_listOfList this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImageCacheBase__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "ImageCache: ")) (jm_toString_0 this))) this (jr_str "releaseAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCacheBase__m_getIndexWH_2__pII i64 i64 i64 -> i64
fn ImageCacheBase__m_getIndexWH_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_foundIndex : i64 = -1:i64
    local l_size : i64 = (jr_alen (ImageCacheBase__uget_widths this))
    local l_index : i64 = 0:i64
    local jfirst_N75771 : bool = true
    loop ()
        if (not (deref jfirst_N75771))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75771 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jt (jb ((jr_aget (ImageCacheBase__uget_widths this) (deref l_index)) == (deref l_width)))) and (jt (jb ((jr_aget (ImageCacheBase__uget_heights this) (deref l_index)) == (deref l_height)))))))
            l_foundIndex = (deref l_index)
            return (deref l_foundIndex)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_foundIndex)
# jsig ImageCacheBase__m_getFromAvailable_3__pIII i64 i64 i64 i64 -> i64
fn ImageCacheBase__m_getFromAvailable_3__pIII (this p_foundIndex p_width p_height)
    returning i64
    let this = (jI this)
    let p_foundIndex = (jI p_foundIndex)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_foundIndex : i64 = p_foundIndex
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    if (jt (jb ((deref l_foundIndex) != -1:i64)))
        if (jt (jb ((jm_size_0 (jr_aget (ImageCacheBase__uget_availableListOfList this) (deref l_foundIndex))) > 0:i64)))
            local l_list : i64 = (jr_aget (ImageCacheBase__uget_availableListOfList this) (deref l_foundIndex))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (jm_removeAt_1__hI (deref l_list) (ji ((jm_size_0 (deref l_list)) - 1:i64)))
        _;
    return (NullImage__sget_NULL_IMAGE)
# jsig ImageCacheBase__m_get_3__pSII i64 i64 i64 i64 -> i64
fn ImageCacheBase__m_get_3__pSII (this p_caller p_width p_height)
    returning i64
    let this = (jI this)
    let p_caller = (jI p_caller)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_caller : i64 = p_caller
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCacheBase__m_getWithKey_1__pO__xAny i64 i64 -> i64
fn ImageCacheBase__m_getWithKey_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCacheBase__m_createImage_3__pSII i64 i64 i64 i64 -> i64
fn ImageCacheBase__m_createImage_3__pSII (this p_caller p_width p_height)
    returning i64
    let this = (jI this)
    let p_caller = (jI p_caller)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_caller : i64 = p_caller
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return (jm_createImage_3__hSII (ImageCacheBase__uget_imageFactory this) (deref l_caller) (deref l_width) (deref l_height))
# jsig ImageCacheBase__m_createImageFromInputStream_2__pOO__xAny_InputStream i64 i64 i64 -> i64
fn ImageCacheBase__m_createImageFromInputStream_2__pOO__xAny_InputStream (this p_key p_inputStream)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_inputStream = (jI p_inputStream)
    local l_key : i64 = p_key
    local l_inputStream : i64 = p_inputStream
    return (jm_createImageFromInputStream_2__hOO__xAny_InputStream (ImageCacheBase__uget_imageFactory this) (deref l_key) (deref l_inputStream))
# jsig ImageCacheBase__m_toString_0 i64 -> i64
fn ImageCacheBase__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((ImageCacheBase__uget_nextIndex this) - 1:i64))
    local jfirst_N76912 : bool = true
    loop ()
        if (not (deref jfirst_N76912))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N76912 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_width : i64 = (jr_aget (ImageCacheBase__uget_widths this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_height : i64 = (jr_aget (ImageCacheBase__uget_heights this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_total : i64 = (jm_size_0 (jr_aget (ImageCacheBase__uget_listOfList this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        local l_totalAvailable : i64 = (jm_size_0 (jr_aget (ImageCacheBase__uget_availableListOfList this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " w: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_width))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " h: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_height))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_TOTAL_LABEL (CommonLabels__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_total))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " available: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_totalAvailable))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig ImageCacheBase__m_getHashtableP_0 i64 -> i64
fn ImageCacheBase__m_getHashtableP_0 (this)
    returning i64
    let this = (jI this)
    return (ImageCacheBase__uget_hashtable this)
# jsig ImageCacheBase__m_init_1__pO__xImage i64 i64 -> i64
fn ImageCacheBase__m_init_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    return 0:i64
# jsig ImageCacheBase__m_initProgress_0 i64 -> i64
fn ImageCacheBase__m_initProgress_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

