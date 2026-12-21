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
# jpackage org.allbinary.business.advertisement
# jclass Advertisements extends Object
# jfield Advertisements bannerList pageList myRandomFactory
global Advertisements__sinit = 0:i64
# jsig Advertisements__clinit -> i64
fn Advertisements__clinit ()
    returning i64
    if ((deref Advertisements__sinit) != 0:i64)
        return 0:i64
    Advertisements__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Advertisements__initFields i64 -> i64
fn Advertisements__initFields (this)
    returning i64
    let this = (jI this)
    (Advertisements__uset_bannerList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Advertisements__uset_pageList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Advertisements__uset_myRandomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Advertisements__init_0 i64 -> i64
fn Advertisements__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Advertisements__initFields this)
# jsig Advertisements__new_0 -> i64
fn Advertisements__new_0 ()
    returning i64
    (Advertisements__clinit)
    local this : i64 = (jnew (deref jcid_Advertisements) (deref jsize_Advertisements))
    (Advertisements__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Advertisements__m_addPage_1__pO__xAdvertisementProcessorInterface i64 i64 -> i64
fn Advertisements__m_addPage_1__pO__xAdvertisementProcessorInterface (this p_advertisementProcessorInterface)
    returning i64
    let this = (jI this)
    let p_advertisementProcessorInterface = (jI p_advertisementProcessorInterface)
    local l_advertisementProcessorInterface : i64 = p_advertisementProcessorInterface
    if (jt (jnot (jm_contains_1__hO__xAdvertisementProcessorInterface (Advertisements__uget_pageList this) (deref l_advertisementProcessorInterface))))
        (jm_add_1__hO__xAdvertisementProcessorInterface (Advertisements__uget_pageList this) (deref l_advertisementProcessorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Advertisements__m_startRandomPage_0 i64 -> i64
fn Advertisements__m_startRandomPage_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 (Advertisements__uget_pageList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        local l_random : i64 = (jm_getAbsoluteNextInt_1__hI (Advertisements__uget_myRandomFactory this) (deref l_size))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_advertisementProcessorInterface : i64 = (jr_aget (jgetf_objectArray (Advertisements__uget_pageList this)) (deref l_random))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_start_0 (deref l_advertisementProcessorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Advertisements__m_processRandomPage_0 i64 -> i64
fn Advertisements__m_processRandomPage_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isLocked_0 (LockedUtil__s_getInstance_0)))
        local l_size : i64 = (jm_size_0 (Advertisements__uget_pageList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_size) > 0:i64)))
            local l_random : i64 = (jm_getAbsoluteNextInt_1__hI (Advertisements__uget_myRandomFactory this) (deref l_size))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_advertisementProcessorInterface : i64 = (jr_aget (jgetf_objectArray (Advertisements__uget_pageList this)) (deref l_random))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_process_0 (deref l_advertisementProcessorInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig Advertisements__m_stopAllPage_0 i64 -> i64
fn Advertisements__m_stopAllPage_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jm_size_0 (Advertisements__uget_pageList this))
    local jfirst_N67521 : bool = true
    loop ()
        jfirst_N67521 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_advertisementProcessorInterface : i64 = (jr_aget (jgetf_objectArray (Advertisements__uget_pageList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_stop_0 (deref l_advertisementProcessorInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Advertisements__m_addBanner_1__pO__xAdvertisementProcessorInterface i64 i64 -> i64
fn Advertisements__m_addBanner_1__pO__xAdvertisementProcessorInterface (this p_advertisementProcessorInterface)
    returning i64
    let this = (jI this)
    let p_advertisementProcessorInterface = (jI p_advertisementProcessorInterface)
    local l_advertisementProcessorInterface : i64 = p_advertisementProcessorInterface
    if (jt (jnot (jm_contains_1__hO__xAdvertisementProcessorInterface (Advertisements__uget_bannerList this) (deref l_advertisementProcessorInterface))))
        (jm_add_1__hO__xAdvertisementProcessorInterface (Advertisements__uget_bannerList this) (deref l_advertisementProcessorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Advertisements__m_startAll_0 i64 -> i64
fn Advertisements__m_startAll_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jm_size_0 (Advertisements__uget_bannerList this))
    local jfirst_N67835 : bool = true
    loop ()
        jfirst_N67835 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_advertisementProcessorInterface : i64 = (jr_aget (jgetf_objectArray (Advertisements__uget_bannerList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_start_0 (deref l_advertisementProcessorInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Advertisements__m_stopAllBanner_0 i64 -> i64
fn Advertisements__m_stopAllBanner_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jm_size_0 (Advertisements__uget_bannerList this))
    local jfirst_N68024 : bool = true
    loop ()
        jfirst_N68024 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_advertisementProcessorInterface : i64 = (jr_aget (jgetf_objectArray (Advertisements__uget_bannerList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_stop_0 (deref l_advertisementProcessorInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Advertisements__m_getBanner_1__pI i64 i64 -> i64
fn Advertisements__m_getBanner_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_advertisementProcessorInterface : i64 = (jr_aget (jgetf_objectArray (Advertisements__uget_bannerList this)) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_advertisementProcessorInterface)
# jsig Advertisements__m_stopAll_0 i64 -> i64
fn Advertisements__m_stopAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_stopAllBanner_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_stopAllPage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

