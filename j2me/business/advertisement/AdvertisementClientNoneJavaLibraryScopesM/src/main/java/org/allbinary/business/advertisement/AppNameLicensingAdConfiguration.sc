# Generated Code Do Not Modify
# jpackage org.allbinary.business.advertisement
# jclass AppNameLicensingAdConfiguration extends AdConfiguration
global AppNameLicensingAdConfiguration__sinit = 0:i64
# jsig AppNameLicensingAdConfiguration__clinit -> i64
fn AppNameLicensingAdConfiguration__clinit ()
    returning i64
    if ((deref AppNameLicensingAdConfiguration__sinit) != 0:i64)
        return 0:i64
    AppNameLicensingAdConfiguration__sinit = 1:i64
    (AdConfiguration__clinit)
    return 0:i64
# jsig AppNameLicensingAdConfiguration__initFields i64 -> i64
fn AppNameLicensingAdConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AppNameLicensingAdConfiguration__init_0 i64 -> i64
fn AppNameLicensingAdConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (AdConfiguration__init_1 this (do (let ja1 = (jr_newArray 3:i64)) (jr_aput ja1 0:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) (jr_aput ja1 1:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) (jr_aput ja1 2:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AppNameLicensingAdConfiguration__initFields this)
    return 0:i64
# jsig AppNameLicensingAdConfiguration__new_0 -> i64
fn AppNameLicensingAdConfiguration__new_0 ()
    returning i64
    (AppNameLicensingAdConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_AppNameLicensingAdConfiguration) (deref jsize_AppNameLicensingAdConfiguration))
    (AppNameLicensingAdConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

