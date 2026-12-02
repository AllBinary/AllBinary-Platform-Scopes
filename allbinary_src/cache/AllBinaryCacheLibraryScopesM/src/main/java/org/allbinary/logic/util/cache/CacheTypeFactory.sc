# Generated Code Do Not Modify
# jpackage org.allbinary.logic.util.cache
# jclass CacheTypeFactory extends Object
# jfield CacheTypeFactory NO_CACHE CACHE SET CACHE_VECTOR
global CacheTypeFactory__sinit = 0:i64
global CacheTypeFactory__sv_instance = 0:i64
# jsig CacheTypeFactory__sget_instance -> i64
fn CacheTypeFactory__sget_instance ()
    returning i64
    (CacheTypeFactory__clinit)
    return (deref CacheTypeFactory__sv_instance)
# jsig CacheTypeFactory__sset_instance i64 -> i64
fn CacheTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CacheTypeFactory__clinit)
    CacheTypeFactory__sv_instance = v
    return v
# jsig CacheTypeFactory__clinit -> i64
fn CacheTypeFactory__clinit ()
    returning i64
    if ((deref CacheTypeFactory__sinit) != 0:i64)
        return 0:i64
    CacheTypeFactory__sinit = 1:i64
    (Object__clinit)
    CacheTypeFactory__sv_instance = (CacheTypeFactory__new_0)
    return 0:i64
# jsig CacheTypeFactory__initFields i64 -> i64
fn CacheTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CacheTypeFactory__uset_NO_CACHE this (CacheType__new_2 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CacheTypeFactory__uset_CACHE this (CacheType__new_2 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CacheTypeFactory__uset_SET this (CacheType__new_2 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jr_str "Set")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CacheTypeFactory__uset_CACHE_VECTOR this (CacheType__new_2 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CacheTypeFactory__init_0 i64 -> i64
fn CacheTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CacheTypeFactory__initFields this)
# jsig CacheTypeFactory__new_0 -> i64
fn CacheTypeFactory__new_0 ()
    returning i64
    (CacheTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_CacheTypeFactory) (deref jsize_CacheTypeFactory))
    (CacheTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CacheTypeFactory__s_getInstance_0 -> i64
fn CacheTypeFactory__s_getInstance_0 ()
    returning i64
    (CacheTypeFactory__clinit)
    return (CacheTypeFactory__sget_instance)

