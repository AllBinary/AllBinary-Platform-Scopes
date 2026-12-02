# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form
# jclass CustomScreen extends CustomDisplayable
global CustomScreen__sinit = 0:i64
# jsig CustomScreen__clinit -> i64
fn CustomScreen__clinit ()
    returning i64
    if ((deref CustomScreen__sinit) != 0:i64)
        return 0:i64
    CustomScreen__sinit = 1:i64
    (CustomDisplayable__clinit)
    return 0:i64
# jsig CustomScreen__initFields i64 -> i64
fn CustomScreen__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomScreen__init_0 i64 -> i64
fn CustomScreen__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomDisplayable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomScreen__initFields this)
# jsig CustomScreen__new_0 -> i64
fn CustomScreen__new_0 ()
    returning i64
    (CustomScreen__clinit)
    local this : i64 = (jnew (deref jcid_CustomScreen) (deref jsize_CustomScreen))
    (CustomScreen__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

