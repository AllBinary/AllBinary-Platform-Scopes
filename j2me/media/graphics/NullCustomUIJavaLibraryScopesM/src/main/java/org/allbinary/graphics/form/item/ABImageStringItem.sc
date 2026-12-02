# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ABImageStringItem extends Object
global ABImageStringItem__sinit = 0:i64
# jsig ABImageStringItem__clinit -> i64
fn ABImageStringItem__clinit ()
    returning i64
    if ((deref ABImageStringItem__sinit) != 0:i64)
        return 0:i64
    ABImageStringItem__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ABImageStringItem__initFields i64 -> i64
fn ABImageStringItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABImageStringItem__init_0 i64 -> i64
fn ABImageStringItem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABImageStringItem__initFields this)
# jsig ABImageStringItem__new_0 -> i64
fn ABImageStringItem__new_0 ()
    returning i64
    (ABImageStringItem__clinit)
    local this : i64 = (jnew (deref jcid_ABImageStringItem) (deref jsize_ABImageStringItem))
    (ABImageStringItem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

