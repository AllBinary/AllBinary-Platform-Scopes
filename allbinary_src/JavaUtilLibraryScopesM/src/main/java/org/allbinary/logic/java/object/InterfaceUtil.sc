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
# jclass InterfaceUtil extends Object
global InterfaceUtil__sinit = 0:i64
# jsig InterfaceUtil__clinit -> i64
fn InterfaceUtil__clinit ()
    returning i64
    if ((deref InterfaceUtil__sinit) != 0:i64)
        return 0:i64
    InterfaceUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InterfaceUtil__initFields i64 -> i64
fn InterfaceUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InterfaceUtil__init_0 i64 -> i64
fn InterfaceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InterfaceUtil__initFields this)
    return 0:i64
# jsig InterfaceUtil__new_0 -> i64
fn InterfaceUtil__new_0 ()
    returning i64
    (InterfaceUtil__clinit)
    local this : i64 = (jnew (deref jcid_InterfaceUtil) (deref jsize_InterfaceUtil))
    (InterfaceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InterfaceUtil__s_viewAll_2__pOS i64 i64 -> i64
fn InterfaceUtil__s_viewAll_2__pOS (p_myClass p_lineBreak)
    returning i64
    let p_myClass = (jI p_myClass)
    let p_lineBreak = (jI p_lineBreak)
    (InterfaceUtil__clinit)
    local l_myClass : i64 = p_myClass
    local l_lineBreak : i64 = p_lineBreak
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_interfaces : i64 = (jm_getInterfaces_0 (deref l_myClass))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Interfaces: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66867 : bool = true
    loop ()
        if (not (deref jfirst_N66867))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66867 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_interfaces))))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Interface: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_aget (deref l_interfaces) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_lineBreak))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig InterfaceUtil__s_getClass_2__pSA i64 i64 -> i64
fn InterfaceUtil__s_getClass_2__pSA (p_interfaceName p_interfaces)
    returning i64
    let p_interfaceName = (jI p_interfaceName)
    let p_interfaces = (jI p_interfaces)
    (InterfaceUtil__clinit)
    local l_interfaceName : i64 = p_interfaceName
    local l_interfaces : i64 = p_interfaces
    if (jt (jb ((jt (jb ((jt (jb ((deref l_interfaceName) != 0:i64))) and (jt (jb ((deref l_interfaces) != 0:i64)))))) and (jt (jb ((jr_alen (deref l_interfaces)) > 0:i64))))))
        local l_index : i64 = 0:i64
        local jfirst_N67238 : bool = true
        loop ()
            if (not (deref jfirst_N67238))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N67238 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_interfaces))))))
                break;
            if (jt (jb ((jm_indexOf_1__hS (jm_getName_0 (jr_aget (deref l_interfaces) (deref l_index))) (deref l_interfaceName)) >= 0:i64)))
                return (jr_aget (deref l_interfaces) (deref l_index))
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InterfaceUtil__s_isImplemented_2__pOO i64 i64 -> i64
fn InterfaceUtil__s_isImplemented_2__pOO (p_clazz p_anyType)
    returning i64
    let p_clazz = (jI p_clazz)
    let p_anyType = (jI p_anyType)
    (InterfaceUtil__clinit)
    local l_clazz : i64 = p_clazz
    local l_anyType : i64 = p_anyType
    local l_classes : i64 = (jm_getInterfaces_0 (jr_classNameOf (deref l_anyType)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67567 : bool = true
    loop ()
        if (not (deref jfirst_N67567))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67567 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_classes))))))
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (deref l_clazz)) (jm_getName_0 (jr_aget (deref l_classes) (deref l_index)))) == 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InterfaceUtil__s_isImplemented_2__pSO i64 i64 -> i64
fn InterfaceUtil__s_isImplemented_2__pSO (p_className p_anyType)
    returning i64
    let p_className = (jI p_className)
    let p_anyType = (jI p_anyType)
    (InterfaceUtil__clinit)
    local l_className : i64 = p_className
    local l_anyType : i64 = p_anyType
    local l_classes : i64 = (jm_getInterfaces_0 (jr_classNameOf (deref l_anyType)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67856 : bool = true
    loop ()
        if (not (deref jfirst_N67856))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67856 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_classes))))))
            break;
        if (jt (jb ((jm_indexOf_1__hS (jm_getName_0 (jr_aget (deref l_classes) (deref l_index))) (deref l_className)) == 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InterfaceUtil__s_isImplementedView_2__pOO i64 i64 -> i64
fn InterfaceUtil__s_isImplementedView_2__pOO (p_clazz p_anyType)
    returning i64
    let p_clazz = (jI p_clazz)
    let p_anyType = (jI p_anyType)
    (InterfaceUtil__clinit)
    local l_clazz : i64 = p_clazz
    local l_anyType : i64 = p_anyType
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_classes : i64 = (jm_getInterfaces_0 (jr_classNameOf (deref l_anyType)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "isImplementedView: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68210 : bool = true
    loop ()
        if (not (deref jfirst_N68210))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68210 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_classes))))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_clazz)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " should be = "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_aget (deref l_classes) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_aget (deref l_classes) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

