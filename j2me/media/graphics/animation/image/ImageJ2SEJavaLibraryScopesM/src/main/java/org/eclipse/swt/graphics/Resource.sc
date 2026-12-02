# Generated Code Do Not Modify
# jpackage org.eclipse.swt.graphics
# jclass Resource extends Object
global Resource__sinit = 0:i64
# jsig Resource__clinit -> i64
fn Resource__clinit ()
    returning i64
    if ((deref Resource__sinit) != 0:i64)
        return 0:i64
    Resource__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Resource__initFields i64 -> i64
fn Resource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Resource__init_0 i64 -> i64
fn Resource__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Resource__initFields this)
# jsig Resource__new_0 -> i64
fn Resource__new_0 ()
    returning i64
    (Resource__clinit)
    local this : i64 = (jnew (deref jcid_Resource) (deref jsize_Resource))
    (Resource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Resource__m_dispose_0 i64 -> i64
fn Resource__m_dispose_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Resource__m_isDisposed_0 i64 -> i64
fn Resource__m_isDisposed_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

