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
# jclass NotificationUtil extends Object
global NotificationUtil__sinit = 0:i64
global NotificationUtil__sv_SINGLETON = 0:i64
# jsig NotificationUtil__sget_SINGLETON -> i64
fn NotificationUtil__sget_SINGLETON ()
    returning i64
    (NotificationUtil__clinit)
    return (deref NotificationUtil__sv_SINGLETON)
# jsig NotificationUtil__sset_SINGLETON i64 -> i64
fn NotificationUtil__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NotificationUtil__clinit)
    NotificationUtil__sv_SINGLETON = v
    return v
# jsig NotificationUtil__clinit -> i64
fn NotificationUtil__clinit ()
    returning i64
    if ((deref NotificationUtil__sinit) != 0:i64)
        return 0:i64
    NotificationUtil__sinit = 1:i64
    (Object__clinit)
    NotificationUtil__sv_SINGLETON = (NotificationUtil__new_0)
    return 0:i64
# jsig NotificationUtil__initFields i64 -> i64
fn NotificationUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NotificationUtil__init_0 i64 -> i64
fn NotificationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NotificationUtil__initFields this)
# jsig NotificationUtil__new_0 -> i64
fn NotificationUtil__new_0 ()
    returning i64
    (NotificationUtil__clinit)
    local this : i64 = (jnew (deref jcid_NotificationUtil) (deref jsize_NotificationUtil))
    (NotificationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NotificationUtil__s_getInstance_0 -> i64
fn NotificationUtil__s_getInstance_0 ()
    returning i64
    (NotificationUtil__clinit)
    return (NotificationUtil__sget_SINGLETON)
# jsig NotificationUtil__m_notify_3__pOSS__xCommand_String_String i64 i64 i64 i64 -> i64
fn NotificationUtil__m_notify_3__pOSS__xCommand_String_String (this p_command p_resource p_message)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_resource = (jI p_resource)
    let p_message = (jI p_message)
    local l_command : i64 = p_command
    local l_resource : i64 = p_resource
    local l_message : i64 = p_message
    return 0:i64

