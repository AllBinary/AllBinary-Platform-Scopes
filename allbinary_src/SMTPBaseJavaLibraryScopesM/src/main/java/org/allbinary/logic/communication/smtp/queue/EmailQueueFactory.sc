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
# jpackage org.allbinary.logic.communication.smtp.queue
# jclass EmailQueueFactory extends Object
global EmailQueueFactory__sinit = 0:i64
global EmailQueueFactory__sv_emailQueueInterface = 0:i64
# jsig EmailQueueFactory__sget_emailQueueInterface -> i64
fn EmailQueueFactory__sget_emailQueueInterface ()
    returning i64
    (EmailQueueFactory__clinit)
    return (deref EmailQueueFactory__sv_emailQueueInterface)
# jsig EmailQueueFactory__sset_emailQueueInterface i64 -> i64
fn EmailQueueFactory__sset_emailQueueInterface (v)
    returning i64
    let v = (jI v)
    (EmailQueueFactory__clinit)
    EmailQueueFactory__sv_emailQueueInterface = v
    return v
# jsig EmailQueueFactory__clinit -> i64
fn EmailQueueFactory__clinit ()
    returning i64
    if ((deref EmailQueueFactory__sinit) != 0:i64)
        return 0:i64
    EmailQueueFactory__sinit = 1:i64
    (Object__clinit)
    EmailQueueFactory__sv_emailQueueInterface = (BasicEmailQueue__s_getInstance_0)
    return 0:i64
# jsig EmailQueueFactory__initFields i64 -> i64
fn EmailQueueFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EmailQueueFactory__init_0 i64 -> i64
fn EmailQueueFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailQueueFactory__initFields this)
    return 0:i64
# jsig EmailQueueFactory__new_0 -> i64
fn EmailQueueFactory__new_0 ()
    returning i64
    (EmailQueueFactory__clinit)
    local this : i64 = (jnew (deref jcid_EmailQueueFactory) (deref jsize_EmailQueueFactory))
    (EmailQueueFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailQueueFactory__s_getInstance_0 -> i64
fn EmailQueueFactory__s_getInstance_0 ()
    returning i64
    (EmailQueueFactory__clinit)
    return (EmailQueueFactory__sget_emailQueueInterface)

