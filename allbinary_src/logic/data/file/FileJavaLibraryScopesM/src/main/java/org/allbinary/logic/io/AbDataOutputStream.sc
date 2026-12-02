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
# jclass AbDataOutputStream extends DataOutputStream
global AbDataOutputStream__sinit = 0:i64
# jsig AbDataOutputStream__clinit -> i64
fn AbDataOutputStream__clinit ()
    returning i64
    if ((deref AbDataOutputStream__sinit) != 0:i64)
        return 0:i64
    AbDataOutputStream__sinit = 1:i64
    (DataOutputStream__clinit)
    return 0:i64
# jsig AbDataOutputStream__initFields i64 -> i64
fn AbDataOutputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbDataOutputStream__init_1 i64 i64 -> i64
fn AbDataOutputStream__init_1 (this p_out)
    returning i64
    let this = (jI this)
    let p_out = (jI p_out)
    local l_out : i64 = p_out
    (DataOutputStream__init_1 this (deref l_out))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDataOutputStream__initFields this)
    return 0:i64
# jsig AbDataOutputStream__new_1 i64 -> i64
fn AbDataOutputStream__new_1 (p_out)
    returning i64
    let p_out = (jI p_out)
    (AbDataOutputStream__clinit)
    local this : i64 = (jnew (deref jcid_AbDataOutputStream) (deref jsize_AbDataOutputStream))
    (AbDataOutputStream__init_1 (deref this) p_out)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

