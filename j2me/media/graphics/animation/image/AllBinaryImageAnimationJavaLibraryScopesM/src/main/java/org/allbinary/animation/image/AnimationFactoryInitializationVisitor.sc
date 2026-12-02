#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.animation.image
# jclass AnimationFactoryInitializationVisitor extends Object
# jfield AnimationFactoryInitializationVisitor width height dx dy originalDx originalDy
global AnimationFactoryInitializationVisitor__sinit = 0:i64
# jsig AnimationFactoryInitializationVisitor__clinit -> i64
fn AnimationFactoryInitializationVisitor__clinit ()
    returning i64
    if ((deref AnimationFactoryInitializationVisitor__sinit) != 0:i64)
        return 0:i64
    AnimationFactoryInitializationVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AnimationFactoryInitializationVisitor__initFields i64 -> i64
fn AnimationFactoryInitializationVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationFactoryInitializationVisitor__init_0 i64 -> i64
fn AnimationFactoryInitializationVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnimationFactoryInitializationVisitor__initFields this)
# jsig AnimationFactoryInitializationVisitor__new_0 -> i64
fn AnimationFactoryInitializationVisitor__new_0 ()
    returning i64
    (AnimationFactoryInitializationVisitor__clinit)
    local this : i64 = (jnew (deref jcid_AnimationFactoryInitializationVisitor) (deref jsize_AnimationFactoryInitializationVisitor))
    (AnimationFactoryInitializationVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationFactoryInitializationVisitor__m_visit_0 i64 -> i64
fn AnimationFactoryInitializationVisitor__m_visit_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationFactoryInitializationVisitor__m_toString_0 i64 -> i64
fn AnimationFactoryInitializationVisitor__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendfloat_1__hD (jm_append_1__hS (deref l_stringBuffer) (jgetf_DX_LABEL (PositionStrings__s_getInstance_0))) (jd2f (jl2d (AnimationFactoryInitializationVisitor__uget_dx this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendfloat_1__hD (jm_append_1__hS (deref l_stringBuffer) (jgetf_DY_LABEL (PositionStrings__s_getInstance_0))) (jd2f (jl2d (AnimationFactoryInitializationVisitor__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (AnimationFactoryInitializationVisitor__uget_width this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (AnimationFactoryInitializationVisitor__uget_height this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

