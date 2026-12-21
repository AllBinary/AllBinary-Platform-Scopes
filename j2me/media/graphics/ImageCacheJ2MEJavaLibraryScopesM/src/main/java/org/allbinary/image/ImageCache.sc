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
# jclass ImageCache extends ImageCacheBase
# jfield ImageCache commonStrings tsUtil
global ImageCache__sinit = 0:i64
global ImageCache__sv_NULL_IMAGE_CACHE = 0:i64
# jsig ImageCache__sget_NULL_IMAGE_CACHE -> i64
fn ImageCache__sget_NULL_IMAGE_CACHE ()
    returning i64
    (ImageCache__clinit)
    return (deref ImageCache__sv_NULL_IMAGE_CACHE)
# jsig ImageCache__sset_NULL_IMAGE_CACHE i64 -> i64
fn ImageCache__sset_NULL_IMAGE_CACHE (v)
    returning i64
    let v = (jI v)
    (ImageCache__clinit)
    ImageCache__sv_NULL_IMAGE_CACHE = v
    return v
# jsig ImageCache__clinit -> i64
fn ImageCache__clinit ()
    returning i64
    if ((deref ImageCache__sinit) != 0:i64)
        return 0:i64
    ImageCache__sinit = 1:i64
    (ImageCacheBase__clinit)
    ImageCache__sv_NULL_IMAGE_CACHE = (ImageCache__new_0)
    return 0:i64
# jsig ImageCache__initFields i64 -> i64
fn ImageCache__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCache__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__init_0 i64 -> i64
fn ImageCache__init_0 (this)
    returning i64
    let this = (jI this)
    (ImageCacheBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__initFields this)
    return 0:i64
# jsig ImageCache__new_0 -> i64
fn ImageCache__new_0 ()
    returning i64
    (ImageCache__clinit)
    local this : i64 = (jnew (deref jcid_ImageCache) (deref jsize_ImageCache))
    (ImageCache__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCache__m_addListener_1__pO__xAny i64 i64 -> i64
fn ImageCache__m_addListener_1__pO__xAny (this p_renderer)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    local l_renderer : i64 = p_renderer
    return 0:i64
# jsig ImageCache__m_getIndex_1__pO__xAny i64 i64 -> i64
fn ImageCache__m_getIndex_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_gdResources : i64 = (GDResources__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceStringArray : i64 = (jgetf_resourceStringArray (deref l_gdResources))
    local l_size : i64 = (jr_alen (deref l_resourceStringArray))
    local l_index : i64 = 0:i64
    local jfirst_N75556 : bool = true
    loop ()
        if (not (deref jfirst_N75556))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75556 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (deref l_resourceStringArray) (deref l_index)) == (deref l_key))))
            return (deref l_index)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImageCache__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "unable to find key: ")) (jm_toString_1__hO__xAny (StringUtil__s_getInstance_0) (deref l_key)))) this (jgetf_RUN (ImageCache__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_get_3__pSII i64 i64 i64 i64 -> i64
fn ImageCache__m_get_3__pSII (this p_caller p_width p_height)
    returning i64
    let this = (jI this)
    let p_caller = (jI p_caller)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_caller : i64 = p_caller
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_foundIndex : i64 = (jm_getIndexWH_2__hII this (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_getFromAvailable_3__hIII this (deref l_foundIndex) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image) == (NullImage__sget_NULL_IMAGE))))
        (ImageCache__uset_volume this (jladd (ImageCache__uget_volume this) (ji ((deref l_width) * (deref l_height)))))
        if (jt (jb ((ImageCache__uget_volume this) > 32000:i64)))
            (jm_gc_0 (ImageCache__uget_tsUtil this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (ImageCache__uset_volume this 0:i64)
            _;
        l_image = (jm_createImage_3__hSII this (deref l_caller) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_widths : i64 = (ImageCache__uget_widths this)
        if (jt (jb ((ImageCache__uget_nextIndex this) > (ji ((jr_alen (deref l_widths)) - 1:i64)))))
            if (jt (jb ((deref l_foundIndex) == -1:i64)))
                l_foundIndex = (ImageCache__uget_nextIndex this)
                (jr_aset (deref l_widths) (ImageCache__uget_nextIndex this) (deref l_width))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jr_aset (ImageCache__uget_heights this) (ImageCache__uget_nextIndex this) (deref l_height))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (ImageCache__uset_nextIndex this (ji ((ImageCache__uget_nextIndex this) + 1:i64)))
                _;
            (jm_add_1__hO__xImage (jr_aget (ImageCache__uget_listOfList this) (deref l_foundIndex)) (deref l_image))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_image)
# jsig ImageCache__m_getWithKey_1__pO__xAny i64 i64 -> i64
fn ImageCache__m_getWithKey_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_image : i64 = (jm_getImage_1__hO__xAny this (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image) == (NullImage__sget_NULL_IMAGE))))
        local l_resourceUtil : i64 = (ResourceUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_resourceInputStream : i64 = (jm_getResourceAsStream_1__hO__xString (deref l_resourceUtil) (deref l_key))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_resourceInputStream) == 0:i64)))
            (jthrow (RuntimeException__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Image resource is not available for key: ")) (jm_toString_1__hO__xAny (StringUtil__s_getInstance_0) (deref l_key))))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        loop ()
            l_image = (jm_createImageFromInputStream_2__hOO__xAny_InputStream this (deref l_key) (deref l_resourceInputStream))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (ImageCache__uget_logUtil this) (jr_str "Exception: Trying Again After GC") this (jgetf_GET (ImageCache__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (ImageCache__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "InputStream: ")) (jm_toString_1__hO__xInputStream (StringUtil__s_getInstance_0) (deref l_resourceInputStream)))) this (jgetf_GET (ImageCache__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_gc_0 (ImageCache__uget_tsUtil this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_gc_0 (ImageCache__uget_tsUtil this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (ImageCache__uget_logUtil this) (Memory__s_getInfo_0) this (jgetf_GET (ImageCache__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (Thread__s_sleep_1__hI 100:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_image = (jm_createImageFromInputStream_2__hOO__xAny_InputStream this (deref l_key) (deref l_resourceInputStream))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (J2MEUtil__s_isHTML_0))
            _;
        else
            (jm_close_0 (deref l_resourceInputStream))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_put_2__hOO__xAny_Image (ImageCache__uget_hashtable this) (deref l_key) (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_image)
# jsig ImageCache__m_loadImageForAnimation_0 i64 -> i64
fn ImageCache__m_loadImageForAnimation_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageCache__m_progressEnded_0 i64 -> i64
fn ImageCache__m_progressEnded_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageCache__m_runTask_0 i64 -> i64
fn ImageCache__m_runTask_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageCache__m_isLazy_0 i64 -> i64
fn ImageCache__m_isLazy_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

