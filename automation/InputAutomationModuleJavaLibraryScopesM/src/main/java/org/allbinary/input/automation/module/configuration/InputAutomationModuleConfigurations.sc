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
# jpackage org.allbinary.input.automation.module.configuration
# jclass InputAutomationModuleConfigurations extends Object
# jfield InputAutomationModuleConfigurations logUtil hashMap
global InputAutomationModuleConfigurations__sinit = 0:i64
# jsig InputAutomationModuleConfigurations__clinit -> i64
fn InputAutomationModuleConfigurations__clinit ()
    returning i64
    if ((deref InputAutomationModuleConfigurations__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleConfigurations__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationModuleConfigurations__initFields i64 -> i64
fn InputAutomationModuleConfigurations__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationModuleConfigurations__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfigurations__init_2 i64 i64 i64 -> i64
fn InputAutomationModuleConfigurations__init_2 (this p_abeClientInformation p_file)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_file = (jI p_file)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_file : i64 = p_file
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfigurations__initFields this)
    (jm_setHashMap_1__hO__xHashMap this (HashMap__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bytes : i64 = (jr_newArray 100000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_idFile : i64 = (FileInputStream__new_1 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_length : i64 = (jm_read_1__hA__xbyteA (deref l_idFile) (deref l_bytes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_data : i64 = (jr_newString1 (deref l_bytes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_endIndex : i64 = (String__m_lastIndexOfChar_1 (deref l_data) 62:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hS (jm_substring_2__hII (deref l_data) 0:i64 (ji ((deref l_endIndex) + 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (NewInputAutomationModulesData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getLength_0 (deref l_nodeList)) > 0:i64)))
        local l_nameNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (InputAutomationModuleData__sget_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (InputAutomationModuleConfigurations__uget_logUtil this) (jr_concat (jr_str "Number Of Module(s) Specified: ") (jr_strOf (jm_getLength_0 (deref l_nameNodeList)))) this (jr_str "Contructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N78409 : bool = true
        loop ()
            if (not (deref jfirst_N78409))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N78409 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nameNodeList))))))
                break;
            local l_node : i64 = (jm_item_1__hI (deref l_nameNodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xInputAutomationModuleConfiguration this (InputAutomationModuleConfiguration__new_2 (deref l_abeClientInformation) (deref l_node)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputAutomationModuleConfigurations__new_2 i64 i64 -> i64
fn InputAutomationModuleConfigurations__new_2 (p_abeClientInformation p_file)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_file = (jI p_file)
    (InputAutomationModuleConfigurations__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfigurations) (deref jsize_InputAutomationModuleConfigurations))
    (InputAutomationModuleConfigurations__init_2 (deref this) p_abeClientInformation p_file)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfigurations__init_b_2 i64 i64 i64 -> i64
fn InputAutomationModuleConfigurations__init_b_2 (this p_abeClientInformation p_document)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_document = (jI p_document)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_document : i64 = p_document
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfigurations__initFields this)
    (jm_setHashMap_1__hO__xHashMap this (HashMap__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (InputAutomationModuleData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationModuleConfigurations__uget_logUtil this) (jr_concat (jr_str "Number Of Module(s) Specified: ") (jr_strOf (jm_getLength_0 (deref l_nameNodeList)))) this (jr_str "Contructor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78845 : bool = true
    loop ()
        if (not (deref jfirst_N78845))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78845 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nameNodeList))))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nameNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xInputAutomationModuleConfiguration this (InputAutomationModuleConfiguration__new_2 (deref l_abeClientInformation) (deref l_node)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfigurations__new_b_2 i64 i64 -> i64
fn InputAutomationModuleConfigurations__new_b_2 (p_abeClientInformation p_document)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_document = (jI p_document)
    (InputAutomationModuleConfigurations__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfigurations) (deref jsize_InputAutomationModuleConfigurations))
    (InputAutomationModuleConfigurations__init_b_2 (deref this) p_abeClientInformation p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfigurations__init_1 i64 i64 -> i64
fn InputAutomationModuleConfigurations__init_1 (this p_inputAutomationModuleConfigurationList)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleConfigurationList = (jI p_inputAutomationModuleConfigurationList)
    local l_inputAutomationModuleConfigurationList : i64 = p_inputAutomationModuleConfigurationList
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfigurations__initFields this)
    (jm_setHashMap_1__hO__xHashMap this (HashMap__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_inputAutomationModuleConfigurationList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationModuleConfiguration : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79217 : bool = true
    loop ()
        if (not (deref jfirst_N79217))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79217 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_inputAutomationModuleConfiguration = (jm_get_1__hI (deref l_inputAutomationModuleConfigurationList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xInputAutomationModuleConfiguration this (deref l_inputAutomationModuleConfiguration))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfigurations__new_1 i64 -> i64
fn InputAutomationModuleConfigurations__new_1 (p_inputAutomationModuleConfigurationList)
    returning i64
    let p_inputAutomationModuleConfigurationList = (jI p_inputAutomationModuleConfigurationList)
    (InputAutomationModuleConfigurations__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfigurations) (deref jsize_InputAutomationModuleConfigurations))
    (InputAutomationModuleConfigurations__init_1 (deref this) p_inputAutomationModuleConfigurationList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfigurations__init_0 i64 -> i64
fn InputAutomationModuleConfigurations__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfigurations__initFields this)
    (jm_setHashMap_1__hO__xHashMap this (HashMap__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfigurations__new_0 -> i64
fn InputAutomationModuleConfigurations__new_0 ()
    returning i64
    (InputAutomationModuleConfigurations__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfigurations) (deref jsize_InputAutomationModuleConfigurations))
    (InputAutomationModuleConfigurations__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfigurations__m_add_1__pO__xInputAutomationModuleConfiguration i64 i64 -> i64
fn InputAutomationModuleConfigurations__m_add_1__pO__xInputAutomationModuleConfiguration (this p_inputAutomationModuleConfiguration)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleConfiguration = (jI p_inputAutomationModuleConfiguration)
    local l_inputAutomationModuleConfiguration : i64 = p_inputAutomationModuleConfiguration
    (jm_put_2__hSO__xString_InputAutomationModuleConfiguration (jm_getHashMap_0 this) (jm_getClassName_0 (deref l_inputAutomationModuleConfiguration)) (deref l_inputAutomationModuleConfiguration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfigurations__m_remove_1__pO__xInputAutomationModuleConfiguration i64 i64 -> i64
fn InputAutomationModuleConfigurations__m_remove_1__pO__xInputAutomationModuleConfiguration (this p_inputAutomationModuleConfiguration)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleConfiguration = (jI p_inputAutomationModuleConfiguration)
    local l_inputAutomationModuleConfiguration : i64 = p_inputAutomationModuleConfiguration
    (jm_remove_1__hS (jm_getHashMap_0 this) (jm_getClassName_0 (deref l_inputAutomationModuleConfiguration)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfigurations__m_getHashMap_0 i64 -> i64
fn InputAutomationModuleConfigurations__m_getHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleConfigurations__uget_hashMap this)
# jsig InputAutomationModuleConfigurations__m_setHashMap_1__pO__xHashMap i64 i64 -> i64
fn InputAutomationModuleConfigurations__m_setHashMap_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (InputAutomationModuleConfigurations__uset_hashMap this (deref l_hashMap))
    return 0:i64

