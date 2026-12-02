# Generated Code Do Not Modify
# jpackage org.allbinary.logic.control.crypt
# jclass SuperCrypt extends Object
global SuperCrypt__sinit = 0:i64
global SuperCrypt__sv_KEYMAX = 0:i64
# jsig SuperCrypt__sget_KEYMAX -> i64
fn SuperCrypt__sget_KEYMAX ()
    returning i64
    (SuperCrypt__clinit)
    return (deref SuperCrypt__sv_KEYMAX)
# jsig SuperCrypt__sset_KEYMAX i64 -> i64
fn SuperCrypt__sset_KEYMAX (v)
    returning i64
    let v = (jI v)
    (SuperCrypt__clinit)
    SuperCrypt__sv_KEYMAX = v
    return v
# jsig SuperCrypt__clinit -> i64
fn SuperCrypt__clinit ()
    returning i64
    if ((deref SuperCrypt__sinit) != 0:i64)
        return 0:i64
    SuperCrypt__sinit = 1:i64
    (Object__clinit)
    SuperCrypt__sv_KEYMAX = 0:i64
    return 0:i64
# jsig SuperCrypt__initFields i64 -> i64
fn SuperCrypt__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SuperCrypt__init_1 i64 i64 -> i64
fn SuperCrypt__init_1 (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SuperCrypt__initFields this)
    return 0:i64
# jsig SuperCrypt__new_1 i64 -> i64
fn SuperCrypt__new_1 (p_key)
    returning i64
    let p_key = (jI p_key)
    (SuperCrypt__clinit)
    local this : i64 = (jnew (deref jcid_SuperCrypt) (deref jsize_SuperCrypt))
    (SuperCrypt__init_1 (deref this) p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SuperCrypt__m_encrypt_1__pS i64 i64 -> i64
fn SuperCrypt__m_encrypt_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig SuperCrypt__m_decrypt_1__pS i64 i64 -> i64
fn SuperCrypt__m_decrypt_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64

