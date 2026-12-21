#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.logic
# jclass PropertyInitUtil extends Object
global PropertyInitUtil__sinit = 0:i64
global PropertyInitUtil__sv_instance = 0:i64
# jsig PropertyInitUtil__sget_instance -> i64
fn PropertyInitUtil__sget_instance ()
    returning i64
    (PropertyInitUtil__clinit)
    return (deref PropertyInitUtil__sv_instance)
# jsig PropertyInitUtil__sset_instance i64 -> i64
fn PropertyInitUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PropertyInitUtil__clinit)
    PropertyInitUtil__sv_instance = v
    return v
# jsig PropertyInitUtil__clinit -> i64
fn PropertyInitUtil__clinit ()
    returning i64
    if ((deref PropertyInitUtil__sinit) != 0:i64)
        return 0:i64
    PropertyInitUtil__sinit = 1:i64
    (Object__clinit)
    PropertyInitUtil__sv_instance = (PropertyInitUtil__new_0)
    return 0:i64
# jsig PropertyInitUtil__initFields i64 -> i64
fn PropertyInitUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PropertyInitUtil__init_0 i64 -> i64
fn PropertyInitUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PropertyInitUtil__initFields this)
# jsig PropertyInitUtil__new_0 -> i64
fn PropertyInitUtil__new_0 ()
    returning i64
    (PropertyInitUtil__clinit)
    local this : i64 = (jnew (deref jcid_PropertyInitUtil) (deref jsize_PropertyInitUtil))
    (PropertyInitUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PropertyInitUtil__s_getInstance_1__pI i64 -> i64
fn PropertyInitUtil__s_getInstance_1__pI (p_value)
    returning i64
    let p_value = (jI p_value)
    (PropertyInitUtil__clinit)
    local l_value : i64 = p_value
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS__xString_LogUtil_String (deref l_logUtil) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "PropertyInitUtil: ")) (deref l_value))) (deref l_logUtil) (jgetf_CONSTRUCTOR (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PropertyInitUtil__sget_instance)

