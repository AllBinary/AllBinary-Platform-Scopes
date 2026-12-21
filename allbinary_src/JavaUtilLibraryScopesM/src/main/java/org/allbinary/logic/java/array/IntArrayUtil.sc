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
# jpackage org.allbinary.logic.java.array
# jclass IntArrayUtil extends Object
global IntArrayUtil__sinit = 0:i64
# jsig IntArrayUtil__clinit -> i64
fn IntArrayUtil__clinit ()
    returning i64
    if ((deref IntArrayUtil__sinit) != 0:i64)
        return 0:i64
    IntArrayUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig IntArrayUtil__initFields i64 -> i64
fn IntArrayUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IntArrayUtil__init_0 i64 -> i64
fn IntArrayUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IntArrayUtil__initFields this)
    return 0:i64
# jsig IntArrayUtil__new_0 -> i64
fn IntArrayUtil__new_0 ()
    returning i64
    (IntArrayUtil__clinit)
    local this : i64 = (jnew (deref jcid_IntArrayUtil) (deref jsize_IntArrayUtil))
    (IntArrayUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IntArrayUtil__s_toString_1__pA__xintA i64 -> i64
fn IntArrayUtil__s_toString_1__pA__xintA (p_array)
    returning i64
    let p_array = (jI p_array)
    (IntArrayUtil__clinit)
    local l_array : i64 = p_array
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66099 : bool = true
    loop ()
        if (not (deref jfirst_N66099))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66099 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_array))))))
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (deref l_array) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (jr_alen (deref l_array)))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ", "))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig IntArrayUtil__s_toString_1__pA__xintAA i64 -> i64
fn IntArrayUtil__s_toString_1__pA__xintAA (p_array)
    returning i64
    let p_array = (jI p_array)
    (IntArrayUtil__clinit)
    local l_array : i64 = p_array
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66405 : bool = true
    loop ()
        if (not (deref jfirst_N66405))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66405 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_array))))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "{"))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N66440 : bool = true
        loop ()
            if (not (deref jfirst_N66440))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N66440 = false
            if (not (jt (jb ((deref l_index2) < (jr_alen (jr_aget (deref l_array) (deref l_index)))))))
                break;
            (jm_appendint_1__hU (deref l_stringBuffer) (ji (jr_aget (jr_aget (deref l_array) (deref l_index)) (deref l_index2))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index2) < (ji ((jr_alen (jr_aget (deref l_array) (deref l_index))) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str ", "))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "}"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ji ((jr_alen (deref l_array)) - 1:i64)))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ", \x0A"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig IntArrayUtil__s_toString_1__pA__xintAAA i64 -> i64
fn IntArrayUtil__s_toString_1__pA__xintAAA (p_array)
    returning i64
    let p_array = (jI p_array)
    (IntArrayUtil__clinit)
    local l_array : i64 = p_array
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66973 : bool = true
    loop ()
        if (not (deref jfirst_N66973))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66973 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_array))))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "{"))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N67008 : bool = true
        loop ()
            if (not (deref jfirst_N67008))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N67008 = false
            if (not (jt (jb ((deref l_index2) < (jr_alen (jr_aget (deref l_array) (deref l_index)))))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "{"))
            if ((deref jexc) != 0:i64)
                break;
            local l_index3 : i64 = 0:i64
            local jfirst_N67043 : bool = true
            loop ()
                if (not (deref jfirst_N67043))
                    l_index3 = (ji ((deref l_index3) + 1:i64))
                    _;
                jfirst_N67043 = false
                if (not (jt (jb ((deref l_index3) < (jr_alen (jr_aget (jr_aget (deref l_array) (deref l_index)) (deref l_index2)))))))
                    break;
                (jm_appendint_1__hU (deref l_stringBuffer) (ji (jr_aget (jr_aget (jr_aget (deref l_array) (deref l_index)) (deref l_index2)) (deref l_index3))))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_index3) < (ji ((jr_alen (jr_aget (jr_aget (deref l_array) (deref l_index)) (deref l_index2))) - 1:i64)))))
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str ", "))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "}"))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index2) < (ji ((jr_alen (jr_aget (deref l_array) (deref l_index))) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str ", "))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "}"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ji ((jr_alen (deref l_array)) - 1:i64)))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ", \x0A"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

