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
# jpackage org.allbinary.graphics.color
# jclass BasicColorCacheFactory extends Object
# jfield BasicColorCacheFactory lockObject hashtable
global BasicColorCacheFactory__sinit = 0:i64
global BasicColorCacheFactory__sv_instance = 0:i64
# jsig BasicColorCacheFactory__sget_instance -> i64
fn BasicColorCacheFactory__sget_instance ()
    returning i64
    (BasicColorCacheFactory__clinit)
    return (deref BasicColorCacheFactory__sv_instance)
# jsig BasicColorCacheFactory__sset_instance i64 -> i64
fn BasicColorCacheFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicColorCacheFactory__clinit)
    BasicColorCacheFactory__sv_instance = v
    return v
# jsig BasicColorCacheFactory__clinit -> i64
fn BasicColorCacheFactory__clinit ()
    returning i64
    if ((deref BasicColorCacheFactory__sinit) != 0:i64)
        return 0:i64
    BasicColorCacheFactory__sinit = 1:i64
    (Object__clinit)
    BasicColorCacheFactory__sv_instance = (BasicColorCacheFactory__new_0)
    return 0:i64
# jsig BasicColorCacheFactory__initFields i64 -> i64
fn BasicColorCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicColorCacheFactory__uset_lockObject this (Object__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorCacheFactory__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicColorCacheFactory__s_getInstance_0 -> i64
fn BasicColorCacheFactory__s_getInstance_0 ()
    returning i64
    (BasicColorCacheFactory__clinit)
    return (BasicColorCacheFactory__sget_instance)
# jsig BasicColorCacheFactory__init_0 i64 -> i64
fn BasicColorCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorCacheFactory__initFields this)
    return 0:i64
# jsig BasicColorCacheFactory__new_0 -> i64
fn BasicColorCacheFactory__new_0 ()
    returning i64
    (BasicColorCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicColorCacheFactory) (deref jsize_BasicColorCacheFactory))
    (BasicColorCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicColorCacheFactory__m_add_1__pO__xBasicColor i64 i64 -> i64
fn BasicColorCacheFactory__m_add_1__pO__xBasicColor (this p_basicDefaultColor)
    returning i64
    let this = (jI this)
    let p_basicDefaultColor = (jI p_basicDefaultColor)
    local l_basicDefaultColor : i64 = p_basicDefaultColor
    (jm_put_2__hOO__xInteger_BasicColor (BasicColorCacheFactory__uget_hashtable this) (Integer__new_1 (jm_intValue_0 (deref l_basicDefaultColor))) (deref l_basicDefaultColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicColorCacheFactory__m_getAndOrCreate_1__pO__xInteger i64 i64 -> i64
fn BasicColorCacheFactory__m_getAndOrCreate_1__pO__xInteger (this p_integer)
    returning i64
    let this = (jI this)
    let p_integer = (jI p_integer)
    local l_integer : i64 = p_integer
    local l_basicColor : i64 = (jm_get_1__hO__xInteger (BasicColorCacheFactory__uget_hashtable this) (deref l_integer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_basicColor) == 0:i64)))
        l_basicColor = (jm_createInstance_1__hI (BasicColorFactory__s_getInstance_0) (jm_intValue_0 (deref l_integer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hOO__xInteger_BasicColor (BasicColorCacheFactory__uget_hashtable this) (deref l_integer) (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_basicColor)

