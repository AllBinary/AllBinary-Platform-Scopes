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
# jpackage org.allbinary.input.automation.configuration
# jclass InputAutomationConfigurationFactory extends Object
# jfield InputAutomationConfigurationFactory logUtil inputAutomationConfiguration
global InputAutomationConfigurationFactory__sinit = 0:i64
global InputAutomationConfigurationFactory__sv_instance = 0:i64
# jsig InputAutomationConfigurationFactory__sget_instance -> i64
fn InputAutomationConfigurationFactory__sget_instance ()
    returning i64
    (InputAutomationConfigurationFactory__clinit)
    return (deref InputAutomationConfigurationFactory__sv_instance)
# jsig InputAutomationConfigurationFactory__sset_instance i64 -> i64
fn InputAutomationConfigurationFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputAutomationConfigurationFactory__clinit)
    InputAutomationConfigurationFactory__sv_instance = v
    return v
# jsig InputAutomationConfigurationFactory__clinit -> i64
fn InputAutomationConfigurationFactory__clinit ()
    returning i64
    if ((deref InputAutomationConfigurationFactory__sinit) != 0:i64)
        return 0:i64
    InputAutomationConfigurationFactory__sinit = 1:i64
    (Object__clinit)
    InputAutomationConfigurationFactory__sv_instance = (InputAutomationConfigurationFactory__new_0)
    return 0:i64
# jsig InputAutomationConfigurationFactory__initFields i64 -> i64
fn InputAutomationConfigurationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationConfigurationFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationConfigurationFactory__uset_inputAutomationConfiguration this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationConfigurationFactory__s_getInstance_0 -> i64
fn InputAutomationConfigurationFactory__s_getInstance_0 ()
    returning i64
    (InputAutomationConfigurationFactory__clinit)
    return (InputAutomationConfigurationFactory__sget_instance)
# jsig InputAutomationConfigurationFactory__init_0 i64 -> i64
fn InputAutomationConfigurationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationConfigurationFactory__initFields this)
    return 0:i64
# jsig InputAutomationConfigurationFactory__new_0 -> i64
fn InputAutomationConfigurationFactory__new_0 ()
    returning i64
    (InputAutomationConfigurationFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationConfigurationFactory) (deref jsize_InputAutomationConfigurationFactory))
    (InputAutomationConfigurationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationConfigurationFactory__m_init_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn InputAutomationConfigurationFactory__m_init_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_INPUT_AUTOMATION_CONFIGURATION : i64 = (jr_str "InputAutomationConfiguration")
    local l_file : i64 = (InputAutomationConfiguration__s_getFile_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFile_0 (deref l_file)))
        (jm_putF_3__hSSS (deref l_logUtil) (jr_str "LoadingConfiguration") (deref l_INPUT_AUTOMATION_CONFIGURATION) (jgetf_INIT (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_jaxbContext : i64 = (JAXBContext__s_newInstance_1__hU__xClass (jr_str "InputAutomationConfiguration"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_unmarshaller : i64 = (jm_createUnmarshaller_0 (deref l_jaxbContext))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_root : i64 = (jm_unmarshal_2__hOU__xStreamSource_Class (deref l_unmarshaller) (StreamSource__new_1 (FileInputStream__new_1 (deref l_file))) (jr_str "InputAutomationConfiguration"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (InputAutomationConfigurationFactory__uset_inputAutomationConfiguration this (jm_getValue_0 (deref l_root)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_inputAutomationModuleConfigurationList : i64 = (jm_getInputAutomationModuleConfigurationList_0 (InputAutomationConfigurationFactory__uget_inputAutomationConfiguration this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSSS (deref l_logUtil) (jr_concat (jr_concat (jr_concat (jr_str "isInstalled: ") (jr_strOfBool (jm_isInstalled_0 (InputAutomationConfigurationFactory__uget_inputAutomationConfiguration this)))) (jr_str " inputAutomationModuleConfigurationList: ")) (jr_strOf (deref l_inputAutomationModuleConfigurationList))) (deref l_INPUT_AUTOMATION_CONFIGURATION) (jgetf_INIT (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_inputAutomationModuleConfigurationList) != 0:i64)))
            local l_size : i64 = (jm_size_0 (deref l_inputAutomationModuleConfigurationList))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_inputAutomationModuleConfiguration : i64 = 0:i64
            local l_index : i64 = 0:i64
            local jfirst_N78414 : bool = true
            loop ()
                if (not (deref jfirst_N78414))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N78414 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                l_inputAutomationModuleConfiguration = (jm_get_1__hI (deref l_inputAutomationModuleConfigurationList) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_init_1__hO__xAbeClientInformationInterface (deref l_inputAutomationModuleConfiguration) (deref l_abeClientInformation))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_putF_3__hSSS (deref l_logUtil) (jr_str "LoadedConfiguration") (deref l_INPUT_AUTOMATION_CONFIGURATION) (jgetf_INIT (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSSS (deref l_logUtil) (jr_str "New Configuration") (deref l_INPUT_AUTOMATION_CONFIGURATION) (jgetf_INIT (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (InputAutomationConfigurationFactory__uset_inputAutomationConfiguration this (InputAutomationConfiguration__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

