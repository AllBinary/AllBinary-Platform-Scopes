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
# jpackage org.allbinary.logic.math
# jclass MathData extends Object
# jfield MathData EQUALS PLUS GREATER_THAN MINUS DIVIDE MULTIPLY
global MathData__sinit = 0:i64
global MathData__sv_instance = 0:i64
# jsig MathData__sget_instance -> i64
fn MathData__sget_instance ()
    returning i64
    (MathData__clinit)
    return (deref MathData__sv_instance)
# jsig MathData__sset_instance i64 -> i64
fn MathData__sset_instance (v)
    returning i64
    let v = (jI v)
    (MathData__clinit)
    MathData__sv_instance = v
    return v
# jsig MathData__clinit -> i64
fn MathData__clinit ()
    returning i64
    if ((deref MathData__sinit) != 0:i64)
        return 0:i64
    MathData__sinit = 1:i64
    (Object__clinit)
    MathData__sv_instance = (MathData__new_0)
    return 0:i64
# jsig MathData__initFields i64 -> i64
fn MathData__initFields (this)
    returning i64
    let this = (jI this)
    (MathData__uset_PLUS this (jr_str "+"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MathData__uset_GREATER_THAN this (jr_str ">"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MathData__s_getInstance_0 -> i64
fn MathData__s_getInstance_0 ()
    returning i64
    (MathData__clinit)
    return (MathData__sget_instance)
# jsig MathData__init_0 i64 -> i64
fn MathData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MathData__initFields this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MathData__uset_EQUALS this (jgetf_EQUALS (deref l_commonSeps)))
    (MathData__uset_MINUS this (jgetf_DASH (deref l_commonSeps)))
    (MathData__uset_DIVIDE this (jgetf_FORWARD_SLASH (deref l_commonSeps)))
    (MathData__uset_MULTIPLY this (jgetf_STAR (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MathData__new_0 -> i64
fn MathData__new_0 ()
    returning i64
    (MathData__clinit)
    local this : i64 = (jnew (deref jcid_MathData) (deref jsize_MathData))
    (MathData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

