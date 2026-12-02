# Generated Code Do Not Modify
# jpackage org.allbinary.graph
# jclass E extends Object
global E__sinit = 0:i64
global E__sv_e = 0:i64
# jsig E__sget_e -> i64
fn E__sget_e ()
    returning i64
    (E__clinit)
    return (deref E__sv_e)
# jsig E__sset_e i64 -> i64
fn E__sset_e (v)
    returning i64
    let v = (jI v)
    (E__clinit)
    E__sv_e = v
    return v
# jsig E__clinit -> i64
fn E__clinit ()
    returning i64
    if ((deref E__sinit) != 0:i64)
        return 0:i64
    E__sinit = 1:i64
    (Object__clinit)
    E__sv_e = (E__new_0)
    return 0:i64
# jsig E__initFields i64 -> i64
fn E__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig E__init_0 i64 -> i64
fn E__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (E__initFields this)
# jsig E__new_0 -> i64
fn E__new_0 ()
    returning i64
    (E__clinit)
    local this : i64 = (jnew (deref jcid_E) (deref jsize_E))
    (E__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig E__m_newInstance_0 i64 -> i64
fn E__m_newInstance_0 (this)
    returning i64
    let this = (jI this)
    return (E__sget_e)

