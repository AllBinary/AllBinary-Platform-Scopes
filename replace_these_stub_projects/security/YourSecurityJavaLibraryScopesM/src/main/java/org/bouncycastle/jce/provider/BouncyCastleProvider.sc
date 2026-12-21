# Generated Code Do Not Modify
# jpackage org.bouncycastle.jce.provider
# jclass BouncyCastleProvider extends Provider
global BouncyCastleProvider__sinit = 0:i64
global BouncyCastleProvider__sv_info = 0:i64
# jsig BouncyCastleProvider__sget_info -> i64
fn BouncyCastleProvider__sget_info ()
    returning i64
    (BouncyCastleProvider__clinit)
    return (deref BouncyCastleProvider__sv_info)
# jsig BouncyCastleProvider__sset_info i64 -> i64
fn BouncyCastleProvider__sset_info (v)
    returning i64
    let v = (jI v)
    (BouncyCastleProvider__clinit)
    BouncyCastleProvider__sv_info = v
    return v
global BouncyCastleProvider__sv_PROVIDER_NAME = 0:i64
# jsig BouncyCastleProvider__sget_PROVIDER_NAME -> i64
fn BouncyCastleProvider__sget_PROVIDER_NAME ()
    returning i64
    (BouncyCastleProvider__clinit)
    return (deref BouncyCastleProvider__sv_PROVIDER_NAME)
# jsig BouncyCastleProvider__sset_PROVIDER_NAME i64 -> i64
fn BouncyCastleProvider__sset_PROVIDER_NAME (v)
    returning i64
    let v = (jI v)
    (BouncyCastleProvider__clinit)
    BouncyCastleProvider__sv_PROVIDER_NAME = v
    return v
# jsig BouncyCastleProvider__clinit -> i64
fn BouncyCastleProvider__clinit ()
    returning i64
    if ((deref BouncyCastleProvider__sinit) != 0:i64)
        return 0:i64
    BouncyCastleProvider__sinit = 1:i64
    (Provider__clinit)
    BouncyCastleProvider__sv_info = (jr_str "BouncyCastle Security Provider v1.41")
    BouncyCastleProvider__sv_PROVIDER_NAME = (jr_str "BC")
    return 0:i64
# jsig BouncyCastleProvider__initFields i64 -> i64
fn BouncyCastleProvider__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BouncyCastleProvider__init_0 i64 -> i64
fn BouncyCastleProvider__init_0 (this)
    returning i64
    let this = (jI this)
    (Provider__init_3 this (BouncyCastleProvider__sget_PROVIDER_NAME) (jd (bitcast 4609028894647239311:i64 f64)) (BouncyCastleProvider__sget_info))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BouncyCastleProvider__initFields this)
    return 0:i64
# jsig BouncyCastleProvider__new_0 -> i64
fn BouncyCastleProvider__new_0 ()
    returning i64
    (BouncyCastleProvider__clinit)
    local this : i64 = (jnew (deref jcid_BouncyCastleProvider) (deref jsize_BouncyCastleProvider))
    (BouncyCastleProvider__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BouncyCastleProvider__m_setParameter_2__pSO__xString_Any i64 i64 i64 -> i64
fn BouncyCastleProvider__m_setParameter_2__pSO__xString_Any (this p_parameterName p_parameter)
    returning i64
    let this = (jI this)
    let p_parameterName = (jI p_parameterName)
    let p_parameter = (jI p_parameter)
    local l_parameterName : i64 = p_parameterName
    local l_parameter : i64 = p_parameter
    return 0:i64

