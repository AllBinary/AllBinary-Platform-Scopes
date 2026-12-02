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
# jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.logo
# jclass LogoData extends Object
# jfield LogoData NAME IMAGEPATH IMAGEFILENAME IMAGE
global LogoData__sinit = 0:i64
global LogoData__sv_instance = 0:i64
# jsig LogoData__sget_instance -> i64
fn LogoData__sget_instance ()
    returning i64
    (LogoData__clinit)
    return (deref LogoData__sv_instance)
# jsig LogoData__sset_instance i64 -> i64
fn LogoData__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogoData__clinit)
    LogoData__sv_instance = v
    return v
# jsig LogoData__clinit -> i64
fn LogoData__clinit ()
    returning i64
    if ((deref LogoData__sinit) != 0:i64)
        return 0:i64
    LogoData__sinit = 1:i64
    (Object__clinit)
    LogoData__sv_instance = (LogoData__new_0)
    return 0:i64
# jsig LogoData__initFields i64 -> i64
fn LogoData__initFields (this)
    returning i64
    let this = (jI this)
    (LogoData__uset_NAME this (jr_str "LOGO_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoData__uset_IMAGEPATH this (jr_str "LOGO_IMAGE_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoData__uset_IMAGEFILENAME this (jr_str "LOGO_IMAGE_FILE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoData__uset_IMAGE this (jr_str "LOGO_IMAGE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogoData__s_getInstance_0 -> i64
fn LogoData__s_getInstance_0 ()
    returning i64
    (LogoData__clinit)
    return (LogoData__sget_instance)
# jsig LogoData__init_0 i64 -> i64
fn LogoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoData__initFields this)
    return 0:i64
# jsig LogoData__new_0 -> i64
fn LogoData__new_0 ()
    returning i64
    (LogoData__clinit)
    local this : i64 = (jnew (deref jcid_LogoData) (deref jsize_LogoData))
    (LogoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

