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
# jclass AbDataInputStream extends DataInputStream
global AbDataInputStream__sinit = 0:i64
# jsig AbDataInputStream__clinit -> i64
fn AbDataInputStream__clinit ()
    returning i64
    if ((deref AbDataInputStream__sinit) != 0:i64)
        return 0:i64
    AbDataInputStream__sinit = 1:i64
    (DataInputStream__clinit)
    return 0:i64
# jsig AbDataInputStream__initFields i64 -> i64
fn AbDataInputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbDataInputStream__init_1 i64 i64 -> i64
fn AbDataInputStream__init_1 (this p_out)
    returning i64
    let this = (jI this)
    let p_out = (jI p_out)
    local l_out : i64 = p_out
    (DataInputStream__init_1 this (deref l_out))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDataInputStream__initFields this)
    return 0:i64
# jsig AbDataInputStream__new_1 i64 -> i64
fn AbDataInputStream__new_1 (p_out)
    returning i64
    let p_out = (jI p_out)
    (AbDataInputStream__clinit)
    local this : i64 = (jnew (deref jcid_AbDataInputStream) (deref jsize_AbDataInputStream))
    (AbDataInputStream__init_1 (deref this) p_out)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

