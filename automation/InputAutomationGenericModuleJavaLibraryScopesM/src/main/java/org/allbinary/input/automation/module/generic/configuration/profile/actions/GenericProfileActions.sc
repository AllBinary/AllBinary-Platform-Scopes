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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
# jclass GenericProfileActions extends Object implements DomNodeInterface DomDocumentMappingInterface
# jfield GenericProfileActions logUtil commonFileStrings name genericProfileActionsJPanel actionsDefaultListModelHelper hashMap
global GenericProfileActions__sinit = 0:i64
global GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH = 0:i64
# jsig GenericProfileActions__sget_DEFAULT_PROFILE_ACTIONS_PATH -> i64
fn GenericProfileActions__sget_DEFAULT_PROFILE_ACTIONS_PATH ()
    returning i64
    (GenericProfileActions__clinit)
    return (deref GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH)
# jsig GenericProfileActions__sset_DEFAULT_PROFILE_ACTIONS_PATH i64 -> i64
fn GenericProfileActions__sset_DEFAULT_PROFILE_ACTIONS_PATH (v)
    returning i64
    let v = (jI v)
    (GenericProfileActions__clinit)
    GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH = v
    return v
# jsig GenericProfileActions__clinit -> i64
fn GenericProfileActions__clinit ()
    returning i64
    if ((deref GenericProfileActions__sinit) != 0:i64)
        return 0:i64
    GenericProfileActions__sinit = 1:i64
    (Object__clinit)
    GenericProfileActions__sv_DEFAULT_PROFILE_ACTIONS_PATH = (jr_concat (GenericProfiles__sget_DEFAULT_PROFILES_PATH) (jr_str "actions/"))
    return 0:i64
