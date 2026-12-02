# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form
# jclass CustomDisplayable extends Object
global CustomDisplayable__sinit = 0:i64
# jsig CustomDisplayable__clinit -> i64
fn CustomDisplayable__clinit ()
    returning i64
    if ((deref CustomDisplayable__sinit) != 0:i64)
        return 0:i64
    CustomDisplayable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CustomDisplayable__initFields i64 -> i64
fn CustomDisplayable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomDisplayable__init_0 i64 -> i64
fn CustomDisplayable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomDisplayable__initFields this)
# jsig CustomDisplayable__new_0 -> i64
fn CustomDisplayable__new_0 ()
    returning i64
    (CustomDisplayable__clinit)
    local this : i64 = (jnew (deref jcid_CustomDisplayable) (deref jsize_CustomDisplayable))
    (CustomDisplayable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomDisplayable__m_setTitle_1__pS i64 i64 -> i64
fn CustomDisplayable__m_setTitle_1__pS (this p_title)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    local l_title : i64 = p_title
    return 0:i64

