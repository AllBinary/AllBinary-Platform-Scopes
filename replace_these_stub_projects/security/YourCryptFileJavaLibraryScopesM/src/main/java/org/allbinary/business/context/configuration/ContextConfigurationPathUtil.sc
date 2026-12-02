# Generated Code Do Not Modify
# jpackage org.allbinary.business.context.configuration
# jclass ContextConfigurationPathUtil extends Object
global ContextConfigurationPathUtil__sinit = 0:i64
# jsig ContextConfigurationPathUtil__clinit -> i64
fn ContextConfigurationPathUtil__clinit ()
    returning i64
    if ((deref ContextConfigurationPathUtil__sinit) != 0:i64)
        return 0:i64
    ContextConfigurationPathUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ContextConfigurationPathUtil__initFields i64 -> i64
fn ContextConfigurationPathUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ContextConfigurationPathUtil__init_0 i64 -> i64
fn ContextConfigurationPathUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ContextConfigurationPathUtil__initFields this)
# jsig ContextConfigurationPathUtil__new_0 -> i64
fn ContextConfigurationPathUtil__new_0 ()
    returning i64
    (ContextConfigurationPathUtil__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfigurationPathUtil) (deref jsize_ContextConfigurationPathUtil))
    (ContextConfigurationPathUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfigurationPathUtil__s_getAbFile_1__pS i64 -> i64
fn ContextConfigurationPathUtil__s_getAbFile_1__pS (p_contextName)
    returning i64
    let p_contextName = (jI p_contextName)
    (ContextConfigurationPathUtil__clinit)
    local l_contextName : i64 = p_contextName
    return 0:i64
# jsig ContextConfigurationPathUtil__s_getAbPath_1__pS i64 -> i64
fn ContextConfigurationPathUtil__s_getAbPath_1__pS (p_contextName)
    returning i64
    let p_contextName = (jI p_contextName)
    (ContextConfigurationPathUtil__clinit)
    local l_contextName : i64 = p_contextName
    return 0:i64
# jsig ContextConfigurationPathUtil__s_getPath_0 -> i64
fn ContextConfigurationPathUtil__s_getPath_0 ()
    returning i64
    (ContextConfigurationPathUtil__clinit)
    return 0:i64
# jsig ContextConfigurationPathUtil__s_getFileName_1__pS i64 -> i64
fn ContextConfigurationPathUtil__s_getFileName_1__pS (p_contextName)
    returning i64
    let p_contextName = (jI p_contextName)
    (ContextConfigurationPathUtil__clinit)
    local l_contextName : i64 = p_contextName
    return 0:i64

