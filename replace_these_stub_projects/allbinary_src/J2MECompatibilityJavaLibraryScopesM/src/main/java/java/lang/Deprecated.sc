# Generated Code Do Not Modify
# jpackage java.lang
# jclass Deprecated extends Object
global Deprecated__sinit = 0:i64
# jsig Deprecated__clinit -> i64
fn Deprecated__clinit ()
    returning i64
    if ((deref Deprecated__sinit) != 0:i64)
        return 0:i64
    Deprecated__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Deprecated__initFields i64 -> i64
fn Deprecated__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Deprecated__init_0 i64 -> i64
fn Deprecated__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Deprecated__initFields this)
# jsig Deprecated__new_0 -> i64
fn Deprecated__new_0 ()
    returning i64
    (Deprecated__clinit)
    local this : i64 = (jnew (deref jcid_Deprecated) (deref jsize_Deprecated))
    (Deprecated__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

