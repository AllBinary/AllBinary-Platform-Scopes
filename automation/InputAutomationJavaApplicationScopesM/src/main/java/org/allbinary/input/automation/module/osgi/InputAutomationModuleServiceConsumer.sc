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
# jpackage org.allbinary.input.automation.module.osgi
# jclass InputAutomationModuleServiceConsumer extends InputAutomationServiceConsumer
global InputAutomationModuleServiceConsumer__sinit = 0:i64
# jsig InputAutomationModuleServiceConsumer__clinit -> i64
fn InputAutomationModuleServiceConsumer__clinit ()
    returning i64
    if ((deref InputAutomationModuleServiceConsumer__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleServiceConsumer__sinit = 1:i64
    (InputAutomationServiceConsumer__clinit)
    return 0:i64
# jsig InputAutomationModuleServiceConsumer__initFields i64 -> i64
fn InputAutomationModuleServiceConsumer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModuleServiceConsumer__init_1 i64 i64 -> i64
fn InputAutomationModuleServiceConsumer__init_1 (this p_bundleContext)
    returning i64
    let this = (jI this)
    let p_bundleContext = (jI p_bundleContext)
    local l_bundleContext : i64 = p_bundleContext
    (InputAutomationServiceConsumer__init_3 this (jm_getName_0 (jr_str "InputAutomationModuleServiceInterface")) (deref l_bundleContext) (InputAutomationModuleOSGIServiceVisitor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleServiceConsumer__initFields this)
    return 0:i64
# jsig InputAutomationModuleServiceConsumer__new_1 i64 -> i64
fn InputAutomationModuleServiceConsumer__new_1 (p_bundleContext)
    returning i64
    let p_bundleContext = (jI p_bundleContext)
    (InputAutomationModuleServiceConsumer__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleServiceConsumer) (deref jsize_InputAutomationModuleServiceConsumer))
    (InputAutomationModuleServiceConsumer__init_1 (deref this) p_bundleContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

