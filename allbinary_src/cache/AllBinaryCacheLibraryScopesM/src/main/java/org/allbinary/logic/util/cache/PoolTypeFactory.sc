# Generated Code Do Not Modify
# jpackage org.allbinary.logic.util.cache
# jclass PoolTypeFactory extends Object
# jfield PoolTypeFactory VECTOR_POOL
global PoolTypeFactory__sinit = 0:i64
global PoolTypeFactory__sv_instance = 0:i64
# jsig PoolTypeFactory__sget_instance -> i64
fn PoolTypeFactory__sget_instance ()
    returning i64
    (PoolTypeFactory__clinit)
    return (deref PoolTypeFactory__sv_instance)
# jsig PoolTypeFactory__sset_instance i64 -> i64
fn PoolTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PoolTypeFactory__clinit)
    PoolTypeFactory__sv_instance = v
    return v
# jsig PoolTypeFactory__clinit -> i64
fn PoolTypeFactory__clinit ()
    returning i64
    if ((deref PoolTypeFactory__sinit) != 0:i64)
        return 0:i64
    PoolTypeFactory__sinit = 1:i64
    (Object__clinit)
    PoolTypeFactory__sv_instance = (PoolTypeFactory__new_0)
    return 0:i64
# jsig PoolTypeFactory__initFields i64 -> i64
fn PoolTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PoolTypeFactory__uset_VECTOR_POOL this (PoolType__new_1 (jgetf_NO_CACHE (CacheTypeFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PoolTypeFactory__init_0 i64 -> i64
fn PoolTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PoolTypeFactory__initFields this)
# jsig PoolTypeFactory__new_0 -> i64
fn PoolTypeFactory__new_0 ()
    returning i64
    (PoolTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_PoolTypeFactory) (deref jsize_PoolTypeFactory))
    (PoolTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PoolTypeFactory__s_getInstance_0 -> i64
fn PoolTypeFactory__s_getInstance_0 ()
    returning i64
    (PoolTypeFactory__clinit)
    return (PoolTypeFactory__sget_instance)

