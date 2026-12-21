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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LockedFeatureNotificationUtil extends Object
# jfield LockedFeatureNotificationUtil gameNotificationEvent
global LockedFeatureNotificationUtil__sinit = 0:i64
global LockedFeatureNotificationUtil__sv_instance = 0:i64
# jsig LockedFeatureNotificationUtil__sget_instance -> i64
fn LockedFeatureNotificationUtil__sget_instance ()
    returning i64
    (LockedFeatureNotificationUtil__clinit)
    return (deref LockedFeatureNotificationUtil__sv_instance)
# jsig LockedFeatureNotificationUtil__sset_instance i64 -> i64
fn LockedFeatureNotificationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LockedFeatureNotificationUtil__clinit)
    LockedFeatureNotificationUtil__sv_instance = v
    return v
# jsig LockedFeatureNotificationUtil__clinit -> i64
fn LockedFeatureNotificationUtil__clinit ()
    returning i64
    if ((deref LockedFeatureNotificationUtil__sinit) != 0:i64)
        return 0:i64
    LockedFeatureNotificationUtil__sinit = 1:i64
    (Object__clinit)
    LockedFeatureNotificationUtil__sv_instance = (LockedFeatureNotificationUtil__new_0)
    return 0:i64
# jsig LockedFeatureNotificationUtil__initFields i64 -> i64
fn LockedFeatureNotificationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LockedFeatureNotificationUtil__uset_gameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_LOCKED (LicenseStrings__s_getInstance_0)) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 3:i64) (jgetf_RED (BasicColorFactory__s_getInstance_0)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LockedFeatureNotificationUtil__init_0 i64 -> i64
fn LockedFeatureNotificationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LockedFeatureNotificationUtil__initFields this)
# jsig LockedFeatureNotificationUtil__new_0 -> i64
fn LockedFeatureNotificationUtil__new_0 ()
    returning i64
    (LockedFeatureNotificationUtil__clinit)
    local this : i64 = (jnew (deref jcid_LockedFeatureNotificationUtil) (deref jsize_LockedFeatureNotificationUtil))
    (LockedFeatureNotificationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LockedFeatureNotificationUtil__s_getInstance_0 -> i64
fn LockedFeatureNotificationUtil__s_getInstance_0 ()
    returning i64
    (LockedFeatureNotificationUtil__clinit)
    return (LockedFeatureNotificationUtil__sget_instance)
# jsig LockedFeatureNotificationUtil__m_fire_0 i64 -> i64
fn LockedFeatureNotificationUtil__m_fire_0 (this)
    returning i64
    let this = (jI this)
    (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (ErrorSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (LockedFeatureNotificationUtil__uget_gameNotificationEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LockedFeatureNotificationUtil__m_fireWithColor_1__pO__xBasicColor i64 i64 -> i64
fn LockedFeatureNotificationUtil__m_fireWithColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (ErrorSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor (LockedFeatureNotificationUtil__uget_gameNotificationEvent this) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (LockedFeatureNotificationUtil__uget_gameNotificationEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

