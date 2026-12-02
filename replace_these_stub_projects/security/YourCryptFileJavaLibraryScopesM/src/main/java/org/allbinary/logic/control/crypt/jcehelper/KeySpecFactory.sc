#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.logic.control.crypt.jcehelper
# jclass KeySpecFactory extends Object
global KeySpecFactory__sinit = 0:i64
global KeySpecFactory__sv_DES = 0:i64
# jsig KeySpecFactory__sget_DES -> i64
fn KeySpecFactory__sget_DES ()
    returning i64
    (KeySpecFactory__clinit)
    return (deref KeySpecFactory__sv_DES)
# jsig KeySpecFactory__sset_DES i64 -> i64
fn KeySpecFactory__sset_DES (v)
    returning i64
    let v = (jI v)
    (KeySpecFactory__clinit)
    KeySpecFactory__sv_DES = v
    return v
global KeySpecFactory__sv_DESEDE = 0:i64
# jsig KeySpecFactory__sget_DESEDE -> i64
fn KeySpecFactory__sget_DESEDE ()
    returning i64
    (KeySpecFactory__clinit)
    return (deref KeySpecFactory__sv_DESEDE)
# jsig KeySpecFactory__sset_DESEDE i64 -> i64
fn KeySpecFactory__sset_DESEDE (v)
    returning i64
    let v = (jI v)
    (KeySpecFactory__clinit)
    KeySpecFactory__sv_DESEDE = v
    return v
# jsig KeySpecFactory__clinit -> i64
fn KeySpecFactory__clinit ()
    returning i64
    if ((deref KeySpecFactory__sinit) != 0:i64)
        return 0:i64
    KeySpecFactory__sinit = 1:i64
    (Object__clinit)
    KeySpecFactory__sv_DES = (jr_str "DES")
    KeySpecFactory__sv_DESEDE = (jr_str "DESede")
    return 0:i64
# jsig KeySpecFactory__initFields i64 -> i64
fn KeySpecFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KeySpecFactory__init_0 i64 -> i64
fn KeySpecFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeySpecFactory__initFields this)
    return 0:i64
# jsig KeySpecFactory__new_0 -> i64
fn KeySpecFactory__new_0 ()
    returning i64
    (KeySpecFactory__clinit)
    local this : i64 = (jnew (deref jcid_KeySpecFactory) (deref jsize_KeySpecFactory))
    (KeySpecFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeySpecFactory__s_getInstance_2__pSA i64 i64 -> i64
fn KeySpecFactory__s_getInstance_2__pSA (p_algorithm p_keyData)
    returning i64
    let p_algorithm = (jI p_algorithm)
    let p_keyData = (jI p_keyData)
    (KeySpecFactory__clinit)
    local l_algorithm : i64 = p_algorithm
    local l_keyData : i64 = p_keyData
    return 0:i64

