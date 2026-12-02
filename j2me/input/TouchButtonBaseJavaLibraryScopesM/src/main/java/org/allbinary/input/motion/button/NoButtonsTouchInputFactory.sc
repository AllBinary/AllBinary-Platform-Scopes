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
# jpackage org.allbinary.input.motion.button
# jclass NoButtonsTouchInputFactory extends Object
global NoButtonsTouchInputFactory__sinit = 0:i64
global NoButtonsTouchInputFactory__sv_instance = 0:i64
# jsig NoButtonsTouchInputFactory__sget_instance -> i64
fn NoButtonsTouchInputFactory__sget_instance ()
    returning i64
    (NoButtonsTouchInputFactory__clinit)
    return (deref NoButtonsTouchInputFactory__sv_instance)
# jsig NoButtonsTouchInputFactory__sset_instance i64 -> i64
fn NoButtonsTouchInputFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoButtonsTouchInputFactory__clinit)
    NoButtonsTouchInputFactory__sv_instance = v
    return v
# jsig NoButtonsTouchInputFactory__clinit -> i64
fn NoButtonsTouchInputFactory__clinit ()
    returning i64
    if ((deref NoButtonsTouchInputFactory__sinit) != 0:i64)
        return 0:i64
    NoButtonsTouchInputFactory__sinit = 1:i64
    (Object__clinit)
    NoButtonsTouchInputFactory__sv_instance = (BaseTouchInput__new_0)
    return 0:i64
# jsig NoButtonsTouchInputFactory__initFields i64 -> i64
fn NoButtonsTouchInputFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoButtonsTouchInputFactory__init_0 i64 -> i64
fn NoButtonsTouchInputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoButtonsTouchInputFactory__initFields this)
# jsig NoButtonsTouchInputFactory__new_0 -> i64
fn NoButtonsTouchInputFactory__new_0 ()
    returning i64
    (NoButtonsTouchInputFactory__clinit)
    local this : i64 = (jnew (deref jcid_NoButtonsTouchInputFactory) (deref jsize_NoButtonsTouchInputFactory))
    (NoButtonsTouchInputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoButtonsTouchInputFactory__s_getInstance_0 -> i64
fn NoButtonsTouchInputFactory__s_getInstance_0 ()
    returning i64
    (NoButtonsTouchInputFactory__clinit)
    return (NoButtonsTouchInputFactory__sget_instance)

