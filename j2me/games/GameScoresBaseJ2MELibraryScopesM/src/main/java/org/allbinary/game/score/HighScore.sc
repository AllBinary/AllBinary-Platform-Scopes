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
# jpackage org.allbinary.game.score
# jclass HighScore extends Object
# jfield HighScore id name gameInfo score scoreString
global HighScore__sinit = 0:i64
# jsig HighScore__clinit -> i64
fn HighScore__clinit ()
    returning i64
    if ((deref HighScore__sinit) != 0:i64)
        return 0:i64
    HighScore__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HighScore__initFields i64 -> i64
fn HighScore__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HighScore__init_4 i64 i64 i64 i64 i64 -> i64
fn HighScore__init_4 (this p_id p_name p_gameInfo p_score)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_gameInfo = (jI p_gameInfo)
    let p_score = (jI p_score)
    local l_id : i64 = p_id
    local l_name : i64 = p_name
    local l_gameInfo : i64 = p_gameInfo
    local l_score : i64 = p_score
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScore__initFields this)
    (HighScore__uset_id this (deref l_id))
    (HighScore__uset_name this (deref l_name))
    (HighScore__uset_gameInfo this (deref l_gameInfo))
    (HighScore__uset_score this (deref l_score))
    (HighScore__uset_scoreString this (jr_strOfLong (HighScore__uget_score this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScore__new_4 i64 i64 i64 i64 -> i64
fn HighScore__new_4 (p_id p_name p_gameInfo p_score)
    returning i64
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_gameInfo = (jI p_gameInfo)
    let p_score = (jI p_score)
    (HighScore__clinit)
    local this : i64 = (jnew (deref jcid_HighScore) (deref jsize_HighScore))
    (HighScore__init_4 (deref this) p_id p_name p_gameInfo p_score)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScore__m_getId_0 i64 -> i64
fn HighScore__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (HighScore__uget_id this)
# jsig HighScore__m_getName_0 i64 -> i64
fn HighScore__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (HighScore__uget_name this)
# jsig HighScore__m_getScore_0 i64 -> i64
fn HighScore__m_getScore_0 (this)
    returning i64
    let this = (jI this)
    return (HighScore__uget_score this)
# jsig HighScore__m_getAsBytes_0 i64 -> i64
fn HighScore__m_getAsBytes_0 (this)
    returning i64
    let this = (jI this)
    local l_byteArrayOutputStream : i64 = (ByteArrayOutputStream__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_outputStream : i64 = (DataOutputStream__new_1 (deref l_byteArrayOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_writeUTF_1__hS (deref l_outputStream) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_writeLong_1__hL (deref l_outputStream) (jm_getScore_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toByteArray_0 (deref l_byteArrayOutputStream))
# jsig HighScore__m_getGameInfo_0 i64 -> i64
fn HighScore__m_getGameInfo_0 (this)
    returning i64
    let this = (jI this)
    return (HighScore__uget_gameInfo this)
# jsig HighScore__m_getScoreString_0 i64 -> i64
fn HighScore__m_getScoreString_0 (this)
    returning i64
    let this = (jI this)
    return (HighScore__uget_scoreString this)
# jsig HighScore__m_setName_1__pS i64 i64 -> i64
fn HighScore__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (HighScore__uset_name this (deref l_name))
    return 0:i64
# jsig HighScore__m_toString_0 i64 -> i64
fn HighScore__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (HighScore__uget_name this)) (jgetf_COLON (deref l_commonSeps))) (HighScore__uget_score this)) (jgetf_FORWARD_SLASH (deref l_commonSeps))) (HighScore__uget_scoreString this)))

