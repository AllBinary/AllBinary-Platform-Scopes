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
# jpackage org.allbinary.media.image
# jclass ImageCompleteUtil extends Object
# jfield ImageCompleteUtil timeDelayHelper allTimeDelayHelper
global ImageCompleteUtil__sinit = 0:i64
global ImageCompleteUtil__sv_instance = 0:i64
# jsig ImageCompleteUtil__sget_instance -> i64
fn ImageCompleteUtil__sget_instance ()
    returning i64
    (ImageCompleteUtil__clinit)
    return (deref ImageCompleteUtil__sv_instance)
# jsig ImageCompleteUtil__sset_instance i64 -> i64
fn ImageCompleteUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageCompleteUtil__clinit)
    ImageCompleteUtil__sv_instance = v
    return v
# jsig ImageCompleteUtil__clinit -> i64
fn ImageCompleteUtil__clinit ()
    returning i64
    if ((deref ImageCompleteUtil__sinit) != 0:i64)
        return 0:i64
    ImageCompleteUtil__sinit = 1:i64
    (Object__clinit)
    ImageCompleteUtil__sv_instance = (ImageCompleteUtil__new_0)
    return 0:i64
# jsig ImageCompleteUtil__initFields i64 -> i64
fn ImageCompleteUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCompleteUtil__uset_timeDelayHelper this (TimeDelayHelper__new_1 18000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCompleteUtil__uset_allTimeDelayHelper this (TimeDelayHelper__new_1 120000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCompleteUtil__init_0 i64 -> i64
fn ImageCompleteUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageCompleteUtil__initFields this)
# jsig ImageCompleteUtil__new_0 -> i64
fn ImageCompleteUtil__new_0 ()
    returning i64
    (ImageCompleteUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageCompleteUtil) (deref jsize_ImageCompleteUtil))
    (ImageCompleteUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCompleteUtil__s_getInstance_0 -> i64
fn ImageCompleteUtil__s_getInstance_0 ()
    returning i64
    (ImageCompleteUtil__clinit)
    return (ImageCompleteUtil__sget_instance)
# jsig ImageCompleteUtil__m_waitForImage_2__pOS__xImage_String i64 i64 i64 -> i64
fn ImageCompleteUtil__m_waitForImage_2__pOS__xImage_String (this p_image p_name)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_name = (jI p_name)
    local l_image : i64 = p_image
    local l_name : i64 = p_name
    (jm_setStartTime_0 (ImageCompleteUtil__uget_timeDelayHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForATime_3__hOSO this (deref l_image) (deref l_name) (ImageCompleteUtil__uget_timeDelayHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCompleteUtil__m_isReady_3__pOSO__xImage_String_TimeDelayHelper i64 i64 i64 i64 -> i64
fn ImageCompleteUtil__m_isReady_3__pOSO__xImage_String_TimeDelayHelper (this p_image p_name p_timeDelayHelper)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_name = (jI p_name)
    let p_timeDelayHelper = (jI p_timeDelayHelper)
    local l_image : i64 = p_image
    local l_name : i64 = p_name
    local l_timeDelayHelper : i64 = p_timeDelayHelper
    local l_playnImage : i64 = (deref l_image)
    if (jt (jb ((jt (jnot (jm_isReady_0 (jm_getImage_0 (deref l_playnImage))))) and (jt (jb ((jladd (jm_width_0 (jm_getImage_0 (deref l_playnImage))) (jm_height_0 (jm_getImage_0 (deref l_playnImage)))) == 0:i64))))))
        if (jt (jm_isTime_0 (deref l_timeDelayHelper)))
            (jthrow (Exception__new_1 (jr_concat (jr_str "isReady: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: ") (deref l_name))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    return 1:i64
# jsig ImageCompleteUtil__m_waitForATime_3__pOSO__xImage_String_TimeDelayHelper i64 i64 i64 i64 -> i64
fn ImageCompleteUtil__m_waitForATime_3__pOSO__xImage_String_TimeDelayHelper (this p_image p_name p_timeDelayHelper)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_name = (jI p_name)
    let p_timeDelayHelper = (jI p_timeDelayHelper)
    local l_image : i64 = p_image
    local l_name : i64 = p_name
    local l_timeDelayHelper : i64 = p_timeDelayHelper
    local l_playnImage : i64 = (deref l_image)
    loop ()
        if (jt (jb ((jt (jnot (jm_isReady_0 (jm_getImage_0 (deref l_playnImage))))) and (jt (jb ((jladd (jm_width_0 (jm_getImage_0 (deref l_playnImage))) (jm_height_0 (jm_getImage_0 (deref l_playnImage)))) == 0:i64))))))
            if (jt (jm_isTime_0 (deref l_timeDelayHelper)))
                (jthrow (Exception__new_1 (jr_concat (jr_str "waitFor: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: ") (deref l_name))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCompleteUtil__m_waitForAll_0 i64 -> i64
fn ImageCompleteUtil__m_waitForAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_setStartTime_0 (ImageCompleteUtil__uget_allTimeDelayHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_getHashtable_0 (GameFeatureImageCacheFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectArray : i64 = (jm_getKeysAsArray_1__hO__xHashtable (HashtableUtil__s_getInstance_0) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_objectArray))
    (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Total: ") (jr_strOfLong (deref l_size))) this (jr_str "waitForAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72961 : bool = true
    loop ()
        if (not (deref jfirst_N72961))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72961 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_waitForATime_3__hOOO this (jm_get_1__hO (deref l_hashtable) (jr_aget (deref l_objectArray) (deref l_index))) (jr_aget (deref l_objectArray) (deref l_index)) (ImageCompleteUtil__uget_allTimeDelayHelper this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

