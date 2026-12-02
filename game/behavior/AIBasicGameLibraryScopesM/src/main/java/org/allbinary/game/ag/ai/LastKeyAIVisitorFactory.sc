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
# jpackage org.allbinary.game.ag.ai
# jclass LastKeyAIVisitorFactory extends Object
global LastKeyAIVisitorFactory__sinit = 0:i64
global LastKeyAIVisitorFactory__sv_instance = 0:i64
# jsig LastKeyAIVisitorFactory__sget_instance -> i64
fn LastKeyAIVisitorFactory__sget_instance ()
    returning i64
    (LastKeyAIVisitorFactory__clinit)
    return (deref LastKeyAIVisitorFactory__sv_instance)
# jsig LastKeyAIVisitorFactory__sset_instance i64 -> i64
fn LastKeyAIVisitorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LastKeyAIVisitorFactory__clinit)
    LastKeyAIVisitorFactory__sv_instance = v
    return v
# jsig LastKeyAIVisitorFactory__clinit -> i64
fn LastKeyAIVisitorFactory__clinit ()
    returning i64
    if ((deref LastKeyAIVisitorFactory__sinit) != 0:i64)
        return 0:i64
    LastKeyAIVisitorFactory__sinit = 1:i64
    (Object__clinit)
    LastKeyAIVisitorFactory__sv_instance = (LastKeyAIVisitor__new_0)
    return 0:i64
# jsig LastKeyAIVisitorFactory__initFields i64 -> i64
fn LastKeyAIVisitorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LastKeyAIVisitorFactory__init_0 i64 -> i64
fn LastKeyAIVisitorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LastKeyAIVisitorFactory__initFields this)
# jsig LastKeyAIVisitorFactory__new_0 -> i64
fn LastKeyAIVisitorFactory__new_0 ()
    returning i64
    (LastKeyAIVisitorFactory__clinit)
    local this : i64 = (jnew (deref jcid_LastKeyAIVisitorFactory) (deref jsize_LastKeyAIVisitorFactory))
    (LastKeyAIVisitorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LastKeyAIVisitorFactory__s_getInstance_0 -> i64
fn LastKeyAIVisitorFactory__s_getInstance_0 ()
    returning i64
    (LastKeyAIVisitorFactory__clinit)
    return (LastKeyAIVisitorFactory__sget_instance)

