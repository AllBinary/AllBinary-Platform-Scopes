# Generated Code Do Not Modify
# jpackage org.osgi.framework
# jclass BundleException extends Exception
global BundleException__sinit = 0:i64
# jsig BundleException__clinit -> i64
fn BundleException__clinit ()
    returning i64
    if ((deref BundleException__sinit) != 0:i64)
        return 0:i64
    BundleException__sinit = 1:i64
    (Exception__clinit)
    return 0:i64
# jsig BundleException__initFields i64 -> i64
fn BundleException__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BundleException__init_0 i64 -> i64
fn BundleException__init_0 (this)
    returning i64
    let this = (jI this)
    (Exception__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BundleException__initFields this)
# jsig BundleException__new_0 -> i64
fn BundleException__new_0 ()
    returning i64
    (BundleException__clinit)
    local this : i64 = (jnew (deref jcid_BundleException) (deref jsize_BundleException))
    (BundleException__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

