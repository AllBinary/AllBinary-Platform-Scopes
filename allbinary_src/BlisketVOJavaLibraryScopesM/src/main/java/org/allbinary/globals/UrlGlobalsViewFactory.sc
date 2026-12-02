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
# jpackage org.allbinary.globals
# jclass UrlGlobalsViewFactory extends Object
global UrlGlobalsViewFactory__sinit = 0:i64
# jsig UrlGlobalsViewFactory__clinit -> i64
fn UrlGlobalsViewFactory__clinit ()
    returning i64
    if ((deref UrlGlobalsViewFactory__sinit) != 0:i64)
        return 0:i64
    UrlGlobalsViewFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UrlGlobalsViewFactory__initFields i64 -> i64
fn UrlGlobalsViewFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UrlGlobalsViewFactory__init_0 i64 -> i64
fn UrlGlobalsViewFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UrlGlobalsViewFactory__initFields this)
    return 0:i64
# jsig UrlGlobalsViewFactory__new_0 -> i64
fn UrlGlobalsViewFactory__new_0 ()
    returning i64
    (UrlGlobalsViewFactory__clinit)
    local this : i64 = (jnew (deref jcid_UrlGlobalsViewFactory) (deref jsize_UrlGlobalsViewFactory))
    (UrlGlobalsViewFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UrlGlobalsViewFactory__s_getInstance_0 -> i64
fn UrlGlobalsViewFactory__s_getInstance_0 ()
    returning i64
    (UrlGlobalsViewFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (UrlGlobalsView__new_0)

