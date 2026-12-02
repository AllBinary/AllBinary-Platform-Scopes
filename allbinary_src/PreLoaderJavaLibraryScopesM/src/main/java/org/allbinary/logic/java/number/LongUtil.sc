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
# jpackage org.allbinary.logic.java.number
# jclass LongUtil extends Object
global LongUtil__sinit = 0:i64
# jsig LongUtil__clinit -> i64
fn LongUtil__clinit ()
    returning i64
    if ((deref LongUtil__sinit) != 0:i64)
        return 0:i64
    LongUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LongUtil__initFields i64 -> i64
fn LongUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LongUtil__init_0 i64 -> i64
fn LongUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LongUtil__initFields this)
    return 0:i64
# jsig LongUtil__new_0 -> i64
fn LongUtil__new_0 ()
    returning i64
    (LongUtil__clinit)
    local this : i64 = (jnew (deref jcid_LongUtil) (deref jsize_LongUtil))
    (LongUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LongUtil__s_fillIn_1__pS i64 -> i64
fn LongUtil__s_fillIn_1__pS (p_end)
    returning i64
    let p_end = (jI p_end)
    (LongUtil__clinit)
    local l_end : i64 = p_end
    local l_frameStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_length_0 (deref l_frameStringBuffer)) < (LongData__sget_MAX_LONG_LENGTH))))
        local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (ji ((LongData__sget_MAX_LONG_LENGTH) - (jm_length_0 (deref l_frameStringBuffer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N66401 : bool = true
        loop ()
            if (not (deref jfirst_N66401))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N66401 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_append_1__hS (deref l_frameStringBuffer) (jgetf_ZERO (deref l_commonPhoneStrings)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_frameStringBuffer) (deref l_end))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_frameStringBuffer))

