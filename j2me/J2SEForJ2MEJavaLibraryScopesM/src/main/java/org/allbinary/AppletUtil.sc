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
# jpackage org.allbinary
# jclass AppletUtil extends Object
global AppletUtil__sinit = 0:i64
global AppletUtil__sv_applet = 0:i64
# jsig AppletUtil__sget_applet -> i64
fn AppletUtil__sget_applet ()
    returning i64
    (AppletUtil__clinit)
    return (deref AppletUtil__sv_applet)
# jsig AppletUtil__sset_applet i64 -> i64
fn AppletUtil__sset_applet (v)
    returning i64
    let v = (jI v)
    (AppletUtil__clinit)
    AppletUtil__sv_applet = v
    return v
# jsig AppletUtil__clinit -> i64
fn AppletUtil__clinit ()
    returning i64
    if ((deref AppletUtil__sinit) != 0:i64)
        return 0:i64
    AppletUtil__sinit = 1:i64
    (Object__clinit)
    AppletUtil__sv_applet = 0:i64
    return 0:i64
# jsig AppletUtil__initFields i64 -> i64
fn AppletUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AppletUtil__init_0 i64 -> i64
fn AppletUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AppletUtil__initFields this)
    return 0:i64
# jsig AppletUtil__new_0 -> i64
fn AppletUtil__new_0 ()
    returning i64
    (AppletUtil__clinit)
    local this : i64 = (jnew (deref jcid_AppletUtil) (deref jsize_AppletUtil))
    (AppletUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AppletUtil__s_setApplet_0 -> i64
fn AppletUtil__s_setApplet_0 ()
    returning i64
    (AppletUtil__clinit)
    (AppletUtil__sset_applet 1:i64)
    return 0:i64
# jsig AppletUtil__s_isAppletLoader_1__pO i64 -> i64
fn AppletUtil__s_isAppletLoader_1__pO (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (AppletUtil__clinit)
    local l_anyType : i64 = p_anyType
    return (AppletUtil__sget_applet)

