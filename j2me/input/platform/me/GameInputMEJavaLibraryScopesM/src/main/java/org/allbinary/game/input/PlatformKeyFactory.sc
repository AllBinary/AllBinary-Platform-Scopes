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
# jpackage org.allbinary.game.input
# jclass PlatformKeyFactory extends Object
global PlatformKeyFactory__sinit = 0:i64
global PlatformKeyFactory__sv_instance = 0:i64
# jsig PlatformKeyFactory__sget_instance -> i64
fn PlatformKeyFactory__sget_instance ()
    returning i64
    (PlatformKeyFactory__clinit)
    return (deref PlatformKeyFactory__sv_instance)
# jsig PlatformKeyFactory__sset_instance i64 -> i64
fn PlatformKeyFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PlatformKeyFactory__clinit)
    PlatformKeyFactory__sv_instance = v
    return v
# jsig PlatformKeyFactory__clinit -> i64
fn PlatformKeyFactory__clinit ()
    returning i64
    if ((deref PlatformKeyFactory__sinit) != 0:i64)
        return 0:i64
    PlatformKeyFactory__sinit = 1:i64
    (Object__clinit)
    PlatformKeyFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig PlatformKeyFactory__initFields i64 -> i64
fn PlatformKeyFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlatformKeyFactory__init_0 i64 -> i64
fn PlatformKeyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformKeyFactory__initFields this)
# jsig PlatformKeyFactory__new_0 -> i64
fn PlatformKeyFactory__new_0 ()
    returning i64
    (PlatformKeyFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlatformKeyFactory) (deref jsize_PlatformKeyFactory))
    (PlatformKeyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformKeyFactory__s_getInstance_0 -> i64
fn PlatformKeyFactory__s_getInstance_0 ()
    returning i64
    (PlatformKeyFactory__clinit)
    if (jt (jb ((PlatformKeyFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (PlatformKeyFactory__sset_instance (PlatformKeyFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (PlatformKeyFactory__sget_instance)
# jsig PlatformKeyFactory__m_getString_1__pI i64 i64 -> i64
fn PlatformKeyFactory__m_getString_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    return (J2MEGameKey__s_getString_1__hI (deref l_keyCode))
# jsig PlatformKeyFactory__m_isSubmission_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isSubmission_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isSubmission_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))
# jsig PlatformKeyFactory__m_isDelete_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isDelete_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isDelete_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))
# jsig PlatformKeyFactory__m_isBackSpace_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isBackSpace_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isBackSpace_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))
# jsig PlatformKeyFactory__m_isLeft_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isLeft_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isLeft_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))
# jsig PlatformKeyFactory__m_isRight_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isRight_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isRight_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))
# jsig PlatformKeyFactory__m_isUp_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isUp_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isUp_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))
# jsig PlatformKeyFactory__m_isDown_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isDown_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isDown_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))
# jsig PlatformKeyFactory__m_isEnter_1__pO__xInput i64 i64 -> i64
fn PlatformKeyFactory__m_isEnter_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_isEnter_1__hO__xInput (J2MEKeyFactory__s_getInstance_0) (deref l_input))

