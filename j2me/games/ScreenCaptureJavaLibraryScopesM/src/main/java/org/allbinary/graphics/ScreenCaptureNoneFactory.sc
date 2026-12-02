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
# jclass ScreenCaptureNoneFactory extends Object
global ScreenCaptureNoneFactory__sinit = 0:i64
global ScreenCaptureNoneFactory__sv_instance = 0:i64
# jsig ScreenCaptureNoneFactory__sget_instance -> i64
fn ScreenCaptureNoneFactory__sget_instance ()
    returning i64
    (ScreenCaptureNoneFactory__clinit)
    return (deref ScreenCaptureNoneFactory__sv_instance)
# jsig ScreenCaptureNoneFactory__sset_instance i64 -> i64
fn ScreenCaptureNoneFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScreenCaptureNoneFactory__clinit)
    ScreenCaptureNoneFactory__sv_instance = v
    return v
# jsig ScreenCaptureNoneFactory__clinit -> i64
fn ScreenCaptureNoneFactory__clinit ()
    returning i64
    if ((deref ScreenCaptureNoneFactory__sinit) != 0:i64)
        return 0:i64
    ScreenCaptureNoneFactory__sinit = 1:i64
    (Object__clinit)
    ScreenCaptureNoneFactory__sv_instance = (ScreenCapture__new_0)
    return 0:i64
# jsig ScreenCaptureNoneFactory__initFields i64 -> i64
fn ScreenCaptureNoneFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScreenCaptureNoneFactory__init_0 i64 -> i64
fn ScreenCaptureNoneFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScreenCaptureNoneFactory__initFields this)
# jsig ScreenCaptureNoneFactory__new_0 -> i64
fn ScreenCaptureNoneFactory__new_0 ()
    returning i64
    (ScreenCaptureNoneFactory__clinit)
    local this : i64 = (jnew (deref jcid_ScreenCaptureNoneFactory) (deref jsize_ScreenCaptureNoneFactory))
    (ScreenCaptureNoneFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenCaptureNoneFactory__s_getInstance_0 -> i64
fn ScreenCaptureNoneFactory__s_getInstance_0 ()
    returning i64
    (ScreenCaptureNoneFactory__clinit)
    return (ScreenCaptureNoneFactory__sget_instance)

