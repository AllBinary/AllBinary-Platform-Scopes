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
# jpackage org.allbinary.logic.util.visitor
# jclass Visitor extends Object implements VisitorInterface
# jfield Visitor nullUtil
global Visitor__sinit = 0:i64
global Visitor__sv_instance = 0:i64
# jsig Visitor__sget_instance -> i64
fn Visitor__sget_instance ()
    returning i64
    (Visitor__clinit)
    return (deref Visitor__sv_instance)
# jsig Visitor__sset_instance i64 -> i64
fn Visitor__sset_instance (v)
    returning i64
    let v = (jI v)
    (Visitor__clinit)
    Visitor__sv_instance = v
    return v
# jsig Visitor__clinit -> i64
fn Visitor__clinit ()
    returning i64
    if ((deref Visitor__sinit) != 0:i64)
        return 0:i64
    Visitor__sinit = 1:i64
    (Object__clinit)
    Visitor__sv_instance = (Visitor__new_0)
    return 0:i64
# jsig Visitor__initFields i64 -> i64
fn Visitor__initFields (this)
    returning i64
    let this = (jI this)
    (Visitor__uset_nullUtil this (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Visitor__init_0 i64 -> i64
fn Visitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Visitor__initFields this)
# jsig Visitor__new_0 -> i64
fn Visitor__new_0 ()
    returning i64
    (Visitor__clinit)
    local this : i64 = (jnew (deref jcid_Visitor) (deref jsize_Visitor))
    (Visitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Visitor__m_visit_1__pO__xAny i64 i64 -> i64
fn Visitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jgetf_NULL_OBJECT (Visitor__uget_nullUtil this))
# jsig Visitor__s_getInstance_0 -> i64
fn Visitor__s_getInstance_0 ()
    returning i64
    (Visitor__clinit)
    return (Visitor__sget_instance)

