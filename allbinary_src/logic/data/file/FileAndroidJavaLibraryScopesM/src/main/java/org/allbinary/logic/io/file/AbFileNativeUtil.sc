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
# jpackage org.allbinary.logic.io.file
# jclass AbFileNativeUtil extends Object
global AbFileNativeUtil__sinit = 0:i64
# jsig AbFileNativeUtil__clinit -> i64
fn AbFileNativeUtil__clinit ()
    returning i64
    if ((deref AbFileNativeUtil__sinit) != 0:i64)
        return 0:i64
    AbFileNativeUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbFileNativeUtil__initFields i64 -> i64
fn AbFileNativeUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileNativeUtil__init_0 i64 -> i64
fn AbFileNativeUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbFileNativeUtil__initFields this)
# jsig AbFileNativeUtil__new_0 -> i64
fn AbFileNativeUtil__new_0 ()
    returning i64
    (AbFileNativeUtil__clinit)
    local this : i64 = (jnew (deref jcid_AbFileNativeUtil) (deref jsize_AbFileNativeUtil))
    (AbFileNativeUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileNativeUtil__s_get_1__pO i64 -> i64
fn AbFileNativeUtil__s_get_1__pO (p_file)
    returning i64
    let p_file = (jI p_file)
    (AbFileNativeUtil__clinit)
    local l_file : i64 = p_file
    return (jm_getFile_0 (deref l_file))

