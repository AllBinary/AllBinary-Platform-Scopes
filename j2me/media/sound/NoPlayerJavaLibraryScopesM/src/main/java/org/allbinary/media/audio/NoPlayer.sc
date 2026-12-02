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
# jpackage org.allbinary.media.audio
# jclass NoPlayer extends BasicPlayer
global NoPlayer__sinit = 0:i64
global NoPlayer__sv_NO_PLAYER = 0:i64
# jsig NoPlayer__sget_NO_PLAYER -> i64
fn NoPlayer__sget_NO_PLAYER ()
    returning i64
    (NoPlayer__clinit)
    return (deref NoPlayer__sv_NO_PLAYER)
# jsig NoPlayer__sset_NO_PLAYER i64 -> i64
fn NoPlayer__sset_NO_PLAYER (v)
    returning i64
    let v = (jI v)
    (NoPlayer__clinit)
    NoPlayer__sv_NO_PLAYER = v
    return v
# jsig NoPlayer__clinit -> i64
fn NoPlayer__clinit ()
    returning i64
    if ((deref NoPlayer__sinit) != 0:i64)
        return 0:i64
    NoPlayer__sinit = 1:i64
    (BasicPlayer__clinit)
    NoPlayer__sv_NO_PLAYER = (NoPlayer__new_0)
    return 0:i64
# jsig NoPlayer__initFields i64 -> i64
fn NoPlayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoPlayer__init_0 i64 -> i64
fn NoPlayer__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicPlayer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoPlayer__initFields this)
    return 0:i64
# jsig NoPlayer__new_0 -> i64
fn NoPlayer__new_0 ()
    returning i64
    (NoPlayer__clinit)
    local this : i64 = (jnew (deref jcid_NoPlayer) (deref jsize_NoPlayer))
    (NoPlayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoPlayer__m_close_0 i64 -> i64
fn NoPlayer__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoPlayer__m_getContentType_0 i64 -> i64
fn NoPlayer__m_getContentType_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_STRING (StringUtil__s_getInstance_0))
# jsig NoPlayer__m_getControl_1__pS i64 i64 -> i64
fn NoPlayer__m_getControl_1__pS (this p_controlType)
    returning i64
    let this = (jI this)
    let p_controlType = (jI p_controlType)
    local l_controlType : i64 = p_controlType
    return (NullControl__new_0)
# jsig NoPlayer__m_getControls_0 i64 -> i64
fn NoPlayer__m_getControls_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newArray 0:i64)

