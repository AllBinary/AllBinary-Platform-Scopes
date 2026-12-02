# Generated Code Do Not Modify
# jpackage org.osgi.framework
# jclass InvalidSyntaxException extends Exception
global InvalidSyntaxException__sinit = 0:i64
# jsig InvalidSyntaxException__clinit -> i64
fn InvalidSyntaxException__clinit ()
    returning i64
    if ((deref InvalidSyntaxException__sinit) != 0:i64)
        return 0:i64
    InvalidSyntaxException__sinit = 1:i64
    (Exception__clinit)
    return 0:i64
# jsig InvalidSyntaxException__initFields i64 -> i64
fn InvalidSyntaxException__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InvalidSyntaxException__init_0 i64 -> i64
fn InvalidSyntaxException__init_0 (this)
    returning i64
    let this = (jI this)
    (Exception__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InvalidSyntaxException__initFields this)
# jsig InvalidSyntaxException__new_0 -> i64
fn InvalidSyntaxException__new_0 ()
    returning i64
    (InvalidSyntaxException__clinit)
    local this : i64 = (jnew (deref jcid_InvalidSyntaxException) (deref jsize_InvalidSyntaxException))
    (InvalidSyntaxException__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

