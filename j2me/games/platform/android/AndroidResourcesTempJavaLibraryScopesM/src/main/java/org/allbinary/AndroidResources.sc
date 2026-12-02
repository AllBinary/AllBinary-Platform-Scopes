# Generated Code Do Not Modify
# jpackage org.allbinary
# jclass AndroidResources extends Object
# jfield AndroidResources drawable id layout raw string
global AndroidResources__sinit = 0:i64
global AndroidResources__sv_instance = 0:i64
# jsig AndroidResources__sget_instance -> i64
fn AndroidResources__sget_instance ()
    returning i64
    (AndroidResources__clinit)
    return (deref AndroidResources__sv_instance)
# jsig AndroidResources__sset_instance i64 -> i64
fn AndroidResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (AndroidResources__clinit)
    AndroidResources__sv_instance = v
    return v
# jsig AndroidResources__clinit -> i64
fn AndroidResources__clinit ()
    returning i64
    if ((deref AndroidResources__sinit) != 0:i64)
        return 0:i64
    AndroidResources__sinit = 1:i64
    (Object__clinit)
    AndroidResources__sv_instance = (AndroidResources__new_0)
    return 0:i64
# jsig AndroidResources__initFields i64 -> i64
fn AndroidResources__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidResources__uset_drawable this (drawable__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidResources__uset_id this (id__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidResources__uset_layout this (layout__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidResources__uset_raw this (raw__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidResources__uset_string this (string__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidResources__init_0 i64 -> i64
fn AndroidResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AndroidResources__initFields this)
# jsig AndroidResources__new_0 -> i64
fn AndroidResources__new_0 ()
    returning i64
    (AndroidResources__clinit)
    local this : i64 = (jnew (deref jcid_AndroidResources) (deref jsize_AndroidResources))
    (AndroidResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidResources__s_getInstance_0 -> i64
fn AndroidResources__s_getInstance_0 ()
    returning i64
    (AndroidResources__clinit)
    return (AndroidResources__sget_instance)

