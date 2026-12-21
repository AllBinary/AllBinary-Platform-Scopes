# Generated Code Do Not Modify
# jpackage org.allbinary.business.advertisement
# jclass GameAdStateFactory extends Object implements GameAdStateFactoryInterface
# jfield GameAdStateFactory gameAdStateArray gameAdState
global GameAdStateFactory__sinit = 0:i64
global GameAdStateFactory__sv_instance = 0:i64
# jsig GameAdStateFactory__sget_instance -> i64
fn GameAdStateFactory__sget_instance ()
    returning i64
    (GameAdStateFactory__clinit)
    return (deref GameAdStateFactory__sv_instance)
# jsig GameAdStateFactory__sset_instance i64 -> i64
fn GameAdStateFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameAdStateFactory__clinit)
    GameAdStateFactory__sv_instance = v
    return v
# jsig GameAdStateFactory__clinit -> i64
fn GameAdStateFactory__clinit ()
    returning i64
    if ((deref GameAdStateFactory__sinit) != 0:i64)
        return 0:i64
    GameAdStateFactory__sinit = 1:i64
    (Object__clinit)
    GameAdStateFactory__sv_instance = (GameAdStateFactory__new_0)
    return 0:i64
# jsig GameAdStateFactory__initFields i64 -> i64
fn GameAdStateFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameAdStateFactory__uset_gameAdStateArray this (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (GameAdState__new_1 (AppNameLicensingAdConfiguration__new_0))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameAdStateFactory__uset_gameAdState this (jr_aget (GameAdStateFactory__uget_gameAdStateArray this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameAdStateFactory__init_0 i64 -> i64
fn GameAdStateFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameAdStateFactory__initFields this)
# jsig GameAdStateFactory__new_0 -> i64
fn GameAdStateFactory__new_0 ()
    returning i64
    (GameAdStateFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameAdStateFactory) (deref jsize_GameAdStateFactory))
    (GameAdStateFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameAdStateFactory__s_getInstance_0 -> i64
fn GameAdStateFactory__s_getInstance_0 ()
    returning i64
    (GameAdStateFactory__clinit)
    return (GameAdStateFactory__sget_instance)
# jsig GameAdStateFactory__m_getCurrentInstance_0 i64 -> i64
fn GameAdStateFactory__m_getCurrentInstance_0 (this)
    returning i64
    let this = (jI this)
    return (GameAdStateFactory__uget_gameAdState this)
# jsig GameAdStateFactory__m_getInstanceForApp_1__pO__xSoftwareInformation i64 i64 -> i64
fn GameAdStateFactory__m_getInstanceForApp_1__pO__xSoftwareInformation (this p_softwareInformation)
    returning i64
    let this = (jI this)
    let p_softwareInformation = (jI p_softwareInformation)
    local l_softwareInformation : i64 = p_softwareInformation
    (GameAdStateFactory__uset_gameAdState this (jr_aget (GameAdStateFactory__uget_gameAdStateArray this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_aget (GameAdStateFactory__uget_gameAdStateArray this) 0:i64)
# jsig GameAdStateFactory__m_isEnabled_0 i64 -> i64
fn GameAdStateFactory__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

