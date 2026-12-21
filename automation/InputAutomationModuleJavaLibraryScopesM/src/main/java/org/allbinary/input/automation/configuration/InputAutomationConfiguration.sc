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
# jclass InputAutomationConfiguration extends Object
# jfield InputAutomationConfiguration logUtil installed inputAutomationModuleConfigurationList
global InputAutomationConfiguration__sinit = 0:i64
global InputAutomationConfiguration__sv_FILENAME = 0:i64
# jsig InputAutomationConfiguration__sget_FILENAME -> i64
fn InputAutomationConfiguration__sget_FILENAME ()
    returning i64
    (InputAutomationConfiguration__clinit)
    return (deref InputAutomationConfiguration__sv_FILENAME)
# jsig InputAutomationConfiguration__sset_FILENAME i64 -> i64
fn InputAutomationConfiguration__sset_FILENAME (v)
    returning i64
    let v = (jI v)
    (InputAutomationConfiguration__clinit)
    InputAutomationConfiguration__sv_FILENAME = v
    return v
# jsig InputAutomationConfiguration__clinit -> i64
fn InputAutomationConfiguration__clinit ()
    returning i64
    if ((deref InputAutomationConfiguration__sinit) != 0:i64)
        return 0:i64
    InputAutomationConfiguration__sinit = 1:i64
    (Object__clinit)
    InputAutomationConfiguration__sv_FILENAME = (jr_str "InputAutomationConfig.xml")
    return 0:i64
# jsig InputAutomationConfiguration__initFields i64 -> i64
fn InputAutomationConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationConfiguration__init_0 i64 -> i64
fn InputAutomationConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationConfiguration__initFields this)
    return 0:i64
# jsig InputAutomationConfiguration__new_0 -> i64
fn InputAutomationConfiguration__new_0 ()
    returning i64
    (InputAutomationConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationConfiguration) (deref jsize_InputAutomationConfiguration))
    (InputAutomationConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationConfiguration__s_getFile_0 -> i64
fn InputAutomationConfiguration__s_getFile_0 ()
    returning i64
    (InputAutomationConfiguration__clinit)
    return (File__new_1 (InputAutomationConfiguration__uget_FILENAME 0:i64))
# jsig InputAutomationConfiguration__m_isInstalled_0 i64 -> i64
fn InputAutomationConfiguration__m_isInstalled_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationConfiguration__uget_installed this)
# jsig InputAutomationConfiguration__m_setInstalled_1__pZ i64 i64 -> i64
fn InputAutomationConfiguration__m_setInstalled_1__pZ (this p_installed)
    returning i64
    let this = (jI this)
    let p_installed = (jI p_installed)
    local l_installed : i64 = p_installed
    (InputAutomationConfiguration__uset_installed this (deref l_installed))
    (jm_putF_3__hSOS (InputAutomationConfiguration__uget_logUtil this) (jr_concat (jr_str "Installed: ") (jr_strOfBool (deref l_installed))) this (jr_str "setIntalled"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationConfiguration__m_getInputAutomationModuleConfigurationList_0 i64 -> i64
fn InputAutomationConfiguration__m_getInputAutomationModuleConfigurationList_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationConfiguration__uget_inputAutomationModuleConfigurationList this)
# jsig InputAutomationConfiguration__m_save_0 i64 -> i64
fn InputAutomationConfiguration__m_save_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (DomDocumentHelper__s_create_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (File__new_1 (InputAutomationConfiguration__uget_FILENAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_copy_2__hOO__xAbPath_AbPath (FileUtil__s_getInstance_0) (AbPath__new_2 (jm_getAbsolutePath_0 (deref l_file)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) (AbPath__new_2 (jr_concat (jm_getAbsolutePath_0 (deref l_file)) (jr_str ".bak.xml")) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jaxbContext : i64 = (JAXBContext__s_newInstance_1__hU__xClass (jr_str "InputAutomationConfiguration"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_marshaller : i64 = (jm_createMarshaller_0 (deref l_jaxbContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProperty_2__hUZ (deref l_marshaller) (Marshaller__sget_JAXB_FORMATTED_OUTPUT) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_marshal_2__hOO (deref l_marshaller) this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DomDocumentFileHelper__s_save_2__hUO (FileWrapperUtil__s_wrapFile_1__hO__xFile (deref l_file)) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

