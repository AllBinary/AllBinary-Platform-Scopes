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
# jclass J2MEUtil extends Object
global J2MEUtil__sinit = 0:i64
# jsig J2MEUtil__clinit -> i64
fn J2MEUtil__clinit ()
    returning i64
    if ((deref J2MEUtil__sinit) != 0:i64)
        return 0:i64
    J2MEUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig J2MEUtil__initFields i64 -> i64
fn J2MEUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig J2MEUtil__init_0 i64 -> i64
fn J2MEUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (J2MEUtil__initFields this)
    return 0:i64
# jsig J2MEUtil__new_0 -> i64
fn J2MEUtil__new_0 ()
    returning i64
    (J2MEUtil__clinit)
    local this : i64 = (jnew (deref jcid_J2MEUtil) (deref jsize_J2MEUtil))
    (J2MEUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig J2MEUtil__s_isJ2ME_0 -> i64
fn J2MEUtil__s_isJ2ME_0 ()
    returning i64
    (J2MEUtil__clinit)
    return 1:i64
# jsig J2MEUtil__s_isJ2SE_0 -> i64
fn J2MEUtil__s_isJ2SE_0 ()
    returning i64
    (J2MEUtil__clinit)
    return 0:i64
# jsig J2MEUtil__s_isHTML_0 -> i64
fn J2MEUtil__s_isHTML_0 ()
    returning i64
    (J2MEUtil__clinit)
    return 0:i64

