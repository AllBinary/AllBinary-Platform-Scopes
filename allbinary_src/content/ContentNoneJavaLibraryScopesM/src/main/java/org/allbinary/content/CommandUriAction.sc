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
# jfield CommandUriAction logUtil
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
    return 0:i64
# jsig CommandUriAction__m_process_1__pO__xCommand i64 i64 -> i64
fn CommandUriAction__m_process_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    return 0:i64

