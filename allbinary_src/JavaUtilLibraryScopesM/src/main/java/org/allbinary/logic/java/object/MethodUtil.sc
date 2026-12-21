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
# jclass MethodUtil extends Object
global MethodUtil__sinit = 0:i64
# jsig MethodUtil__clinit -> i64
fn MethodUtil__clinit ()
    returning i64
    if ((deref MethodUtil__sinit) != 0:i64)
        return 0:i64
    MethodUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MethodUtil__initFields i64 -> i64
fn MethodUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MethodUtil__init_0 i64 -> i64
fn MethodUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MethodUtil__initFields this)
    return 0:i64
# jsig MethodUtil__new_0 -> i64
fn MethodUtil__new_0 ()
    returning i64
    (MethodUtil__clinit)
    local this : i64 = (jnew (deref jcid_MethodUtil) (deref jsize_MethodUtil))
    (MethodUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MethodUtil__s_viewAll_2__pOS i64 i64 -> i64
fn MethodUtil__s_viewAll_2__pOS (p_myClass p_lineBreak)
    returning i64
    let p_myClass = (jI p_myClass)
    let p_lineBreak = (jI p_lineBreak)
    (MethodUtil__clinit)
    local l_myClass : i64 = p_myClass
    local l_lineBreak : i64 = p_lineBreak
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_method : i64 = (jm_getMethods_0 (deref l_myClass))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Methods: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67170 : bool = true
    loop ()
        if (not (deref jfirst_N67170))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67170 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_method))))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getReturnType_0 (jr_aget (deref l_method) (deref l_index)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_aget (deref l_method) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "("))
        if ((deref jexc) != 0:i64)
            break;
        (ParamsUtil__s_viewParams_1__hU (jm_getParameterTypes_0 (jr_aget (deref l_method) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str ")"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

