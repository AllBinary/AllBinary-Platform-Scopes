# Generated Code Do Not Modify
# jpackage org.allbinary.game.input
# jclass AndroidGameKey extends Input
global AndroidGameKey__sinit = 0:i64
# jsig AndroidGameKey__clinit -> i64
fn AndroidGameKey__clinit ()
    returning i64
    if ((deref AndroidGameKey__sinit) != 0:i64)
        return 0:i64
    AndroidGameKey__sinit = 1:i64
    (Input__clinit)
    return 0:i64
# jsig AndroidGameKey__initFields i64 -> i64
fn AndroidGameKey__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidGameKey__init_2 i64 i64 i64 -> i64
fn AndroidGameKey__init_2 (this p_keyCode p_name)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_name = (jI p_name)
    local l_keyCode : i64 = p_keyCode
    local l_name : i64 = p_name
    (Input__init_2 this (deref l_keyCode) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidGameKey__initFields this)
    local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jgetf_inputIntegerArray (deref l_inputFactory)) (jm_getId_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidGameKey__new_2 i64 i64 -> i64
fn AndroidGameKey__new_2 (p_keyCode p_name)
    returning i64
    let p_keyCode = (jI p_keyCode)
    let p_name = (jI p_name)
    (AndroidGameKey__clinit)
    local this : i64 = (jnew (deref jcid_AndroidGameKey) (deref jsize_AndroidGameKey))
    (AndroidGameKey__init_2 (deref this) p_keyCode p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidGameKey__m_toString_0 i64 -> i64
fn AndroidGameKey__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_str "AndroidGameKey: ") (Input__m_toString_0 this))
# jsig AndroidGameKey__s_getString_1__pI i64 -> i64
fn AndroidGameKey__s_getString_1__pI (p_keyCode)
    returning i64
    let p_keyCode = (jI p_keyCode)
    (AndroidGameKey__clinit)
    local l_keyCode : i64 = p_keyCode
    local l_input : i64 = (jm_getInstanceById_1__hI (InputFactory__s_getInstance_0) (deref l_keyCode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_input) != 0:i64)))
        return (jm_getName_0 (deref l_input))
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

