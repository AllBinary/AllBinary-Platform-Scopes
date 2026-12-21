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
# jpackage org.allbinary.logic.java.anyType.clazz
# jclass ClassUtil extends Object
global ClassUtil__sinit = 0:i64
# jsig ClassUtil__clinit -> i64
fn ClassUtil__clinit ()
    returning i64
    if ((deref ClassUtil__sinit) != 0:i64)
        return 0:i64
    ClassUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ClassUtil__initFields i64 -> i64
fn ClassUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ClassUtil__init_0 i64 -> i64
fn ClassUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ClassUtil__initFields this)
    return 0:i64
# jsig ClassUtil__new_0 -> i64
fn ClassUtil__new_0 ()
    returning i64
    (ClassUtil__clinit)
    local this : i64 = (jnew (deref jcid_ClassUtil) (deref jsize_ClassUtil))
    (ClassUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ClassUtil__s_viewAll_2__pOS__xAny_String i64 i64 -> i64
fn ClassUtil__s_viewAll_2__pOS__xAny_String (p_anyType p_lineBreak)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_lineBreak = (jI p_lineBreak)
    (ClassUtil__clinit)
    local l_anyType : i64 = p_anyType
    local l_lineBreak : i64 = p_lineBreak
    if (jt (jb ((deref l_anyType) != 0:i64)))
        return (ClassUtil__s_viewAll_2__hUS (jr_classNameOf (deref l_anyType)) (deref l_lineBreak))
    else
        return (jr_str "Object Null")
# jsig ClassUtil__s_viewAll_2__pOS__xClass_String i64 i64 -> i64
fn ClassUtil__s_viewAll_2__pOS__xClass_String (p_myClass p_lineBreak)
    returning i64
    let p_myClass = (jI p_myClass)
    let p_lineBreak = (jI p_lineBreak)
    (ClassUtil__clinit)
    local l_myClass : i64 = p_myClass
    local l_lineBreak : i64 = p_lineBreak
    if (jt (jb ((deref l_myClass) != 0:i64)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_classes : i64 = (jm_getClasses_0 (deref l_myClass))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Class: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_myClass)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " uses "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jr_alen (deref l_classes)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " other classes"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Classes: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N67262 : bool = true
        loop ()
            if (not (deref jfirst_N67262))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N67262 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_classes))))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Class: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_aget (deref l_classes) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hU (deref l_stringBuffer) (InterfaceUtil__s_viewAll_2__hOS__xClass_String (deref l_myClass) (deref l_lineBreak)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hU (deref l_stringBuffer) (ConstructorUtil__s_viewAll_2__hOS__xClass_String (deref l_myClass) (deref l_lineBreak)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hU (deref l_stringBuffer) (MethodUtil__s_viewAll_2__hOS__xClass_String (deref l_myClass) (deref l_lineBreak)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (deref l_stringBuffer))
    else
        return (jr_str "Class Null")

