# Generated Code Do Not Modify
# jpackage org.osgi.framework
# jinterface Constants
global Constants__sinit = 0:i64
global Constants__sv_BUNDLE_SYMBOLICNAME = 0:i64
# jsig Constants__sget_BUNDLE_SYMBOLICNAME -> i64
fn Constants__sget_BUNDLE_SYMBOLICNAME ()
    returning i64
    (Constants__clinit)
    return (deref Constants__sv_BUNDLE_SYMBOLICNAME)
# jsig Constants__sset_BUNDLE_SYMBOLICNAME i64 -> i64
fn Constants__sset_BUNDLE_SYMBOLICNAME (v)
    returning i64
    let v = (jI v)
    (Constants__clinit)
    Constants__sv_BUNDLE_SYMBOLICNAME = v
    return v
# jsig Constants__clinit -> i64
fn Constants__clinit ()
    returning i64
    if ((deref Constants__sinit) != 0:i64)
        return 0:i64
    Constants__sinit = 1:i64
    Constants__sv_BUNDLE_SYMBOLICNAME = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    return 0:i64

