# Generated Code Do Not Modify
# jpackage org.allbinary
# jclass KotlinUtil extends Object
global KotlinUtil__sinit = 0:i64
# jsig KotlinUtil__clinit -> i64
fn KotlinUtil__clinit ()
    returning i64
    if ((deref KotlinUtil__sinit) != 0:i64)
        return 0:i64
    KotlinUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig KotlinUtil__initFields i64 -> i64
fn KotlinUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KotlinUtil__init_0 i64 -> i64
fn KotlinUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (KotlinUtil__initFields this)
# jsig KotlinUtil__new_0 -> i64
fn KotlinUtil__new_0 ()
    returning i64
    (KotlinUtil__clinit)
    local this : i64 = (jnew (deref jcid_KotlinUtil) (deref jsize_KotlinUtil))
    (KotlinUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KotlinUtil__s_isKotlin_0 -> i64
fn KotlinUtil__s_isKotlin_0 ()
    returning i64
    (KotlinUtil__clinit)
    return 0:i64
# jsig KotlinUtil__s_getShortName_0 -> i64
fn KotlinUtil__s_getShortName_0 ()
    returning i64
    (KotlinUtil__clinit)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

