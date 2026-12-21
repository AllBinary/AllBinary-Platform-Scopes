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
# jpackage org.allbinary.logic.control.contraints.size
# jclass TwoDimensionalConstraint extends Object implements TwoDimensionalConstraintInterface
# jfield TwoDimensionalConstraint widthSizeConstraintInterface heightSizeConstraintInterface
global TwoDimensionalConstraint__sinit = 0:i64
# jsig TwoDimensionalConstraint__clinit -> i64
fn TwoDimensionalConstraint__clinit ()
    returning i64
    if ((deref TwoDimensionalConstraint__sinit) != 0:i64)
        return 0:i64
    TwoDimensionalConstraint__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TwoDimensionalConstraint__initFields i64 -> i64
fn TwoDimensionalConstraint__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TwoDimensionalConstraint__init_1 i64 i64 -> i64
fn TwoDimensionalConstraint__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TwoDimensionalConstraint__initFields this)
    return 0:i64
# jsig TwoDimensionalConstraint__new_1 i64 -> i64
fn TwoDimensionalConstraint__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TwoDimensionalConstraint__clinit)
    local this : i64 = (jnew (deref jcid_TwoDimensionalConstraint) (deref jsize_TwoDimensionalConstraint))
    (TwoDimensionalConstraint__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TwoDimensionalConstraint__m_getHeight_0 i64 -> i64
fn TwoDimensionalConstraint__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (TwoDimensionalConstraint__uget_heightSizeConstraintInterface this)
# jsig TwoDimensionalConstraint__m_getWidth_0 i64 -> i64
fn TwoDimensionalConstraint__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (TwoDimensionalConstraint__uget_widthSizeConstraintInterface this)
# jsig TwoDimensionalConstraint__m_setHeight_1__pO__xSizeConstraintInterface i64 i64 -> i64
fn TwoDimensionalConstraint__m_setHeight_1__pO__xSizeConstraintInterface (this p_heightSizeConstraintInterface)
    returning i64
    let this = (jI this)
    let p_heightSizeConstraintInterface = (jI p_heightSizeConstraintInterface)
    local l_heightSizeConstraintInterface : i64 = p_heightSizeConstraintInterface
    (TwoDimensionalConstraint__uset_heightSizeConstraintInterface this (deref l_heightSizeConstraintInterface))
    return 0:i64
# jsig TwoDimensionalConstraint__m_setWidth_1__pO__xSizeConstraintInterface i64 i64 -> i64
fn TwoDimensionalConstraint__m_setWidth_1__pO__xSizeConstraintInterface (this p_widthSizeConstraintInterface)
    returning i64
    let this = (jI this)
    let p_widthSizeConstraintInterface = (jI p_widthSizeConstraintInterface)
    local l_widthSizeConstraintInterface : i64 = p_widthSizeConstraintInterface
    (TwoDimensionalConstraint__uset_widthSizeConstraintInterface this (deref l_widthSizeConstraintInterface))
    return 0:i64

