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
# jpackage org.allbinary.logic.io
# jclass AbFileLocalInputStream extends AbFileInputStream
global AbFileLocalInputStream__sinit = 0:i64
# jsig AbFileLocalInputStream__clinit -> i64
fn AbFileLocalInputStream__clinit ()
    returning i64
    if ((deref AbFileLocalInputStream__sinit) != 0:i64)
        return 0:i64
    AbFileLocalInputStream__sinit = 1:i64
    (AbFileInputStream__clinit)
    return 0:i64
# jsig AbFileLocalInputStream__initFields i64 -> i64
fn AbFileLocalInputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileLocalInputStream__init_1 i64 i64 -> i64
fn AbFileLocalInputStream__init_1 (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (AbFileInputStream__init_1 this (jm_getPath_0 (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileLocalInputStream__initFields this)
    return 0:i64
# jsig AbFileLocalInputStream__new_1 i64 -> i64
fn AbFileLocalInputStream__new_1 (p_file)
    returning i64
    let p_file = (jI p_file)
    (AbFileLocalInputStream__clinit)
    local this : i64 = (jnew (deref jcid_AbFileLocalInputStream) (deref jsize_AbFileLocalInputStream))
    (AbFileLocalInputStream__init_1 (deref this) p_file)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

