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
# jpackage org.allbinary.business.user.subscription
# jclass Subscription extends Object
global Subscription__sinit = 0:i64
# jsig Subscription__clinit -> i64
fn Subscription__clinit ()
    returning i64
    if ((deref Subscription__sinit) != 0:i64)
        return 0:i64
    Subscription__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Subscription__initFields i64 -> i64
fn Subscription__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Subscription__init_0 i64 -> i64
fn Subscription__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Subscription__initFields this)
    return 0:i64
# jsig Subscription__new_0 -> i64
fn Subscription__new_0 ()
    returning i64
    (Subscription__clinit)
    local this : i64 = (jnew (deref jcid_Subscription) (deref jsize_Subscription))
    (Subscription__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Subscription__m_isSubscribed_0 i64 -> i64
fn Subscription__m_isSubscribed_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64

