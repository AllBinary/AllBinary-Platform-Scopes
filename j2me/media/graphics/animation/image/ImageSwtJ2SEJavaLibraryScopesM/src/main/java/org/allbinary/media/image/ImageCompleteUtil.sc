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
# jpackage org.allbinary.media.image
# jclass ImageCompleteUtil extends Object
global ImageCompleteUtil__sinit = 0:i64
global ImageCompleteUtil__sv_instance = 0:i64
# jsig ImageCompleteUtil__sget_instance -> i64
fn ImageCompleteUtil__sget_instance ()
    returning i64
    (ImageCompleteUtil__clinit)
    return (deref ImageCompleteUtil__sv_instance)
# jsig ImageCompleteUtil__sset_instance i64 -> i64
fn ImageCompleteUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageCompleteUtil__clinit)
    ImageCompleteUtil__sv_instance = v
    return v
# jsig ImageCompleteUtil__clinit -> i64
fn ImageCompleteUtil__clinit ()
    returning i64
    if ((deref ImageCompleteUtil__sinit) != 0:i64)
        return 0:i64
    ImageCompleteUtil__sinit = 1:i64
    (Object__clinit)
    ImageCompleteUtil__sv_instance = (ImageCompleteUtil__new_0)
    return 0:i64
# jsig ImageCompleteUtil__initFields i64 -> i64
fn ImageCompleteUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageCompleteUtil__init_0 i64 -> i64
fn ImageCompleteUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageCompleteUtil__initFields this)
# jsig ImageCompleteUtil__new_0 -> i64
fn ImageCompleteUtil__new_0 ()
    returning i64
    (ImageCompleteUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageCompleteUtil) (deref jsize_ImageCompleteUtil))
    (ImageCompleteUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCompleteUtil__s_getInstance_0 -> i64
fn ImageCompleteUtil__s_getInstance_0 ()
    returning i64
    (ImageCompleteUtil__clinit)
    return (ImageCompleteUtil__sget_instance)
# jsig ImageCompleteUtil__m_waitForImage_2__pOS__xImage_String i64 i64 i64 -> i64
fn ImageCompleteUtil__m_waitForImage_2__pOS__xImage_String (this p_image p_name)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_name = (jI p_name)
    local l_image : i64 = p_image
    local l_name : i64 = p_name
    return 0:i64

