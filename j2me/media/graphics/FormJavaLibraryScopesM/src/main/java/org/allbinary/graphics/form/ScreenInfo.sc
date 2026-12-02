# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form
# jclass ScreenInfo extends Object
# jfield ScreenInfo SMALL_WIDTH SMALL_HEIGHT MEDIUM_WIDTH MEDIUM_HEIGHT
global ScreenInfo__sinit = 0:i64
global ScreenInfo__sv_instance = 0:i64
# jsig ScreenInfo__sget_instance -> i64
fn ScreenInfo__sget_instance ()
    returning i64
    (ScreenInfo__clinit)
    return (deref ScreenInfo__sv_instance)
# jsig ScreenInfo__sset_instance i64 -> i64
fn ScreenInfo__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScreenInfo__clinit)
    ScreenInfo__sv_instance = v
    return v
# jsig ScreenInfo__clinit -> i64
fn ScreenInfo__clinit ()
    returning i64
    if ((deref ScreenInfo__sinit) != 0:i64)
        return 0:i64
    ScreenInfo__sinit = 1:i64
    (Object__clinit)
    ScreenInfo__sv_instance = (ScreenInfo__new_0)
    return 0:i64
# jsig ScreenInfo__initFields i64 -> i64
fn ScreenInfo__initFields (this)
    returning i64
    let this = (jI this)
    (ScreenInfo__uset_SMALL_WIDTH this 320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenInfo__uset_SMALL_HEIGHT this 240:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenInfo__uset_MEDIUM_WIDTH this 800:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenInfo__uset_MEDIUM_HEIGHT this 600:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScreenInfo__init_0 i64 -> i64
fn ScreenInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScreenInfo__initFields this)
# jsig ScreenInfo__new_0 -> i64
fn ScreenInfo__new_0 ()
    returning i64
    (ScreenInfo__clinit)
    local this : i64 = (jnew (deref jcid_ScreenInfo) (deref jsize_ScreenInfo))
    (ScreenInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenInfo__s_getInstance_0 -> i64
fn ScreenInfo__s_getInstance_0 ()
    returning i64
    (ScreenInfo__clinit)
    return (ScreenInfo__sget_instance)

