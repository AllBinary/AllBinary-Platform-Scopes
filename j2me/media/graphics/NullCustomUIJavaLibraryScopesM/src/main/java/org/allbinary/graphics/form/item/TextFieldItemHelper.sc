# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass TextFieldItemHelper extends Object
global TextFieldItemHelper__sinit = 0:i64
# jsig TextFieldItemHelper__clinit -> i64
fn TextFieldItemHelper__clinit ()
    returning i64
    if ((deref TextFieldItemHelper__sinit) != 0:i64)
        return 0:i64
    TextFieldItemHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TextFieldItemHelper__initFields i64 -> i64
fn TextFieldItemHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TextFieldItemHelper__init_0 i64 -> i64
fn TextFieldItemHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TextFieldItemHelper__initFields this)
# jsig TextFieldItemHelper__new_0 -> i64
fn TextFieldItemHelper__new_0 ()
    returning i64
    (TextFieldItemHelper__clinit)
    local this : i64 = (jnew (deref jcid_TextFieldItemHelper) (deref jsize_TextFieldItemHelper))
    (TextFieldItemHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

