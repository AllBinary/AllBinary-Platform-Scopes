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
# jpackage org.allbinary.graphics
# jclass ScreenCaptureFactory extends Object
global ScreenCaptureFactory__sinit = 0:i64
global ScreenCaptureFactory__sv_instance = 0:i64
# jsig ScreenCaptureFactory__sget_instance -> i64
fn ScreenCaptureFactory__sget_instance ()
    returning i64
    (ScreenCaptureFactory__clinit)
    return (deref ScreenCaptureFactory__sv_instance)
# jsig ScreenCaptureFactory__sset_instance i64 -> i64
fn ScreenCaptureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScreenCaptureFactory__clinit)
    ScreenCaptureFactory__sv_instance = v
    return v
# jsig ScreenCaptureFactory__clinit -> i64
fn ScreenCaptureFactory__clinit ()
    returning i64
    if ((deref ScreenCaptureFactory__sinit) != 0:i64)
        return 0:i64
    ScreenCaptureFactory__sinit = 1:i64
    (Object__clinit)
    ScreenCaptureFactory__sv_instance = (ScreenCaptureNoneFactory__s_getInstance_0)
    return 0:i64
# jsig ScreenCaptureFactory__initFields i64 -> i64
fn ScreenCaptureFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScreenCaptureFactory__init_0 i64 -> i64
fn ScreenCaptureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScreenCaptureFactory__initFields this)
# jsig ScreenCaptureFactory__new_0 -> i64
fn ScreenCaptureFactory__new_0 ()
    returning i64
    (ScreenCaptureFactory__clinit)
    local this : i64 = (jnew (deref jcid_ScreenCaptureFactory) (deref jsize_ScreenCaptureFactory))
    (ScreenCaptureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenCaptureFactory__s_getInstance_0 -> i64
fn ScreenCaptureFactory__s_getInstance_0 ()
    returning i64
    (ScreenCaptureFactory__clinit)
    return (ScreenCaptureFactory__sget_instance)

