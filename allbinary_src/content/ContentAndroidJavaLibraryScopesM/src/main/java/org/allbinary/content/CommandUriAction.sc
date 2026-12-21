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
# jpackage org.allbinary.content
# jclass CommandUriAction extends Object
# jfield CommandUriAction logUtil hashtable
global CommandUriAction__sinit = 0:i64
global CommandUriAction__sv_instance = 0:i64
# jsig CommandUriAction__sget_instance -> i64
fn CommandUriAction__sget_instance ()
    returning i64
    (CommandUriAction__clinit)
    return (deref CommandUriAction__sv_instance)
# jsig CommandUriAction__sset_instance i64 -> i64
fn CommandUriAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommandUriAction__clinit)
    CommandUriAction__sv_instance = v
    return v
# jsig CommandUriAction__clinit -> i64
fn CommandUriAction__clinit ()
    returning i64
    if ((deref CommandUriAction__sinit) != 0:i64)
        return 0:i64
    CommandUriAction__sinit = 1:i64
    (Object__clinit)
    CommandUriAction__sv_instance = (CommandUriAction__new_0)
    return 0:i64
# jsig CommandUriAction__initFields i64 -> i64
fn CommandUriAction__initFields (this)
    returning i64
    let this = (jI this)
    (CommandUriAction__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandUriAction__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandUriAction__init_0 i64 -> i64
fn CommandUriAction__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommandUriAction__initFields this)
# jsig CommandUriAction__new_0 -> i64
fn CommandUriAction__new_0 ()
    returning i64
    (CommandUriAction__clinit)
    local this : i64 = (jnew (deref jcid_CommandUriAction) (deref jsize_CommandUriAction))
    (CommandUriAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandUriAction__s_getInstance_0 -> i64
fn CommandUriAction__s_getInstance_0 ()
    returning i64
    (CommandUriAction__clinit)
    return (CommandUriAction__sget_instance)
# jsig CommandUriAction__m_add_2__pOS__xCommand_String i64 i64 i64 -> i64
fn CommandUriAction__m_add_2__pOS__xCommand_String (this p_command p_url)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_url = (jI p_url)
    local l_command : i64 = p_command
    local l_url : i64 = p_url
    (jm_put_2__hOS__xCommand_String (CommandUriAction__uget_hashtable this) (deref l_command) (deref l_url))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandUriAction__m_process_1__pO__xCommand i64 i64 -> i64
fn CommandUriAction__m_process_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    loop ()
        local l_intent : i64 = (jm_getIntent_1__hO__xCommand this (deref l_command))
        if ((deref jexc) != 0:i64)
            break;
        (jm_startActivity_1__hO__xIntent (jm_getContext_0 (ResourceUtil__s_getInstance_0)) (deref l_intent))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (CommandUriAction__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_PROCESS (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandUriAction__m_getIntent_1__pO__xCommand i64 i64 -> i64
fn CommandUriAction__m_getIntent_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    local l_url : i64 = (jm_get_1__hO__xCommand (CommandUriAction__uget_hashtable this) (deref l_command))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_uri : i64 = (Uri__s_parse_1__hS (deref l_url))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_intent : i64 = (Intent__new_2 (Intent__sget_ACTION_VIEW) (deref l_uri))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_intent)

