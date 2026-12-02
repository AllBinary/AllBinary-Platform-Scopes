# Generated Code Do Not Modify
# jpackage org.allbinary.game.input
# jclass ActivityFractureControllerUtilFactory extends Object
global ActivityFractureControllerUtilFactory__sinit = 0:i64
# jsig ActivityFractureControllerUtilFactory__clinit -> i64
fn ActivityFractureControllerUtilFactory__clinit ()
    returning i64
    if ((deref ActivityFractureControllerUtilFactory__sinit) != 0:i64)
        return 0:i64
    ActivityFractureControllerUtilFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ActivityFractureControllerUtilFactory__initFields i64 -> i64
fn ActivityFractureControllerUtilFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActivityFractureControllerUtilFactory__init_0 i64 -> i64
fn ActivityFractureControllerUtilFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ActivityFractureControllerUtilFactory__initFields this)
# jsig ActivityFractureControllerUtilFactory__new_0 -> i64
fn ActivityFractureControllerUtilFactory__new_0 ()
    returning i64
    (ActivityFractureControllerUtilFactory__clinit)
    local this : i64 = (jnew (deref jcid_ActivityFractureControllerUtilFactory) (deref jsize_ActivityFractureControllerUtilFactory))
    (ActivityFractureControllerUtilFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActivityFractureControllerUtilFactory__s_getInstance_0 -> i64
fn ActivityFractureControllerUtilFactory__s_getInstance_0 ()
    returning i64
    (ActivityFractureControllerUtilFactory__clinit)
    local l_SDK_VERSION : i64 = (jm_getVersion_0 (AndroidInfoFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_SDK_VERSION) <= 8:i64)))
        return (AndroidAPI1KeyFactory__s_getInstance_0)
    else
        if (jt (jb ((deref l_SDK_VERSION) <= 11:i64)))
            return (AndroidAPI9KeyFactory__s_getInstance_0)
        else
            return (AndroidAPI12KeyFactory__s_getAPI12Instance_0)

