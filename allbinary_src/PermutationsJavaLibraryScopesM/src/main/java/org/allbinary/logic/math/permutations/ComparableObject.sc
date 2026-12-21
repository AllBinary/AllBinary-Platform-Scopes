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
# jpackage org.allbinary.logic.math.permutations
# jclass ComparableObject extends Object implements Comparable
global ComparableObject__sinit = 0:i64
# jsig ComparableObject__clinit -> i64
fn ComparableObject__clinit ()
    returning i64
    if ((deref ComparableObject__sinit) != 0:i64)
        return 0:i64
    ComparableObject__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ComparableObject__initFields i64 -> i64
fn ComparableObject__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ComparableObject__init_0 i64 -> i64
fn ComparableObject__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ComparableObject__initFields this)
# jsig ComparableObject__new_0 -> i64
fn ComparableObject__new_0 ()
    returning i64
    (ComparableObject__clinit)
    local this : i64 = (jnew (deref jcid_ComparableObject) (deref jsize_ComparableObject))
    (ComparableObject__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ComparableObject__m_compareTo_1__pO__xAny i64 i64 -> i64
fn ComparableObject__m_compareTo_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    if (jt (jb ((jm_hashCode_1__hO (TsUtil__s_getInstance_0) this) < (jm_hashCode_1__hO__xAny (TsUtil__s_getInstance_0) (deref l_anyType)))))
        return -1:i64
    else
        if (jt (jb ((jm_hashCode_1__hO (TsUtil__s_getInstance_0) this) > (jm_hashCode_1__hO__xAny (TsUtil__s_getInstance_0) (deref l_anyType)))))
            return 1:i64
        _;
    return 0:i64

