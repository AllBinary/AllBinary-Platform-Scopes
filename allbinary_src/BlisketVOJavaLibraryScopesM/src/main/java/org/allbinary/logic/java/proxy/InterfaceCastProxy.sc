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
# jpackage org.allbinary.logic.java.proxy
# jclass InterfaceCastProxy extends Object implements InvocationHandler
# jfield InterfaceCastProxy anyType
global InterfaceCastProxy__sinit = 0:i64
# jsig InterfaceCastProxy__clinit -> i64
fn InterfaceCastProxy__clinit ()
    returning i64
    if ((deref InterfaceCastProxy__sinit) != 0:i64)
        return 0:i64
    InterfaceCastProxy__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InterfaceCastProxy__initFields i64 -> i64
fn InterfaceCastProxy__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InterfaceCastProxy__init_1 i64 i64 -> i64
fn InterfaceCastProxy__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InterfaceCastProxy__initFields this)
    (InterfaceCastProxy__uset_anyType this (deref l_anyType))
    return 0:i64
# jsig InterfaceCastProxy__new_1 i64 -> i64
fn InterfaceCastProxy__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (InterfaceCastProxy__clinit)
    local this : i64 = (jnew (deref jcid_InterfaceCastProxy) (deref jsize_InterfaceCastProxy))
    (InterfaceCastProxy__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InterfaceCastProxy__s_newInstance_1__pO i64 -> i64
fn InterfaceCastProxy__s_newInstance_1__pO (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (InterfaceCastProxy__clinit)
    local l_anyType : i64 = p_anyType
    return (Proxy__s_newProxyInstance_3__hUUO (jm_getClassLoader_0 (jr_classNameOf (deref l_anyType))) (jm_getInterfaces_0 (jr_classNameOf (deref l_anyType))) (InterfaceCastProxy__new_1 (deref l_anyType)))
# jsig InterfaceCastProxy__m_invoke_3__pOOA__xAny_Method_AnyA i64 i64 i64 i64 -> i64
fn InterfaceCastProxy__m_invoke_3__pOOA__xAny_Method_AnyA (this p_proxyObject p_proxyMethod p_proxyArgs)
    returning i64
    let this = (jI this)
    let p_proxyObject = (jI p_proxyObject)
    let p_proxyMethod = (jI p_proxyMethod)
    let p_proxyArgs = (jI p_proxyArgs)
    local l_proxyObject : i64 = p_proxyObject
    local l_proxyMethod : i64 = p_proxyMethod
    local l_proxyArgs : i64 = p_proxyArgs
    local l_methodName : i64 = (jm_getName_0 (deref l_proxyMethod))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_realMethod : i64 = (jm_getMethod_2__hSU (jr_classNameOf (InterfaceCastProxy__uget_anyType this)) (deref l_methodName) (jm_getParameterTypes_0 (deref l_proxyMethod)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isAccessible_0 (deref l_realMethod))))
        (jm_setAccessible_1__hZ (deref l_realMethod) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_invoke_2__hOA (deref l_proxyMethod) (InterfaceCastProxy__uget_anyType this) (deref l_proxyArgs))

