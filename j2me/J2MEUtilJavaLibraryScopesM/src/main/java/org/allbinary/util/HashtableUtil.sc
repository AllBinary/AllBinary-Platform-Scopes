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
# jpackage org.allbinary.util
# jclass HashtableUtil extends Object
# jfield HashtableUtil enumerationUtil
global HashtableUtil__sinit = 0:i64
global HashtableUtil__sv_instance = 0:i64
# jsig HashtableUtil__sget_instance -> i64
fn HashtableUtil__sget_instance ()
    returning i64
    (HashtableUtil__clinit)
    return (deref HashtableUtil__sv_instance)
# jsig HashtableUtil__sset_instance i64 -> i64
fn HashtableUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (HashtableUtil__clinit)
    HashtableUtil__sv_instance = v
    return v
# jsig HashtableUtil__clinit -> i64
fn HashtableUtil__clinit ()
    returning i64
    if ((deref HashtableUtil__sinit) != 0:i64)
        return 0:i64
    HashtableUtil__sinit = 1:i64
    (Object__clinit)
    HashtableUtil__sv_instance = (HashtableUtil__new_0)
    return 0:i64
# jsig HashtableUtil__initFields i64 -> i64
fn HashtableUtil__initFields (this)
    returning i64
    let this = (jI this)
    (HashtableUtil__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HashtableUtil__init_0 i64 -> i64
fn HashtableUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HashtableUtil__initFields this)
# jsig HashtableUtil__new_0 -> i64
fn HashtableUtil__new_0 ()
    returning i64
    (HashtableUtil__clinit)
    local this : i64 = (jnew (deref jcid_HashtableUtil) (deref jsize_HashtableUtil))
    (HashtableUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HashtableUtil__s_getInstance_0 -> i64
fn HashtableUtil__s_getInstance_0 ()
    returning i64
    (HashtableUtil__clinit)
    return (HashtableUtil__sget_instance)
# jsig HashtableUtil__m_putAll_2__pOO__xABHashtable_ABHashtable i64 i64 i64 -> i64
fn HashtableUtil__m_putAll_2__pOO__xABHashtable_ABHashtable (this p_fromHashtable p_hashtable)
    returning i64
    let this = (jI this)
    let p_fromHashtable = (jI p_fromHashtable)
    let p_hashtable = (jI p_hashtable)
    local l_fromHashtable : i64 = p_fromHashtable
    local l_hashtable : i64 = p_hashtable
    local l_enumeration : i64 = (jm_keys_0 (deref l_fromHashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyCanBeNull : i64 = 0:i64
    local l_valueCanBeNull : i64 = 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration (HashtableUtil__uget_enumerationUtil this) (deref l_enumeration)))
            l_keyCanBeNull = (jm_nextElement_1__hO__xEnumeration (HashtableUtil__uget_enumerationUtil this) (deref l_enumeration))
            if ((deref jexc) != 0:i64)
                break;
            l_valueCanBeNull = (jm_get_1__hO__xAny (deref l_hashtable) (deref l_keyCanBeNull))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_valueCanBeNull) == 0:i64)))
                _;
            else
                (jm_put_2__hOO__xAny_Any (deref l_hashtable) (deref l_keyCanBeNull) (deref l_valueCanBeNull))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HashtableUtil__m_getKeysAsArray_1__pO__xABHashtable i64 i64 -> i64
fn HashtableUtil__m_getKeysAsArray_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    local l_objectArray : i64 = (jr_newArray (jm_size_0 (deref l_hashtable)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_enumeration : i64 = (jm_keys_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration (HashtableUtil__uget_enumerationUtil this) (deref l_enumeration)))
            (jr_aset (deref l_objectArray) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1) (jm_nextElement_1__hO__xEnumeration (HashtableUtil__uget_enumerationUtil this) (deref l_enumeration)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_objectArray)
# jsig HashtableUtil__m_getKeysAsList_1__pO__xABHashtable i64 i64 -> i64
fn HashtableUtil__m_getKeysAsList_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    local l_list : i64 = (BasicArrayListS__new_1 (jm_size_0 (deref l_hashtable)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_enumeration : i64 = (jm_keys_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration (HashtableUtil__uget_enumerationUtil this) (deref l_enumeration)))
            (jm_add_1__hU (deref l_list) (jm_nextElement_1__hO__xEnumeration (HashtableUtil__uget_enumerationUtil this) (deref l_enumeration)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)

