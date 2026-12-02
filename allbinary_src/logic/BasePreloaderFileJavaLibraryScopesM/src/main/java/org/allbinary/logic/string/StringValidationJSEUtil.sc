#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.string
# jclass StringValidationJSEUtil extends Object
global StringValidationJSEUtil__sinit = 0:i64
# jsig StringValidationJSEUtil__clinit -> i64
fn StringValidationJSEUtil__clinit ()
    returning i64
    if ((deref StringValidationJSEUtil__sinit) != 0:i64)
        return 0:i64
    StringValidationJSEUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StringValidationJSEUtil__initFields i64 -> i64
fn StringValidationJSEUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StringValidationJSEUtil__init_0 i64 -> i64
fn StringValidationJSEUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringValidationJSEUtil__initFields this)
    return 0:i64
# jsig StringValidationJSEUtil__new_0 -> i64
fn StringValidationJSEUtil__new_0 ()
    returning i64
    (StringValidationJSEUtil__clinit)
    local this : i64 = (jnew (deref jcid_StringValidationJSEUtil) (deref jsize_StringValidationJSEUtil))
    (StringValidationJSEUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StringValidationJSEUtil__s_isBlank_1__pS i64 -> i64
fn StringValidationJSEUtil__s_isBlank_1__pS (p_string)
    returning i64
    let p_string = (jI p_string)
    (StringValidationJSEUtil__clinit)
    local l_string : i64 = p_string
    local l_len : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N66168 : bool = true
    loop ()
        if (not (deref jfirst_N66168))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N66168 = false
        if (not (jt (jb ((deref l_i) < (deref l_len)))))
            break;
        local l_c : i64 = (jm_charAt_1__hI (deref l_string) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((Character__s_isWhitespace_1__hC (deref l_c)) == 0:i64)))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64

