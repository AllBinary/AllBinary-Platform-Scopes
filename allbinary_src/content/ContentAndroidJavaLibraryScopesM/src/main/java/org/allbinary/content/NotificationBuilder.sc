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
# jclass NotificationBuilder extends Object
global NotificationBuilder__sinit = 0:i64
global NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER = 0:i64
# jsig NotificationBuilder__sget_NULL_NOTIFICATION_BUILDER -> i64
fn NotificationBuilder__sget_NULL_NOTIFICATION_BUILDER ()
    returning i64
    (NotificationBuilder__clinit)
    return (deref NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER)
# jsig NotificationBuilder__sset_NULL_NOTIFICATION_BUILDER i64 -> i64
fn NotificationBuilder__sset_NULL_NOTIFICATION_BUILDER (v)
    returning i64
    let v = (jI v)
    (NotificationBuilder__clinit)
    NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER = v
    return v
# jsig NotificationBuilder__clinit -> i64
fn NotificationBuilder__clinit ()
    returning i64
    if ((deref NotificationBuilder__sinit) != 0:i64)
        return 0:i64
    NotificationBuilder__sinit = 1:i64
    (Object__clinit)
    NotificationBuilder__sv_NULL_NOTIFICATION_BUILDER = (NotificationBuilder__new_0)
    return 0:i64
# jsig NotificationBuilder__initFields i64 -> i64
fn NotificationBuilder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NotificationBuilder__init_0 i64 -> i64
fn NotificationBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NotificationBuilder__initFields this)
# jsig NotificationBuilder__new_0 -> i64
fn NotificationBuilder__new_0 ()
    returning i64
    (NotificationBuilder__clinit)
    local this : i64 = (jnew (deref jcid_NotificationBuilder) (deref jsize_NotificationBuilder))
    (NotificationBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NotificationBuilder__m_build_5__pOOSOO__xContext_Command_String_Integer_PendingIntent i64 i64 i64 i64 i64 i64 -> i64
fn NotificationBuilder__m_build_5__pOOSOO__xContext_Command_String_Integer_PendingIntent (this p_context p_command p_message p_integer p_pendingIntent)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    let p_command = (jI p_command)
    let p_message = (jI p_message)
    let p_integer = (jI p_integer)
    let p_pendingIntent = (jI p_pendingIntent)
    local l_context : i64 = p_context
    local l_command : i64 = p_command
    local l_message : i64 = p_message
    local l_integer : i64 = p_integer
    local l_pendingIntent : i64 = p_pendingIntent
    return (NullParcelable__sget_NULL_PARCELABLE)

