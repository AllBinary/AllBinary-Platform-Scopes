#
# * 
# * To change this license header, choose License Headers in Project Properties. 
# * To change this template file, choose Tools | Templates 
# * and open the template in the editor.  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.multiplayer.layer
# jclass RemoteInfo extends Object
global RemoteInfo__sinit = 0:i64
global RemoteInfo__sv_NEW_PLAYER_ID = 0:i64
# jsig RemoteInfo__sget_NEW_PLAYER_ID -> i64
fn RemoteInfo__sget_NEW_PLAYER_ID ()
    returning i64
    (RemoteInfo__clinit)
    return (deref RemoteInfo__sv_NEW_PLAYER_ID)
# jsig RemoteInfo__sset_NEW_PLAYER_ID i64 -> i64
fn RemoteInfo__sset_NEW_PLAYER_ID (v)
    returning i64
    let v = (jI v)
    (RemoteInfo__clinit)
    RemoteInfo__sv_NEW_PLAYER_ID = v
    return v
global RemoteInfo__sv_REMOTE_INFO = 0:i64
# jsig RemoteInfo__sget_REMOTE_INFO -> i64
fn RemoteInfo__sget_REMOTE_INFO ()
    returning i64
    (RemoteInfo__clinit)
    return (deref RemoteInfo__sv_REMOTE_INFO)
# jsig RemoteInfo__sset_REMOTE_INFO i64 -> i64
fn RemoteInfo__sset_REMOTE_INFO (v)
    returning i64
    let v = (jI v)
    (RemoteInfo__clinit)
    RemoteInfo__sv_REMOTE_INFO = v
    return v
# jsig RemoteInfo__clinit -> i64
fn RemoteInfo__clinit ()
    returning i64
    if ((deref RemoteInfo__sinit) != 0:i64)
        return 0:i64
    RemoteInfo__sinit = 1:i64
    (Object__clinit)
    RemoteInfo__sv_NEW_PLAYER_ID = 0:i64
    RemoteInfo__sv_REMOTE_INFO = (RemoteInfo__new_4 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) -1:i64 -1:i64 (RemoteInfo__sget_NEW_PLAYER_ID))
    return 0:i64
# jsig RemoteInfo__initFields i64 -> i64
fn RemoteInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RemoteInfo__init_4 i64 i64 i64 i64 i64 -> i64
fn RemoteInfo__init_4 (this p_username p_actorSessionId p_playerInputId p_id)
    returning i64
    let this = (jI this)
    let p_username = (jI p_username)
    let p_actorSessionId = (jI p_actorSessionId)
    let p_playerInputId = (jI p_playerInputId)
    let p_id = (jI p_id)
    local l_username : i64 = p_username
    local l_actorSessionId : i64 = p_actorSessionId
    local l_playerInputId : i64 = p_playerInputId
    local l_id : i64 = p_id
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteInfo__initFields this)
    return 0:i64
# jsig RemoteInfo__new_4 i64 i64 i64 i64 -> i64
fn RemoteInfo__new_4 (p_username p_actorSessionId p_playerInputId p_id)
    returning i64
    let p_username = (jI p_username)
    let p_actorSessionId = (jI p_actorSessionId)
    let p_playerInputId = (jI p_playerInputId)
    let p_id = (jI p_id)
    (RemoteInfo__clinit)
    local this : i64 = (jnew (deref jcid_RemoteInfo) (deref jsize_RemoteInfo))
    (RemoteInfo__init_4 (deref this) p_username p_actorSessionId p_playerInputId p_id)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

