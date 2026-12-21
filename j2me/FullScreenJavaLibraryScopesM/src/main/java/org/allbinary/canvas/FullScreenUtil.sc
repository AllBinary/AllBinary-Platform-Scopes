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
# jpackage org.allbinary.canvas
# jclass FullScreenUtil extends Object
global FullScreenUtil__sinit = 0:i64
global FullScreenUtil__sv_instance = 0:i64
# jsig FullScreenUtil__sget_instance -> i64
fn FullScreenUtil__sget_instance ()
    returning i64
    (FullScreenUtil__clinit)
    return (deref FullScreenUtil__sv_instance)
# jsig FullScreenUtil__sset_instance i64 -> i64
fn FullScreenUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FullScreenUtil__clinit)
    FullScreenUtil__sv_instance = v
    return v
# jsig FullScreenUtil__clinit -> i64
fn FullScreenUtil__clinit ()
    returning i64
    if ((deref FullScreenUtil__sinit) != 0:i64)
        return 0:i64
    FullScreenUtil__sinit = 1:i64
    (Object__clinit)
    FullScreenUtil__sv_instance = (FullScreenUtil__new_0)
    return 0:i64
# jsig FullScreenUtil__initFields i64 -> i64
fn FullScreenUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FullScreenUtil__init_0 i64 -> i64
fn FullScreenUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FullScreenUtil__initFields this)
# jsig FullScreenUtil__new_0 -> i64
fn FullScreenUtil__new_0 ()
    returning i64
    (FullScreenUtil__clinit)
    local this : i64 = (jnew (deref jcid_FullScreenUtil) (deref jsize_FullScreenUtil))
    (FullScreenUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FullScreenUtil__s_getInstance_0 -> i64
fn FullScreenUtil__s_getInstance_0 ()
    returning i64
    (FullScreenUtil__clinit)
    return (FullScreenUtil__sget_instance)
# jsig FullScreenUtil__m_initOnRun_2__pOO__xCanvas_CommandListener i64 i64 i64 -> i64
fn FullScreenUtil__m_initOnRun_2__pOO__xCanvas_CommandListener (this p_fullScreenInterface p_commandListener)
    returning i64
    let this = (jI this)
    let p_fullScreenInterface = (jI p_fullScreenInterface)
    let p_commandListener = (jI p_commandListener)
    local l_fullScreenInterface : i64 = p_fullScreenInterface
    local l_commandListener : i64 = p_commandListener
    (jm_waitOnNotify_1__hI (deref l_fullScreenInterface) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_commandListener) != 0:i64)))
        (jm_init_1__hO__xCanvas this (deref l_fullScreenInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig FullScreenUtil__m_init_1__pO__xCanvas i64 i64 -> i64
fn FullScreenUtil__m_init_1__pO__xCanvas (this p_fullScreenInterface)
    returning i64
    let this = (jI this)
    let p_fullScreenInterface = (jI p_fullScreenInterface)
    local l_fullScreenInterface : i64 = p_fullScreenInterface
    local l_mainFeatureFactory : i64 = (MainFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_FULL_SCREEN (deref l_mainFeatureFactory))))
        (jm_setFullScreenMode_1__hZ (deref l_fullScreenInterface) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setFullScreenMode_1__hZ (deref l_fullScreenInterface) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig FullScreenUtil__m_isScreenChange_1__pZ i64 i64 -> i64
fn FullScreenUtil__m_isScreenChange_1__pZ (this p_isFullScreen)
    returning i64
    let this = (jI this)
    let p_isFullScreen = (jI p_isFullScreen)
    local l_isFullScreen : i64 = p_isFullScreen
    local l_mainFeatureFactory : i64 = (MainFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_isFeature_1__hU (deref l_features) (jgetf_FULL_SCREEN (deref l_mainFeatureFactory))) != (deref l_isFullScreen))))
        return 1:i64
    return 0:i64
# jsig FullScreenUtil__m_isScreenChangeCanvas_1__pO__xCanvas i64 i64 -> i64
fn FullScreenUtil__m_isScreenChangeCanvas_1__pO__xCanvas (this p_fullScreenInterface)
    returning i64
    let this = (jI this)
    let p_fullScreenInterface = (jI p_fullScreenInterface)
    local l_fullScreenInterface : i64 = p_fullScreenInterface
    return (jm_isScreenChange_1__hZ this (jm_isFullScreenMode_0 (deref l_fullScreenInterface)))

