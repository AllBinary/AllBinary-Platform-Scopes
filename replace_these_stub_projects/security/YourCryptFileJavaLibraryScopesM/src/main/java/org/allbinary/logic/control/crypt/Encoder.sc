# Generated Code Do Not Modify
# jpackage org.allbinary.logic.control.crypt
# jclass Encoder extends Object
global Encoder__sinit = 0:i64
# jsig Encoder__clinit -> i64
fn Encoder__clinit ()
    returning i64
    if ((deref Encoder__sinit) != 0:i64)
        return 0:i64
    Encoder__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Encoder__initFields i64 -> i64
fn Encoder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Encoder__init_0 i64 -> i64
fn Encoder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Encoder__initFields this)
    return 0:i64
# jsig Encoder__new_0 -> i64
fn Encoder__new_0 ()
    returning i64
    (Encoder__clinit)
    local this : i64 = (jnew (deref jcid_Encoder) (deref jsize_Encoder))
    (Encoder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Encoder__s_encode_1__pA i64 -> i64
fn Encoder__s_encode_1__pA (p_value)
    returning i64
    let p_value = (jI p_value)
    (Encoder__clinit)
    local l_value : i64 = p_value
    return 0:i64
# jsig Encoder__s_decode_1__pS i64 -> i64
fn Encoder__s_decode_1__pS (p_value)
    returning i64
    let p_value = (jI p_value)
    (Encoder__clinit)
    local l_value : i64 = p_value
    return 0:i64

