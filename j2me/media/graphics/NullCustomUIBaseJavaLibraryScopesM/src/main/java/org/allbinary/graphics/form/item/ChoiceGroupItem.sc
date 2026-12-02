# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ChoiceGroupItem extends Object
global ChoiceGroupItem__sinit = 0:i64
# jsig ChoiceGroupItem__clinit -> i64
fn ChoiceGroupItem__clinit ()
    returning i64
    if ((deref ChoiceGroupItem__sinit) != 0:i64)
        return 0:i64
    ChoiceGroupItem__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ChoiceGroupItem__initFields i64 -> i64
fn ChoiceGroupItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ChoiceGroupItem__init_0 i64 -> i64
fn ChoiceGroupItem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ChoiceGroupItem__initFields this)
# jsig ChoiceGroupItem__new_0 -> i64
fn ChoiceGroupItem__new_0 ()
    returning i64
    (ChoiceGroupItem__clinit)
    local this : i64 = (jnew (deref jcid_ChoiceGroupItem) (deref jsize_ChoiceGroupItem))
    (ChoiceGroupItem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

