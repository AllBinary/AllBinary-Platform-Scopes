# Generated Code Do Not Modify
# jclass BooleanTest extends Object
global BooleanTest__sinit = 0:i64
# jsig BooleanTest__clinit -> i64
fn BooleanTest__clinit ()
    returning i64
    if ((deref BooleanTest__sinit) != 0:i64)
        return 0:i64
    BooleanTest__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BooleanTest__initFields i64 -> i64
fn BooleanTest__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BooleanTest__init_0 i64 -> i64
fn BooleanTest__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BooleanTest__initFields this)
# jsig BooleanTest__new_0 -> i64
fn BooleanTest__new_0 ()
    returning i64
    (BooleanTest__clinit)
    local this : i64 = (jnew (deref jcid_BooleanTest) (deref jsize_BooleanTest))
    (BooleanTest__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

