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
# jpackage org.allbinary.logic.java.number
# jclass LongData extends Object
global LongData__sinit = 0:i64
global LongData__sv_MAX_LONG_LENGTH = 0:i64
# jsig LongData__sget_MAX_LONG_LENGTH -> i64
fn LongData__sget_MAX_LONG_LENGTH ()
    returning i64
    (LongData__clinit)
    return (deref LongData__sv_MAX_LONG_LENGTH)
# jsig LongData__sset_MAX_LONG_LENGTH i64 -> i64
fn LongData__sset_MAX_LONG_LENGTH (v)
    returning i64
    let v = (jI v)
    (LongData__clinit)
    LongData__sv_MAX_LONG_LENGTH = v
    return v
# jsig LongData__clinit -> i64
fn LongData__clinit ()
    returning i64
    if ((deref LongData__sinit) != 0:i64)
        return 0:i64
    LongData__sinit = 1:i64
    (Object__clinit)
    LongData__sv_MAX_LONG_LENGTH = (jm_length_0 (jm_toString_0 (Long__new_1 (Long__sget_MAX_VALUE))))
    return 0:i64
# jsig LongData__initFields i64 -> i64
fn LongData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LongData__init_0 i64 -> i64
fn LongData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LongData__initFields this)
    return 0:i64
# jsig LongData__new_0 -> i64
fn LongData__new_0 ()
    returning i64
    (LongData__clinit)
    local this : i64 = (jnew (deref jcid_LongData) (deref jsize_LongData))
    (LongData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

