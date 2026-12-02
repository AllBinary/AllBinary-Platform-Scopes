# Generated Code Do Not Modify
# jpackage org.allbinary.game.input
# jclass AndroidAPI1KeyFactory extends AndroidKeyFactory
global AndroidAPI1KeyFactory__sinit = 0:i64
global AndroidAPI1KeyFactory__sv_instance = 0:i64
# jsig AndroidAPI1KeyFactory__sget_instance -> i64
fn AndroidAPI1KeyFactory__sget_instance ()
    returning i64
    (AndroidAPI1KeyFactory__clinit)
    return (deref AndroidAPI1KeyFactory__sv_instance)
# jsig AndroidAPI1KeyFactory__sset_instance i64 -> i64
fn AndroidAPI1KeyFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AndroidAPI1KeyFactory__clinit)
    AndroidAPI1KeyFactory__sv_instance = v
    return v
# jsig AndroidAPI1KeyFactory__clinit -> i64
fn AndroidAPI1KeyFactory__clinit ()
    returning i64
    if ((deref AndroidAPI1KeyFactory__sinit) != 0:i64)
        return 0:i64
    AndroidAPI1KeyFactory__sinit = 1:i64
    (AndroidKeyFactory__clinit)
    AndroidAPI1KeyFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig AndroidAPI1KeyFactory__initFields i64 -> i64
fn AndroidAPI1KeyFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidAPI1KeyFactory__s_getInstance_0 -> i64
fn AndroidAPI1KeyFactory__s_getInstance_0 ()
    returning i64
    (AndroidAPI1KeyFactory__clinit)
    if (jt (jb ((AndroidAPI1KeyFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (AndroidAPI1KeyFactory__sset_instance (AndroidAPI1KeyFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AndroidAPI1KeyFactory__sget_instance)
# jsig AndroidAPI1KeyFactory__init_0 i64 -> i64
fn AndroidAPI1KeyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (AndroidKeyFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI1KeyFactory__initFields this)
    return 0:i64
# jsig AndroidAPI1KeyFactory__new_0 -> i64
fn AndroidAPI1KeyFactory__new_0 ()
    returning i64
    (AndroidAPI1KeyFactory__clinit)
    local this : i64 = (jnew (deref jcid_AndroidAPI1KeyFactory) (deref jsize_AndroidAPI1KeyFactory))
    (AndroidAPI1KeyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

