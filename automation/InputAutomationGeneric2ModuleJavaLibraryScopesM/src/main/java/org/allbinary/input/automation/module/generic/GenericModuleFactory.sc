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
# jpackage org.allbinary.input.automation.module.generic
# jclass GenericModuleFactory extends AbstractInputAutomationFactory
global GenericModuleFactory__sinit = 0:i64
global GenericModuleFactory__sv_NAME = 0:i64
# jsig GenericModuleFactory__sget_NAME -> i64
fn GenericModuleFactory__sget_NAME ()
    returning i64
    (GenericModuleFactory__clinit)
    return (deref GenericModuleFactory__sv_NAME)
# jsig GenericModuleFactory__sset_NAME i64 -> i64
fn GenericModuleFactory__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericModuleFactory__clinit)
    GenericModuleFactory__sv_NAME = v
    return v
# jsig GenericModuleFactory__clinit -> i64
fn GenericModuleFactory__clinit ()
    returning i64
    if ((deref GenericModuleFactory__sinit) != 0:i64)
        return 0:i64
    GenericModuleFactory__sinit = 1:i64
    (AbstractInputAutomationFactory__clinit)
    GenericModuleFactory__sv_NAME = (jr_concat (jr_str "Generic") (InputAutomationModuleData__sget_MODULE_NAME_END))
    return 0:i64
# jsig GenericModuleFactory__initFields i64 -> i64
fn GenericModuleFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericModuleFactory__init_0 i64 -> i64
fn GenericModuleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (AbstractInputAutomationFactory__init_2 this (GenericModuleFactory__uget_NAME this) (GenericModuleConfigurationJPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericModuleFactory__initFields this)
    return 0:i64
# jsig GenericModuleFactory__new_0 -> i64
fn GenericModuleFactory__new_0 ()
    returning i64
    (GenericModuleFactory__clinit)
    local this : i64 = (jnew (deref jcid_GenericModuleFactory) (deref jsize_GenericModuleFactory))
    (GenericModuleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericModuleFactory__m_getInstance_0 i64 -> i64
fn GenericModuleFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    local l_genericProfile : i64 = (jm_getSelectedGenericProfile_0 (jm_getConfigurationJPanel_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationActionInterface : i64 = (GenericInputAutomationAction__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GenericInputAutomationWorker__new_4 (deref l_inputAutomationActionInterface) (deref l_genericProfile) (NoMotionRectangleConstraints__new_0) (NoImageComparatorConstraints__new_0))

