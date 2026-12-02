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
# jpackage org.allbinary.logic.java.anyType
# jclass ParamsUtil extends Object
global ParamsUtil__sinit = 0:i64
# jsig ParamsUtil__clinit -> i64
fn ParamsUtil__clinit ()
    returning i64
    if ((deref ParamsUtil__sinit) != 0:i64)
        return 0:i64
    ParamsUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ParamsUtil__initFields i64 -> i64
fn ParamsUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ParamsUtil__init_0 i64 -> i64
fn ParamsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ParamsUtil__initFields this)
    return 0:i64
# jsig ParamsUtil__new_0 -> i64
fn ParamsUtil__new_0 ()
    returning i64
    (ParamsUtil__clinit)
    local this : i64 = (jnew (deref jcid_ParamsUtil) (deref jsize_ParamsUtil))
    (ParamsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ParamsUtil__s_viewParams_1__pA i64 -> i64
fn ParamsUtil__s_viewParams_1__pA (p_params)
    returning i64
    let p_params = (jI p_params)
    (ParamsUtil__clinit)
    local l_params : i64 = p_params
    if (jt (jb ((deref l_params) != 0:i64)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N66550 : bool = true
        loop ()
            if (not (deref jfirst_N66550))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N66550 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_params))))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_aget (deref l_params) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (deref l_stringBuffer))
    else
        return (jr_str "Params Null")

