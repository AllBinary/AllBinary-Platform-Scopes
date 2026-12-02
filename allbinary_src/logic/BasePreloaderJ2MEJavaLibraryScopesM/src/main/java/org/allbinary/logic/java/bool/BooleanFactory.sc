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
# jpackage org.allbinary.logic.java.bool
# jclass BooleanFactory extends Object
# jfield BooleanFactory TRUE FALSE TRUE_STRING FALSE_STRING YES NO
global BooleanFactory__sinit = 0:i64
global BooleanFactory__sv_instance = 0:i64
# jsig BooleanFactory__sget_instance -> i64
fn BooleanFactory__sget_instance ()
    returning i64
    (BooleanFactory__clinit)
    return (deref BooleanFactory__sv_instance)
# jsig BooleanFactory__sset_instance i64 -> i64
fn BooleanFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BooleanFactory__clinit)
    BooleanFactory__sv_instance = v
    return v
# jsig BooleanFactory__clinit -> i64
fn BooleanFactory__clinit ()
    returning i64
    if ((deref BooleanFactory__sinit) != 0:i64)
        return 0:i64
    BooleanFactory__sinit = 1:i64
    (Object__clinit)
    BooleanFactory__sv_instance = (BooleanFactory__new_0)
    return 0:i64
# jsig BooleanFactory__initFields i64 -> i64
fn BooleanFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BooleanFactory__uset_TRUE this (Boolean__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BooleanFactory__uset_FALSE this (Boolean__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BooleanFactory__uset_TRUE_STRING this (jm_toString_0 (BooleanFactory__uget_TRUE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BooleanFactory__uset_FALSE_STRING this (jm_toString_0 (BooleanFactory__uget_FALSE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BooleanFactory__uset_YES this (jr_str "yes"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BooleanFactory__uset_NO this (jr_str "no"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BooleanFactory__init_0 i64 -> i64
fn BooleanFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BooleanFactory__initFields this)
# jsig BooleanFactory__new_0 -> i64
fn BooleanFactory__new_0 ()
    returning i64
    (BooleanFactory__clinit)
    local this : i64 = (jnew (deref jcid_BooleanFactory) (deref jsize_BooleanFactory))
    (BooleanFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BooleanFactory__s_getInstance_0 -> i64
fn BooleanFactory__s_getInstance_0 ()
    returning i64
    (BooleanFactory__clinit)
    return (BooleanFactory__sget_instance)
# jsig BooleanFactory__m_toStringb_1__pZ i64 i64 -> i64
fn BooleanFactory__m_toStringb_1__pZ (this p_bool)
    returning i64
    let this = (jI this)
    let p_bool = (jI p_bool)
    local l_bool : i64 = p_bool
    if (jt (deref l_bool))
        return (BooleanFactory__uget_TRUE_STRING this)
    else
        return (BooleanFactory__uget_FALSE_STRING this)

