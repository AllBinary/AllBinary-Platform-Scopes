#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass ImageWaitCompleteUtil extends ImageCompleteUtil
# jfield ImageWaitCompleteUtil logUtil timeDelayHelper allTimeDelayHelper
global ImageWaitCompleteUtil__sinit = 0:i64
# jsig ImageWaitCompleteUtil__clinit -> i64
fn ImageWaitCompleteUtil__clinit ()
    returning i64
    if ((deref ImageWaitCompleteUtil__sinit) != 0:i64)
        return 0:i64
    ImageWaitCompleteUtil__sinit = 1:i64
    (ImageCompleteUtil__clinit)
    return 0:i64
# jsig ImageWaitCompleteUtil__initFields i64 -> i64
fn ImageWaitCompleteUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageWaitCompleteUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageWaitCompleteUtil__uset_timeDelayHelper this (TimeDelayHelper__new_1 18000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageWaitCompleteUtil__uset_allTimeDelayHelper this (TimeDelayHelper__new_1 120000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageWaitCompleteUtil__init_0 i64 -> i64
fn ImageWaitCompleteUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (ImageCompleteUtil__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageWaitCompleteUtil__initFields this)
    return 0:i64
# jsig ImageWaitCompleteUtil__new_0 -> i64
fn ImageWaitCompleteUtil__new_0 ()
    returning i64
    (ImageWaitCompleteUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageWaitCompleteUtil) (deref jsize_ImageWaitCompleteUtil))
    (ImageWaitCompleteUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageWaitCompleteUtil__m_waitForImage_2__pOS__xImage_String i64 i64 i64 -> i64
fn ImageWaitCompleteUtil__m_waitForImage_2__pOS__xImage_String (this p_image p_name)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_name = (jI p_name)
    local l_image : i64 = p_image
    local l_name : i64 = p_name
    (jm_setStartTimeTNT_0 (ImageWaitCompleteUtil__uget_timeDelayHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForATime_3__hOSO this (deref l_image) (deref l_name) (ImageWaitCompleteUtil__uget_timeDelayHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageWaitCompleteUtil__m_handleTimeout_1__pS i64 i64 -> i64
fn ImageWaitCompleteUtil__m_handleTimeout_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    if (jt (jm_isTimeTNT_0 (ImageWaitCompleteUtil__uget_timeDelayHelper this)))
        (jthrow (Exception__new_1 (jr_concat (jr_str "isReady: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: ") (deref l_name))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageWaitCompleteUtil__m_waitForATime_3__pOSO__xImage_String_TimeDelayHelper i64 i64 i64 i64 -> i64
fn ImageWaitCompleteUtil__m_waitForATime_3__pOSO__xImage_String_TimeDelayHelper (this p_image p_name p_timeDelayHelper)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_name = (jI p_name)
    let p_timeDelayHelper = (jI p_timeDelayHelper)
    local l_image : i64 = p_image
    local l_name : i64 = p_name
    local l_timeDelayHelper : i64 = p_timeDelayHelper
    local l_playnImage : i64 = (deref l_image)
    local l_playnCoreImage : i64 = (jm_getImage_0 (deref l_playnImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((jt (jnot (jm_isReady_0 (deref l_playnCoreImage)))) or (jt (jb ((jladd (jm_width_0 (deref l_playnCoreImage)) (jm_height_0 (deref l_playnCoreImage))) <= 0:i64))))))
            if (jt (jm_isTimeTNT_0 (deref l_timeDelayHelper)))
                (jthrow (Exception__new_1 (jr_concat (jr_str "waitFor: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: ") (deref l_name))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isReady_0 (deref l_image))))
        (jm_init_1__hU (deref l_image) (jm_getImage_0 (deref l_image)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageWaitCompleteUtil__m_waitForAll_0 i64 -> i64
fn ImageWaitCompleteUtil__m_waitForAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_setStartTimeTNT_0 (ImageWaitCompleteUtil__uget_allTimeDelayHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_getHashtableP_0 (GameFeatureImageCacheFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (HashtableUtil__s_getInstance_0) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_objectArray))
    (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Image Total: ") (jr_strOfLong (deref l_size))) this (jr_str "waitForAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73988 : bool = true
    loop ()
        if (not (deref jfirst_N73988))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73988 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_waitForATime_3__hOOO this (jm_get_1__hO (deref l_hashtable) (jr_aget (deref l_objectArray) (deref l_index))) (jr_aget (deref l_objectArray) (deref l_index)) (ImageWaitCompleteUtil__uget_allTimeDelayHelper this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