# jsig GenericProfileActions__initFields i64 -> i64
fn GenericProfileActions__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfileActions__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActions__uset_commonFileStrings this (CommonDataFileStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__init_2 i64 i64 i64 -> i64
fn GenericProfileActions__init_2 (this p_genericProfileActionsJPanel p_name)
    returning i64
    let this = (jI this)
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    let p_name = (jI p_name)
    local l_genericProfileActionsJPanel : i64 = p_genericProfileActionsJPanel
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActions__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xGenericProfileActionsJPanel this (deref l_genericProfileActionsJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_load_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__new_2 i64 i64 -> i64
fn GenericProfileActions__new_2 (p_genericProfileActionsJPanel p_name)
    returning i64
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    let p_name = (jI p_name)
    (GenericProfileActions__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActions) (deref jsize_GenericProfileActions))
    (GenericProfileActions__init_2 (deref this) p_genericProfileActionsJPanel p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActions__init_3 i64 i64 i64 i64 -> i64
fn GenericProfileActions__init_3 (this p_genericProfileActionsJPanel p_abPath p_name)
    returning i64
    let this = (jI this)
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    let p_abPath = (jI p_abPath)
    let p_name = (jI p_name)
    local l_genericProfileActionsJPanel : i64 = p_genericProfileActionsJPanel
    local l_abPath : i64 = p_abPath
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActions__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xGenericProfileActionsJPanel this (deref l_genericProfileActionsJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_load_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__new_3 i64 i64 i64 -> i64
fn GenericProfileActions__new_3 (p_genericProfileActionsJPanel p_abPath p_name)
    returning i64
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    let p_abPath = (jI p_abPath)
    let p_name = (jI p_name)
    (GenericProfileActions__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActions) (deref jsize_GenericProfileActions))
    (GenericProfileActions__init_3 (deref this) p_genericProfileActionsJPanel p_abPath p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActions__init_b_3 i64 i64 i64 i64 -> i64
fn GenericProfileActions__init_b_3 (this p_genericProfileActionsJPanel p_fileInputStream p_name)
    returning i64
    let this = (jI this)
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    let p_fileInputStream = (jI p_fileInputStream)
    let p_name = (jI p_name)
    local l_genericProfileActionsJPanel : i64 = p_genericProfileActionsJPanel
    local l_fileInputStream : i64 = p_fileInputStream
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActions__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xGenericProfileActionsJPanel this (deref l_genericProfileActionsJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fileInit_1__hO__xFileInputStream this (deref l_fileInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__new_b_3 i64 i64 i64 -> i64
fn GenericProfileActions__new_b_3 (p_genericProfileActionsJPanel p_fileInputStream p_name)
    returning i64
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    let p_fileInputStream = (jI p_fileInputStream)
    let p_name = (jI p_name)
    (GenericProfileActions__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActions) (deref jsize_GenericProfileActions))
    (GenericProfileActions__init_b_3 (deref this) p_genericProfileActionsJPanel p_fileInputStream p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActions__m_init_1__pO__xGenericProfileActionsJPanel i64 i64 -> i64
fn GenericProfileActions__m_init_1__pO__xGenericProfileActionsJPanel (this p_genericProfileActionsJPanel)
    returning i64
    let this = (jI this)
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    local l_genericProfileActionsJPanel : i64 = p_genericProfileActionsJPanel
    (jm_setGenericProfileActionsJPanel_1__hO__xGenericProfileActionsJPanel this (deref l_genericProfileActionsJPanel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActions__uset_actionsDefaultListModelHelper this (DefaultListModelHelper__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHashMap_1__hO__xHashMap this (HashMap__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__m_save_0 i64 -> i64
fn GenericProfileActions__m_save_0 (this)
    returning i64
    let this = (jI this)
    local l_idFile : i64 = (FileOutputStream__new_1 (jr_concat (jr_concat (GenericProfileActions__sget_DEFAULT_PROFILE_ACTIONS_PATH) (GenericProfileActions__u_getName_0 this)) (jgetf__XML (GenericProfileActions__uget_commonFileStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_idOutData : i64 = (DataOutputStream__new_1 (deref l_idFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_writeBytes_1__hS (deref l_idOutData) (XmlDocumentHelper__s_toString_1__hO (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__m_getFile_1__pS i64 i64 -> i64
fn GenericProfileActions__m_getFile_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_fileName : i64 = (jr_concat (jr_concat (GenericProfileActions__uget_DEFAULT_PROFILE_ACTIONS_PATH this) (deref l_name)) (jgetf__XML (GenericProfileActions__uget_commonFileStrings this)))
    return (File__new_1 (deref l_fileName))
# jsig GenericProfileActions__m_load_0 i64 -> i64
fn GenericProfileActions__m_load_0 (this)
    returning i64
    let this = (jI this)
    local l_file : i64 = (jm_getFile_1__hS this (GenericProfileActions__u_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFile_0 (deref l_file)))
        local l_idFile : i64 = (FileInputStream__new_1 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fileInit_1__hO__xFileInputStream this (deref l_idFile))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GenericProfileActions__uget_logUtil this) (jr_concat (jr_str "No Profile: ") (jr_strOf (jm_getAbsolutePath_0 (deref l_file)))) this (jr_str "Contructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericProfileActions__m_fileInit_1__pO__xFileInputStream i64 i64 -> i64
fn GenericProfileActions__m_fileInit_1__pO__xFileInputStream (this p_fileInputStream)
    returning i64
    let this = (jI this)
    let p_fileInputStream = (jI p_fileInputStream)
    local l_fileInputStream : i64 = p_fileInputStream
    local l_bytes : i64 = (jr_newArray 100000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_length : i64 = (jm_read_1__hA__xbyteA (deref l_fileInputStream) (deref l_bytes))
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
    local l_nameNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (GenericProfileActionsData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfileActions__uget_logUtil this) (jr_concat (jr_str "Number Of Profiles Specified: ") (jr_strOf (jm_getLength_0 (deref l_nameNodeList)))) this (jr_str "Contructor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75436 : bool = true
    loop ()
        if (not (deref jfirst_N75436))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75436 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nameNodeList))))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nameNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_nodeList) != 0:i64)))
            (jm_initActions_1__hO__xNodeList this (deref l_nodeList))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jthrow (Exception__new_1 (jr_concat (GenericProfileActionData__sget_NAME) (jr_str " Name Node Node Children"))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfileActions__uget_logUtil this) (jr_concat (jr_concat (jr_str "Loaded: ") (jr_strOfLong (jm_size_0 (jm_getHashMap_0 this)))) (jr_str " Configuration Profile Action(s)")) this (jr_str "Contructor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDefaultModelList_0 (jm_getDefaultListModelHelper_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__m_initActions_1__pO__xNodeList i64 i64 -> i64
fn GenericProfileActions__m_initActions_1__pO__xNodeList (this p_nodeList)
    returning i64
    let this = (jI this)
    let p_nodeList = (jI p_nodeList)
    local l_nodeList : i64 = p_nodeList
    local l_index : i64 = 0:i64
    local jfirst_N75868 : bool = true
    loop ()
        if (not (deref jfirst_N75868))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75868 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_actionNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_actionNode) != 0:i64)))
            local l_genericConfigurationProfileAction : i64 = (GenericProfileAction__new_2 (jm_getGenericProfileActionJPanel_0 (jm_getGenericProfileActionsJPanel_0 this)) (deref l_actionNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSO__xString_GenericProfileAction (jm_getHashMap_0 this) (jm_getName_0 (deref l_genericConfigurationProfileAction)) (deref l_genericConfigurationProfileAction))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (jm_getDefaultListModelHelper_0 this) (jm_getName_0 (deref l_genericConfigurationProfileAction)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jthrow (Exception__new_1 (jr_concat (GenericProfileActionData__sget_NAME) (jr_str " Node Null"))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__m_getDefaultListModelHelper_0 i64 -> i64
fn GenericProfileActions__m_getDefaultListModelHelper_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActions__uget_actionsDefaultListModelHelper this)
# jsig GenericProfileActions__m_getAction_1__pS i64 i64 -> i64
fn GenericProfileActions__m_getAction_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    return (jm_get_1__hS (jm_getHashMap_0 this) (deref l_string))
# jsig GenericProfileActions__m_add_1__pS i64 i64 -> i64
fn GenericProfileActions__m_add_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_genericProfileAction : i64 = (GenericProfileAction__new_1 (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO__xString_GenericProfileAction (jm_getHashMap_0 this) (jm_getName_0 (deref l_genericProfileAction)) (deref l_genericProfileAction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (jm_getDefaultListModelHelper_0 this) (jm_getName_0 (deref l_genericProfileAction)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDefaultModelList_0 (jm_getDefaultListModelHelper_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__m_remove_1__pS i64 i64 -> i64
fn GenericProfileActions__m_remove_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_remove_1__hS (jm_getHashMap_0 this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hS (jm_getDefaultListModelHelper_0 this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDefaultModelList_0 (jm_getDefaultListModelHelper_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActions__m_toHashMap_0 i64 -> i64
fn GenericProfileActions__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfileActions__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig GenericProfileActions__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericProfileActions__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GenericProfileActionsData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (jm_getHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionNameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_actionNameArray))
    local l_index : i64 = 0:i64
    local jfirst_N77202 : bool = true
    loop ()
        if (not (deref jfirst_N77202))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77202 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextActionName : i64 = (jr_aget (deref l_actionNameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_nextGenericProfileAction : i64 = (jm_getAction_1__hS this (deref l_nextActionName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_nextGenericProfileAction) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig GenericProfileActions__m_toXmlDoc_0 i64 -> i64
fn GenericProfileActions__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (DomDocumentHelper__s_create_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_document) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig GenericProfileActions__m_getGenericProfileActionsJPanel_0 i64 -> i64
fn GenericProfileActions__m_getGenericProfileActionsJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActions__uget_genericProfileActionsJPanel this)
# jsig GenericProfileActions__m_setGenericProfileActionsJPanel_1__pO__xGenericProfileActionsJPanel i64 i64 -> i64
fn GenericProfileActions__m_setGenericProfileActionsJPanel_1__pO__xGenericProfileActionsJPanel (this p_genericProfileActionsJPanel)
    returning i64
    let this = (jI this)
    let p_genericProfileActionsJPanel = (jI p_genericProfileActionsJPanel)
    local l_genericProfileActionsJPanel : i64 = p_genericProfileActionsJPanel
    (GenericProfileActions__uset_genericProfileActionsJPanel this (deref l_genericProfileActionsJPanel))
    return 0:i64
# jsig GenericProfileActions__m_getHashMap_0 i64 -> i64
fn GenericProfileActions__m_getHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActions__uget_hashMap this)
# jsig GenericProfileActions__m_setHashMap_1__pO__xHashMap i64 i64 -> i64
fn GenericProfileActions__m_setHashMap_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (GenericProfileActions__uset_hashMap this (deref l_hashMap))
    return 0:i64
# jsig GenericProfileActions__m_getName_0 i64 -> i64
fn GenericProfileActions__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActions__uget_name this)
# jsig GenericProfileActions__m_setName_1__pS i64 i64 -> i64
fn GenericProfileActions__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GenericProfileActions__uset_name this (deref l_name))
    return 0:i64

