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
# jclass ThrustAIVisitorFactory extends Object
global ThrustAIVisitorFactory__sinit = 0:i64
global ThrustAIVisitorFactory__sv_instance = 0:i64
# jsig ThrustAIVisitorFactory__sget_instance -> i64
fn ThrustAIVisitorFactory__sget_instance ()
    returning i64
    (ThrustAIVisitorFactory__clinit)
    return (deref ThrustAIVisitorFactory__sv_instance)
# jsig ThrustAIVisitorFactory__sset_instance i64 -> i64
fn ThrustAIVisitorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThrustAIVisitorFactory__clinit)
    ThrustAIVisitorFactory__sv_instance = v
    return v
# jsig ThrustAIVisitorFactory__clinit -> i64
fn ThrustAIVisitorFactory__clinit ()
    returning i64
    if ((deref ThrustAIVisitorFactory__sinit) != 0:i64)
        return 0:i64
    ThrustAIVisitorFactory__sinit = 1:i64
    (Object__clinit)
    ThrustAIVisitorFactory__sv_instance = (ThrustAIVisitor__new_0)
    return 0:i64
# jsig ThrustAIVisitorFactory__initFields i64 -> i64
fn ThrustAIVisitorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThrustAIVisitorFactory__init_0 i64 -> i64
fn ThrustAIVisitorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThrustAIVisitorFactory__initFields this)
# jsig ThrustAIVisitorFactory__new_0 -> i64
fn ThrustAIVisitorFactory__new_0 ()
    returning i64
    (ThrustAIVisitorFactory__clinit)
    local this : i64 = (jnew (deref jcid_ThrustAIVisitorFactory) (deref jsize_ThrustAIVisitorFactory))
    (ThrustAIVisitorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThrustAIVisitorFactory__s_getInstance_0 -> i64
fn ThrustAIVisitorFactory__s_getInstance_0 ()
    returning i64
    (ThrustAIVisitorFactory__clinit)
    return (ThrustAIVisitorFactory__sget_instance)

