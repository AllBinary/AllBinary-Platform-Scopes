# Generated Code Do Not Modify
# jpackage org.allbinary.graph
# jclass V extends Object
global V__sinit = 0:i64
# jsig V__clinit -> i64
fn V__clinit ()
    returning i64
    if ((deref V__sinit) != 0:i64)
        return 0:i64
    V__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig V__initFields i64 -> i64
fn V__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig V__init_0 i64 -> i64
fn V__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (V__initFields this)
# jsig V__new_0 -> i64
fn V__new_0 ()
    returning i64
    (V__clinit)
    local this : i64 = (jnew (deref jcid_V) (deref jsize_V))
    (V__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig V__m_getId_0 i64 -> i64
fn V__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

