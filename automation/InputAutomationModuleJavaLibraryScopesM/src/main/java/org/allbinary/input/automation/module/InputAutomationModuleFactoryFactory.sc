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
# jpackage org.allbinary.input.automation.module
# jclass InputAutomationModuleFactoryFactory extends Object
# jfield InputAutomationModuleFactoryFactory logUtil hashMap defaultListModelHelper helpSetListenerInterface
global InputAutomationModuleFactoryFactory__sinit = 0:i64
# jsig InputAutomationModuleFactoryFactory__clinit -> i64
fn InputAutomationModuleFactoryFactory__clinit ()
    returning i64
    if ((deref InputAutomationModuleFactoryFactory__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleFactoryFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationModuleFactoryFactory__initFields i64 -> i64
fn InputAutomationModuleFactoryFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationModuleFactoryFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleFactoryFactory__init_2 i64 i64 i64 -> i64
fn InputAutomationModuleFactoryFactory__init_2 (this p_inputAutomationModuleConfigurations p_helpSetListenerInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleConfigurations = (jI p_inputAutomationModuleConfigurations)
    let p_helpSetListenerInterface = (jI p_helpSetListenerInterface)
    local l_inputAutomationModuleConfigurations : i64 = p_inputAutomationModuleConfigurations
    local l_helpSetListenerInterface : i64 = p_helpSetListenerInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleFactoryFactory__initFields this)
    (InputAutomationModuleFactoryFactory__uset_helpSetListenerInterface this (deref l_helpSetListenerInterface))
    (InputAutomationModuleFactoryFactory__uset_defaultListModelHelper this (DefaultListModelHelper__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleFactoryFactory__uset_hashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_collection : i64 = (jm_values_0 (jm_getHashMap_0 (deref l_inputAutomationModuleConfigurations)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_iterator : i64 = (jm_iterator_0 (deref l_collection))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationModuleConfiguration : i64 = 0:i64
    loop ()
        if (jt (jm_hasNext_0 (deref l_iterator)))
            l_inputAutomationModuleConfiguration = (jm_next_0 (deref l_iterator))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xInputAutomationModuleConfiguration this (deref l_inputAutomationModuleConfiguration))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDefaultModelList_0 (InputAutomationModuleFactoryFactory__uget_defaultListModelHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationModuleFactoryFactory__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Loaded ") (jr_strOfLong (jm_size_0 (InputAutomationModuleFactoryFactory__uget_hashMap this)))) (jr_str "/")) (jr_strOf (jm_getSize_0 (jm_getListModel_0 (InputAutomationModuleFactoryFactory__uget_defaultListModelHelper this))))) (jr_str " Input Automation Modules")) this (jr_str "Contructor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleFactoryFactory__new_2 i64 i64 -> i64
fn InputAutomationModuleFactoryFactory__new_2 (p_inputAutomationModuleConfigurations p_helpSetListenerInterface)
    returning i64
    let p_inputAutomationModuleConfigurations = (jI p_inputAutomationModuleConfigurations)
    let p_helpSetListenerInterface = (jI p_helpSetListenerInterface)
    (InputAutomationModuleFactoryFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleFactoryFactory) (deref jsize_InputAutomationModuleFactoryFactory))
    (InputAutomationModuleFactoryFactory__init_2 (deref this) p_inputAutomationModuleConfigurations p_helpSetListenerInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleFactoryFactory__m_add_1__pO__xInputAutomationModuleConfiguration i64 i64 -> i64
fn InputAutomationModuleFactoryFactory__m_add_1__pO__xInputAutomationModuleConfiguration (this p_inputAutomationModuleConfiguration)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleConfiguration = (jI p_inputAutomationModuleConfiguration)
    local l_inputAutomationModuleConfiguration : i64 = p_inputAutomationModuleConfiguration
    local l_inputAutomationModuleInterface : i64 = (jm_getInputAutomationModuleInterface_0 (deref l_inputAutomationModuleConfiguration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO__xString_InputAutomationModuleFactoryInterface (InputAutomationModuleFactoryFactory__uget_hashMap this) (jm_getName_0 (deref l_inputAutomationModuleConfiguration)) (deref l_inputAutomationModuleInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (InputAutomationModuleFactoryFactory__uget_defaultListModelHelper this) (jm_getName_0 (deref l_inputAutomationModuleConfiguration)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_helpSet : i64 = (jm_getHelpSet_0 (deref l_inputAutomationModuleInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (JavaHelpSetNotifier__s_isNotified_1__hO__xHelpSet (deref l_helpSet))))
        local l_helpSetEvent : i64 = (HelpSetEvent__new_3 this (deref l_helpSet) (HelpSetEvent__sget_HELPSET_ADDED))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_helpSetAdded_1__hO__xHelpSetEvent (InputAutomationModuleFactoryFactory__uget_helpSetListenerInterface this) (deref l_helpSetEvent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputAutomationModuleFactoryFactory__m_getListModel_0 i64 -> i64
fn InputAutomationModuleFactoryFactory__m_getListModel_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getListModel_0 (InputAutomationModuleFactoryFactory__uget_defaultListModelHelper this))
# jsig InputAutomationModuleFactoryFactory__m_getInstance_1__pS i64 i64 -> i64
fn InputAutomationModuleFactoryFactory__m_getInstance_1__pS (this p_moduleName)
    returning i64
    let this = (jI this)
    let p_moduleName = (jI p_moduleName)
    local l_moduleName : i64 = p_moduleName
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationModuleFactoryFactory__uget_logUtil this) (jr_concat (jr_str "Getting Module: ") (deref l_moduleName)) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationModuleFactoryInterface : i64 = (jm_get_1__hS (InputAutomationModuleFactoryFactory__uget_hashMap this) (deref l_moduleName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputAutomationModuleFactoryInterface) == 0:i64)))
        (jm_putF_3__hSOS (InputAutomationModuleFactoryFactory__uget_logUtil this) (jr_concat (jr_concat (jr_str "Module: ") (deref l_moduleName)) (jr_str " was null")) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_inputAutomationModuleFactoryInterface)

