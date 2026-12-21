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
# jpackage org.allbinary.graphics.form.item.validation
# jclass TextItemVisitor extends Visitor
global TextItemVisitor__sinit = 0:i64
# jsig TextItemVisitor__clinit -> i64
fn TextItemVisitor__clinit ()
    returning i64
    if ((deref TextItemVisitor__sinit) != 0:i64)
        return 0:i64
    TextItemVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig TextItemVisitor__initFields i64 -> i64
fn TextItemVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TextItemVisitor__init_0 i64 -> i64
fn TextItemVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextItemVisitor__initFields this)
    return 0:i64
# jsig TextItemVisitor__new_0 -> i64
fn TextItemVisitor__new_0 ()
    returning i64
    (TextItemVisitor__clinit)
    local this : i64 = (jnew (deref jcid_TextItemVisitor) (deref jsize_TextItemVisitor))
    (TextItemVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextItemVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn TextItemVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_value : i64 = (deref l_anyType)
    if (jt (jb ((jm_length_0 (deref l_value)) < 2:i64)))
        return (jgetf_TRUE (BooleanFactory__s_getInstance_0))
    else
        return (jgetf_FALSE (BooleanFactory__s_getInstance_0))

