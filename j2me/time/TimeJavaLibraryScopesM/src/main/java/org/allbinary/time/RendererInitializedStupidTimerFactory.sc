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
# jpackage org.allbinary.time
# jclass RendererInitializedStupidTimerFactory extends Object
global RendererInitializedStupidTimerFactory__sinit = 0:i64
global RendererInitializedStupidTimerFactory__sv_instance = 0:i64
# jsig RendererInitializedStupidTimerFactory__sget_instance -> i64
fn RendererInitializedStupidTimerFactory__sget_instance ()
    returning i64
    (RendererInitializedStupidTimerFactory__clinit)
    return (deref RendererInitializedStupidTimerFactory__sv_instance)
# jsig RendererInitializedStupidTimerFactory__sset_instance i64 -> i64
fn RendererInitializedStupidTimerFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (RendererInitializedStupidTimerFactory__clinit)
    RendererInitializedStupidTimerFactory__sv_instance = v
    return v
# jsig RendererInitializedStupidTimerFactory__clinit -> i64
fn RendererInitializedStupidTimerFactory__clinit ()
    returning i64
    if ((deref RendererInitializedStupidTimerFactory__sinit) != 0:i64)
        return 0:i64
    RendererInitializedStupidTimerFactory__sinit = 1:i64
    (Object__clinit)
    RendererInitializedStupidTimerFactory__sv_instance = (StupidTimer__new_0)
    return 0:i64
# jsig RendererInitializedStupidTimerFactory__initFields i64 -> i64
fn RendererInitializedStupidTimerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RendererInitializedStupidTimerFactory__init_0 i64 -> i64
fn RendererInitializedStupidTimerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RendererInitializedStupidTimerFactory__initFields this)
# jsig RendererInitializedStupidTimerFactory__new_0 -> i64
fn RendererInitializedStupidTimerFactory__new_0 ()
    returning i64
    (RendererInitializedStupidTimerFactory__clinit)
    local this : i64 = (jnew (deref jcid_RendererInitializedStupidTimerFactory) (deref jsize_RendererInitializedStupidTimerFactory))
    (RendererInitializedStupidTimerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RendererInitializedStupidTimerFactory__s_getInstance_0 -> i64
fn RendererInitializedStupidTimerFactory__s_getInstance_0 ()
    returning i64
    (RendererInitializedStupidTimerFactory__clinit)
    return (RendererInitializedStupidTimerFactory__sget_instance)

