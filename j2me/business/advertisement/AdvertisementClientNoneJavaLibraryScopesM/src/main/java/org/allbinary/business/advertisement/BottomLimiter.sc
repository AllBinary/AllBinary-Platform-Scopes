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
# jclass BottomLimiter extends Object
# jfield BottomLimiter bottom deltaY lower higher
global BottomLimiter__sinit = 0:i64
global BottomLimiter__sv_instance = 0:i64
# jsig BottomLimiter__sget_instance -> i64
fn BottomLimiter__sget_instance ()
    returning i64
    (BottomLimiter__clinit)
    return (deref BottomLimiter__sv_instance)
# jsig BottomLimiter__sset_instance i64 -> i64
fn BottomLimiter__sset_instance (v)
    returning i64
    let v = (jI v)
    (BottomLimiter__clinit)
    BottomLimiter__sv_instance = v
    return v
# jsig BottomLimiter__clinit -> i64
fn BottomLimiter__clinit ()
    returning i64
    if ((deref BottomLimiter__sinit) != 0:i64)
        return 0:i64
    BottomLimiter__sinit = 1:i64
    (Object__clinit)
    BottomLimiter__sv_instance = (BottomLimiter__new_0)
    return 0:i64
# jsig BottomLimiter__initFields i64 -> i64
fn BottomLimiter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BottomLimiter__s_getInstance_0 -> i64
fn BottomLimiter__s_getInstance_0 ()
    returning i64
    (BottomLimiter__clinit)
    return (BottomLimiter__sget_instance)
# jsig BottomLimiter__init_0 i64 -> i64
fn BottomLimiter__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BottomLimiter__initFields this)
    return 0:i64
# jsig BottomLimiter__new_0 -> i64
fn BottomLimiter__new_0 ()
    returning i64
    (BottomLimiter__clinit)
    local this : i64 = (jnew (deref jcid_BottomLimiter) (deref jsize_BottomLimiter))
    (BottomLimiter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BottomLimiter__m_init_2__pII i64 i64 i64 -> i64
fn BottomLimiter__m_init_2__pII (this p_lower p_higher)
    returning i64
    let this = (jI this)
    let p_lower = (jI p_lower)
    let p_higher = (jI p_higher)
    local l_lower : i64 = p_lower
    local l_higher : i64 = p_higher
    (BottomLimiter__uset_lower this (deref l_lower))
    (BottomLimiter__uset_higher this (deref l_higher))
    return 0:i64
# jsig BottomLimiter__m_update_0 i64 -> i64
fn BottomLimiter__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameAdState : i64 = (jm_getCurrentInstance_0 (GameAdStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isShowingAt_0 (deref l_gameAdState)))
        (BottomLimiter__uset_deltaY this (BottomLimiter__uget_higher this))
        _;
    else
        (BottomLimiter__uset_deltaY this (BottomLimiter__uget_lower this))
        _;
    (BottomLimiter__uset_bottom this (ji ((jm_getLastHeight_0 (deref l_displayInfo)) - (BottomLimiter__uget_deltaY this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BottomLimiter__m_getDeltaY_0 i64 -> i64
fn BottomLimiter__m_getDeltaY_0 (this)
    returning i64
    let this = (jI this)
    return (BottomLimiter__uget_deltaY this)
# jsig BottomLimiter__m_getBottom_0 i64 -> i64
fn BottomLimiter__m_getBottom_0 (this)
    returning i64
    let this = (jI this)
    return (BottomLimiter__uget_bottom this)

