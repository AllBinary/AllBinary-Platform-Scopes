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
# jpackage org.allbinary.game.configuration
# jclass GameConfigurationTextInput extends Object
# jfield GameConfigurationTextInput label text
global GameConfigurationTextInput__sinit = 0:i64
global GameConfigurationTextInput__sv_hashtable = 0:i64
# jsig GameConfigurationTextInput__sget_hashtable -> i64
fn GameConfigurationTextInput__sget_hashtable ()
    returning i64
    (GameConfigurationTextInput__clinit)
    return (deref GameConfigurationTextInput__sv_hashtable)
# jsig GameConfigurationTextInput__sset_hashtable i64 -> i64
fn GameConfigurationTextInput__sset_hashtable (v)
    returning i64
    let v = (jI v)
    (GameConfigurationTextInput__clinit)
    GameConfigurationTextInput__sv_hashtable = v
    return v
global GameConfigurationTextInput__sv_SIMULATOR_IP = 0:i64
# jsig GameConfigurationTextInput__sget_SIMULATOR_IP -> i64
fn GameConfigurationTextInput__sget_SIMULATOR_IP ()
    returning i64
    (GameConfigurationTextInput__clinit)
    return (deref GameConfigurationTextInput__sv_SIMULATOR_IP)
# jsig GameConfigurationTextInput__sset_SIMULATOR_IP i64 -> i64
fn GameConfigurationTextInput__sset_SIMULATOR_IP (v)
    returning i64
    let v = (jI v)
    (GameConfigurationTextInput__clinit)
    GameConfigurationTextInput__sv_SIMULATOR_IP = v
    return v
global GameConfigurationTextInput__sv_SIMULATOR_PORT = 0:i64
# jsig GameConfigurationTextInput__sget_SIMULATOR_PORT -> i64
fn GameConfigurationTextInput__sget_SIMULATOR_PORT ()
    returning i64
    (GameConfigurationTextInput__clinit)
    return (deref GameConfigurationTextInput__sv_SIMULATOR_PORT)
# jsig GameConfigurationTextInput__sset_SIMULATOR_PORT i64 -> i64
fn GameConfigurationTextInput__sset_SIMULATOR_PORT (v)
    returning i64
    let v = (jI v)
    (GameConfigurationTextInput__clinit)
    GameConfigurationTextInput__sv_SIMULATOR_PORT = v
    return v
# jsig GameConfigurationTextInput__clinit -> i64
fn GameConfigurationTextInput__clinit ()
    returning i64
    if ((deref GameConfigurationTextInput__sinit) != 0:i64)
        return 0:i64
    GameConfigurationTextInput__sinit = 1:i64
    (Object__clinit)
    GameConfigurationTextInput__sv_hashtable = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    GameConfigurationTextInput__sv_SIMULATOR_IP = (GameConfigurationTextInput__new_2 (jr_str "IP: ") (jr_str "192.168.1.3"))
    GameConfigurationTextInput__sv_SIMULATOR_PORT = (GameConfigurationTextInput__new_2 (jr_str "Port: ") (jr_str "8010"))
    return 0:i64
# jsig GameConfigurationTextInput__initFields i64 -> i64
fn GameConfigurationTextInput__initFields (this)
    returning i64
    let this = (jI this)
    (GameConfigurationTextInput__uset_label this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationTextInput__uset_text this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationTextInput__init_2 i64 i64 i64 -> i64
fn GameConfigurationTextInput__init_2 (this p_label p_text)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_text = (jI p_text)
    local l_label : i64 = p_label
    local l_text : i64 = p_text
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationTextInput__initFields this)
    (jm_setText_1__hS this (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLabel_1__hS this (deref l_label))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hOO (GameConfigurationTextInput__sget_hashtable) (jm_getLabel_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationTextInput__new_2 i64 i64 -> i64
fn GameConfigurationTextInput__new_2 (p_label p_text)
    returning i64
    let p_label = (jI p_label)
    let p_text = (jI p_text)
    (GameConfigurationTextInput__clinit)
    local this : i64 = (jnew (deref jcid_GameConfigurationTextInput) (deref jsize_GameConfigurationTextInput))
    (GameConfigurationTextInput__init_2 (deref this) p_label p_text)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameConfigurationTextInput__s_update_1__pO i64 -> i64
fn GameConfigurationTextInput__s_update_1__pO (p_textField)
    returning i64
    let p_textField = (jI p_textField)
    (GameConfigurationTextInput__clinit)
    local l_textField : i64 = p_textField
    local l_anyType : i64 = (jm_getLabel_0 (deref l_textField))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfigurationTextInput : i64 = (jm_get_1__hO__xAny (GameConfigurationTextInput__sget_hashtable) (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (deref l_gameConfigurationTextInput) (jm_getString_0 (deref l_textField)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationTextInput__m_setText_1__pS i64 i64 -> i64
fn GameConfigurationTextInput__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    (GameConfigurationTextInput__uset_text this (deref l_text))
    return 0:i64
# jsig GameConfigurationTextInput__m_getText_0 i64 -> i64
fn GameConfigurationTextInput__m_getText_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfigurationTextInput__uget_text this)
# jsig GameConfigurationTextInput__m_setLabel_1__pS i64 i64 -> i64
fn GameConfigurationTextInput__m_setLabel_1__pS (this p_label)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    local l_label : i64 = p_label
    (GameConfigurationTextInput__uset_label this (deref l_label))
    return 0:i64
# jsig GameConfigurationTextInput__m_getLabel_0 i64 -> i64
fn GameConfigurationTextInput__m_getLabel_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfigurationTextInput__uget_label this)
# jsig GameConfigurationTextInput__s_getHashtable_0 -> i64
fn GameConfigurationTextInput__s_getHashtable_0 ()
    returning i64
    (GameConfigurationTextInput__clinit)
    return (GameConfigurationTextInput__sget_hashtable)

