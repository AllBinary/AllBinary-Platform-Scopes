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
# jclass NotificationBuilderAPI23 extends NotificationBuilder
global NotificationBuilderAPI23__sinit = 0:i64
# jsig NotificationBuilderAPI23__clinit -> i64
fn NotificationBuilderAPI23__clinit ()
    returning i64
    if ((deref NotificationBuilderAPI23__sinit) != 0:i64)
        return 0:i64
    NotificationBuilderAPI23__sinit = 1:i64
    (NotificationBuilder__clinit)
    return 0:i64
# jsig NotificationBuilderAPI23__initFields i64 -> i64
fn NotificationBuilderAPI23__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NotificationBuilderAPI23__init_0 i64 -> i64
fn NotificationBuilderAPI23__init_0 (this)
    returning i64
    let this = (jI this)
    (NotificationBuilder__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NotificationBuilderAPI23__initFields this)
# jsig NotificationBuilderAPI23__new_0 -> i64
fn NotificationBuilderAPI23__new_0 ()
    returning i64
    (NotificationBuilderAPI23__clinit)
    local this : i64 = (jnew (deref jcid_NotificationBuilderAPI23) (deref jsize_NotificationBuilderAPI23))
    (NotificationBuilderAPI23__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NotificationBuilderAPI23__m_build_5__pOOSOO__xContext_Command_String_Integer_PendingIntent i64 i64 i64 i64 i64 i64 -> i64
fn NotificationBuilderAPI23__m_build_5__pOOSOO__xContext_Command_String_Integer_PendingIntent (this p_context p_command p_message p_integer p_pendingIntent)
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
    local l_notification : i64 = (jm_build_0 (jm_setContentIntent_1__hO__xPendingIntent (jm_setContentText_1__hS (jm_setContentTitle_1__hS (jm_setWhen_1__hL (jm_setTicker_1__hS (jm_setSmallIcon_1__hI (Builder__new_1 (deref l_context)) (jm_intValue_0 (deref l_integer))) (deref l_message)) (System__s_currentTimeMillis_0)) (jm_getLabel_0 (deref l_command))) (deref l_message)) (deref l_pendingIntent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_notification)

