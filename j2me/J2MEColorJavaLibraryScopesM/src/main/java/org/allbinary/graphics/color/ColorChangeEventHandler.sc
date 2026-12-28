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
# jpackage org.allbinary.graphics.color
# jclass ColorChangeEventHandler extends BasicEventHandler
global ColorChangeEventHandler__sinit = 0:i64
global ColorChangeEventHandler__sv_CLASS_LOCK_OBJECT = 0:i64
# jsig ColorChangeEventHandler__sget_CLASS_LOCK_OBJECT -> i64
fn ColorChangeEventHandler__sget_CLASS_LOCK_OBJECT ()
    returning i64
    (ColorChangeEventHandler__clinit)
    return (deref ColorChangeEventHandler__sv_CLASS_LOCK_OBJECT)
# jsig ColorChangeEventHandler__sset_CLASS_LOCK_OBJECT i64 -> i64
fn ColorChangeEventHandler__sset_CLASS_LOCK_OBJECT (v)
    returning i64
    let v = (jI v)
    (ColorChangeEventHandler__clinit)
    ColorChangeEventHandler__sv_CLASS_LOCK_OBJECT = v
    return v
global ColorChangeEventHandler__sv_eventHandler = 0:i64
# jsig ColorChangeEventHandler__sget_eventHandler -> i64
fn ColorChangeEventHandler__sget_eventHandler ()
    returning i64
    (ColorChangeEventHandler__clinit)
    return (deref ColorChangeEventHandler__sv_eventHandler)
# jsig ColorChangeEventHandler__sset_eventHandler i64 -> i64
fn ColorChangeEventHandler__sset_eventHandler (v)
    returning i64
    let v = (jI v)
    (ColorChangeEventHandler__clinit)
    ColorChangeEventHandler__sv_eventHandler = v
    return v
# jsig ColorChangeEventHandler__clinit -> i64
fn ColorChangeEventHandler__clinit ()
    returning i64
    if ((deref ColorChangeEventHandler__sinit) != 0:i64)
        return 0:i64
    ColorChangeEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    ColorChangeEventHandler__sv_CLASS_LOCK_OBJECT = (Object__new_0)
    ColorChangeEventHandler__sv_eventHandler = (ColorChangeEventHandler__new_0)
    return 0:i64
# jsig ColorChangeEventHandler__initFields i64 -> i64
fn ColorChangeEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorChangeEventHandler__init_0 i64 -> i64
fn ColorChangeEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorChangeEventHandler__initFields this)
    return 0:i64
# jsig ColorChangeEventHandler__new_0 -> i64
fn ColorChangeEventHandler__new_0 ()
    returning i64
    (ColorChangeEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_ColorChangeEventHandler) (deref jsize_ColorChangeEventHandler))
    (ColorChangeEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorChangeEventHandler__s_getInstance_0 -> i64
fn ColorChangeEventHandler__s_getInstance_0 ()
    returning i64
    (ColorChangeEventHandler__clinit)
    return (ColorChangeEventHandler__sget_eventHandler)

