# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ImageItem extends Object
global ImageItem__sinit = 0:i64
# jsig ImageItem__clinit -> i64
fn ImageItem__clinit ()
    returning i64
    if ((deref ImageItem__sinit) != 0:i64)
        return 0:i64
    ImageItem__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageItem__initFields i64 -> i64
fn ImageItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageItem__init_0 i64 -> i64
fn ImageItem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageItem__initFields this)
# jsig ImageItem__new_0 -> i64
fn ImageItem__new_0 ()
    returning i64
    (ImageItem__clinit)
    local this : i64 = (jnew (deref jcid_ImageItem) (deref jsize_ImageItem))
    (ImageItem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

