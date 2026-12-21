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
# jclass Sound extends Object implements SoundInterface Runnable
# jfield Sound resource player
global Sound__sinit = 0:i64
# jsig Sound__clinit -> i64
fn Sound__clinit ()
    returning i64
    if ((deref Sound__sinit) != 0:i64)
        return 0:i64
    Sound__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Sound__initFields i64 -> i64
fn Sound__initFields (this)
    returning i64
    let this = (jI this)
    (Sound__uset_player this (NoPlayer__sget_NO_PLAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Sound__init_1 i64 i64 -> i64
fn Sound__init_1 (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Sound__initFields this)
    (Sound__uset_resource this (deref l_resource))
    return 0:i64
# jsig Sound__new_1 i64 -> i64
fn Sound__new_1 (p_resource)
    returning i64
    let p_resource = (jI p_resource)
    (Sound__clinit)
    local this : i64 = (jnew (deref jcid_Sound) (deref jsize_Sound))
    (Sound__init_1 (deref this) p_resource)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Sound__m_getResource_0 i64 -> i64
fn Sound__m_getResource_0 (this)
    returning i64
    let this = (jI this)
    return (Sound__uget_resource this)
# jsig Sound__m_getPlayerP_0 i64 -> i64
fn Sound__m_getPlayerP_0 (this)
    returning i64
    let this = (jI this)
    return (Sound__uget_player this)
# jsig Sound__m_setPlayerP_1__pO__xPlayer i64 i64 -> i64
fn Sound__m_setPlayerP_1__pO__xPlayer (this p_player)
    returning i64
    let this = (jI this)
    let p_player = (jI p_player)
    local l_player : i64 = p_player
    (Sound__uset_player this (deref l_player))
    return 0:i64
# jsig Sound__m_init_0 i64 -> i64
fn Sound__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Sound__m_getDuration_0 i64 -> i64
fn Sound__m_getDuration_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig Sound__m_run_0 i64 -> i64
fn Sound__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_start_0 (Sound__uget_player this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_put_3__hSOS (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

