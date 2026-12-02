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
# jclass ConstructorUtil extends Object
global ConstructorUtil__sinit = 0:i64
# jsig ConstructorUtil__clinit -> i64
fn ConstructorUtil__clinit ()
    returning i64
    if ((deref ConstructorUtil__sinit) != 0:i64)
        return 0:i64
    ConstructorUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ConstructorUtil__initFields i64 -> i64
fn ConstructorUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ConstructorUtil__init_0 i64 -> i64
fn ConstructorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ConstructorUtil__initFields this)
    return 0:i64
# jsig ConstructorUtil__new_0 -> i64
fn ConstructorUtil__new_0 ()
    returning i64
    (ConstructorUtil__clinit)
    local this : i64 = (jnew (deref jcid_ConstructorUtil) (deref jsize_ConstructorUtil))
    (ConstructorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ConstructorUtil__s_viewAll_2__pOS i64 i64 -> i64
fn ConstructorUtil__s_viewAll_2__pOS (p_myClass p_lineBreak)
    returning i64
    let p_myClass = (jI p_myClass)
    let p_lineBreak = (jI p_lineBreak)
    (ConstructorUtil__clinit)
    local l_myClass : i64 = p_myClass
    local l_lineBreak : i64 = p_lineBreak
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_constructor : i64 = (jm_getConstructors_0 (deref l_myClass))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Constructors: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66843 : bool = true
    loop ()
        if (not (deref jfirst_N66843))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66843 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_constructor))))))
            break;
        (jm_append_1__hU (deref l_stringBuffer) (ConstructorUtil__s_view_2__hOS (jr_aget (deref l_constructor) (deref l_index)) (deref l_lineBreak)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig ConstructorUtil__s_view_2__pOS i64 i64 -> i64
fn ConstructorUtil__s_view_2__pOS (p_constructor p_lineBreak)
    returning i64
    let p_constructor = (jI p_constructor)
    let p_lineBreak = (jI p_lineBreak)
    (ConstructorUtil__clinit)
    local l_constructor : i64 = p_constructor
    local l_lineBreak : i64 = p_lineBreak
    if (jt (jb ((deref l_constructor) != 0:i64)))
        local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_constructor)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_classes : i64 = (jm_getParameterTypes_0 (deref l_constructor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N67322 : bool = true
        loop ()
            if (not (deref jfirst_N67322))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N67322 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_classes))))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_aget (deref l_classes) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLON (deref l_commonSeps)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (deref l_stringBuffer))
    else
        return (jr_str "Constructor Null")

