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
# jclass MESSAGES extends Object
global MESSAGES__sinit = 0:i64
global MESSAGES__sv_CONTACTADMIN = 0:i64
# jsig MESSAGES__sget_CONTACTADMIN -> i64
fn MESSAGES__sget_CONTACTADMIN ()
    returning i64
    (MESSAGES__clinit)
    return (deref MESSAGES__sv_CONTACTADMIN)
# jsig MESSAGES__sset_CONTACTADMIN i64 -> i64
fn MESSAGES__sset_CONTACTADMIN (v)
    returning i64
    let v = (jI v)
    (MESSAGES__clinit)
    MESSAGES__sv_CONTACTADMIN = v
    return v
# jsig MESSAGES__clinit -> i64
fn MESSAGES__clinit ()
    returning i64
    if ((deref MESSAGES__sinit) != 0:i64)
        return 0:i64
    MESSAGES__sinit = 1:i64
    (Object__clinit)
    MESSAGES__sv_CONTACTADMIN = (jr_str "Please contact the administrator.")
    return 0:i64
# jsig MESSAGES__initFields i64 -> i64
fn MESSAGES__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MESSAGES__init_0 i64 -> i64
fn MESSAGES__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MESSAGES__initFields this)
    return 0:i64
# jsig MESSAGES__new_0 -> i64
fn MESSAGES__new_0 ()
    returning i64
    (MESSAGES__clinit)
    local this : i64 = (jnew (deref jcid_MESSAGES) (deref jsize_MESSAGES))
    (MESSAGES__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

