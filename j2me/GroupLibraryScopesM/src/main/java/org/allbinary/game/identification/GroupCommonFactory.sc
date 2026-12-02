#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.identification
# jclass GroupCommonFactory extends Object
# jfield GroupCommonFactory ID GROUP_NAME_LABEL ID_LABEL ADDING_LABEL TO_LABEL
global GroupCommonFactory__sinit = 0:i64
global GroupCommonFactory__sv_instance = 0:i64
# jsig GroupCommonFactory__sget_instance -> i64
fn GroupCommonFactory__sget_instance ()
    returning i64
    (GroupCommonFactory__clinit)
    return (deref GroupCommonFactory__sv_instance)
# jsig GroupCommonFactory__sset_instance i64 -> i64
fn GroupCommonFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GroupCommonFactory__clinit)
    GroupCommonFactory__sv_instance = v
    return v
# jsig GroupCommonFactory__clinit -> i64
fn GroupCommonFactory__clinit ()
    returning i64
    if ((deref GroupCommonFactory__sinit) != 0:i64)
        return 0:i64
    GroupCommonFactory__sinit = 1:i64
    (Object__clinit)
    GroupCommonFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GroupCommonFactory__initFields i64 -> i64
fn GroupCommonFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GroupCommonFactory__uset_ID this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupCommonFactory__uset_GROUP_NAME_LABEL this (jr_str "Group Name: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupCommonFactory__uset_ID_LABEL this (jr_str " Id: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupCommonFactory__uset_ADDING_LABEL this (jr_str "Adding: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupCommonFactory__uset_TO_LABEL this (jr_str " to: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupCommonFactory__init_0 i64 -> i64
fn GroupCommonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GroupCommonFactory__initFields this)
# jsig GroupCommonFactory__new_0 -> i64
fn GroupCommonFactory__new_0 ()
    returning i64
    (GroupCommonFactory__clinit)
    local this : i64 = (jnew (deref jcid_GroupCommonFactory) (deref jsize_GroupCommonFactory))
    (GroupCommonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GroupCommonFactory__s_getInstance_0 -> i64
fn GroupCommonFactory__s_getInstance_0 ()
    returning i64
    (GroupCommonFactory__clinit)
    if (jt (jb ((GroupCommonFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GroupCommonFactory__sset_instance (GroupCommonFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GroupCommonFactory__sget_instance)

