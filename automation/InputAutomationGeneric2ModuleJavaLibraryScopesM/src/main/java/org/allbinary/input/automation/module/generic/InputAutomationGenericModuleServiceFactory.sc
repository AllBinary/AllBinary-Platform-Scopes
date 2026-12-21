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
# jclass InputAutomationGenericModuleServiceFactory extends InputAutomationModuleServiceFactory
# jfield InputAutomationGenericModuleServiceFactory logUtil
global InputAutomationGenericModuleServiceFactory__sinit = 0:i64
global InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory = 0:i64
# jsig InputAutomationGenericModuleServiceFactory__sget_inputAutomationGenericModuleServiceFactory -> i64
fn InputAutomationGenericModuleServiceFactory__sget_inputAutomationGenericModuleServiceFactory ()
    returning i64
    (InputAutomationGenericModuleServiceFactory__clinit)
    return (deref InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory)
# jsig InputAutomationGenericModuleServiceFactory__sset_inputAutomationGenericModuleServiceFactory i64 -> i64
fn InputAutomationGenericModuleServiceFactory__sset_inputAutomationGenericModuleServiceFactory (v)
    returning i64
    let v = (jI v)
    (InputAutomationGenericModuleServiceFactory__clinit)
    InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory = v
    return v
# jsig InputAutomationGenericModuleServiceFactory__clinit -> i64
fn InputAutomationGenericModuleServiceFactory__clinit ()
    returning i64
    if ((deref InputAutomationGenericModuleServiceFactory__sinit) != 0:i64)
        return 0:i64
    InputAutomationGenericModuleServiceFactory__sinit = 1:i64
    (InputAutomationModuleServiceFactory__clinit)
    InputAutomationGenericModuleServiceFactory__sv_inputAutomationGenericModuleServiceFactory = (InputAutomationGenericModuleServiceFactory__new_0)
    return 0:i64
# jsig InputAutomationGenericModuleServiceFactory__initFields i64 -> i64
fn InputAutomationGenericModuleServiceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationGenericModuleServiceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationGenericModuleServiceFactory__init_0 i64 -> i64
fn InputAutomationGenericModuleServiceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (InputAutomationModuleServiceFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationGenericModuleServiceFactory__initFields this)
    loop ()
        local l_inputAutomationModuleInterfaceArray : i64 = (jr_newArray 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_inputAutomationModuleInterfaceArray) 0:i64 (GenericModuleFactory__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setInputAutomationModuleInterfaceArray_1__hA__xInputAutomationModuleFactoryInterfaceA this (deref l_inputAutomationModuleInterfaceArray))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationGenericModuleServiceFactory__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationGenericModuleServiceFactory__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (InputAutomationGenericModuleServiceFactory__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationGenericModuleServiceFactory__new_0 -> i64
fn InputAutomationGenericModuleServiceFactory__new_0 ()
    returning i64
    (InputAutomationGenericModuleServiceFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationGenericModuleServiceFactory) (deref jsize_InputAutomationGenericModuleServiceFactory))
    (InputAutomationGenericModuleServiceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationGenericModuleServiceFactory__s_getInstance_0 -> i64
fn InputAutomationGenericModuleServiceFactory__s_getInstance_0 ()
    returning i64
    (InputAutomationGenericModuleServiceFactory__clinit)
    return (InputAutomationGenericModuleServiceFactory__sget_inputAutomationGenericModuleServiceFactory)

