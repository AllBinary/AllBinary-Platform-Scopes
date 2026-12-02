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
# jpackage org.allbinary.input.automation.robot.osgi
# jclass InputAutomationRobotServiceConsumer extends InputAutomationServiceConsumer
global InputAutomationRobotServiceConsumer__sinit = 0:i64
# jsig InputAutomationRobotServiceConsumer__clinit -> i64
fn InputAutomationRobotServiceConsumer__clinit ()
    returning i64
    if ((deref InputAutomationRobotServiceConsumer__sinit) != 0:i64)
        return 0:i64
    InputAutomationRobotServiceConsumer__sinit = 1:i64
    (InputAutomationServiceConsumer__clinit)
    return 0:i64
# jsig InputAutomationRobotServiceConsumer__initFields i64 -> i64
fn InputAutomationRobotServiceConsumer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationRobotServiceConsumer__init_1 i64 i64 -> i64
fn InputAutomationRobotServiceConsumer__init_1 (this p_bundleContext)
    returning i64
    let this = (jI this)
    let p_bundleContext = (jI p_bundleContext)
    local l_bundleContext : i64 = p_bundleContext
    (InputAutomationServiceConsumer__init_3 this (jm_getName_0 (jr_str "InputAutomationRobotServiceInterface")) (deref l_bundleContext) (InputAutomationRobotOSGIServiceVisitor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationRobotServiceConsumer__initFields this)
    return 0:i64
# jsig InputAutomationRobotServiceConsumer__new_1 i64 -> i64
fn InputAutomationRobotServiceConsumer__new_1 (p_bundleContext)
    returning i64
    let p_bundleContext = (jI p_bundleContext)
    (InputAutomationRobotServiceConsumer__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationRobotServiceConsumer) (deref jsize_InputAutomationRobotServiceConsumer))
    (InputAutomationRobotServiceConsumer__init_1 (deref this) p_bundleContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

