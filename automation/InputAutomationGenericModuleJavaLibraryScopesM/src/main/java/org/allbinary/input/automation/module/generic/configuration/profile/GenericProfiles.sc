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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile
# jclass GenericProfiles extends Object implements DomNodeInterface DomDocumentMappingInterface
# jfield GenericProfiles logUtil hashMap profilesDefaultListModelHelper fileName
global GenericProfiles__sinit = 0:i64
global GenericProfiles__sv_DEFAULT_PROFILES_PATH = 0:i64
# jsig GenericProfiles__sget_DEFAULT_PROFILES_PATH -> i64
fn GenericProfiles__sget_DEFAULT_PROFILES_PATH ()
    returning i64
    (GenericProfiles__clinit)
    return (deref GenericProfiles__sv_DEFAULT_PROFILES_PATH)
# jsig GenericProfiles__sset_DEFAULT_PROFILES_PATH i64 -> i64
fn GenericProfiles__sset_DEFAULT_PROFILES_PATH (v)
    returning i64
    let v = (jI v)
    (GenericProfiles__clinit)
    GenericProfiles__sv_DEFAULT_PROFILES_PATH = v
    return v
global GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH = 0:i64
# jsig GenericProfiles__sget_DEFAULT_PROFILE_ACTIONS_PATH -> i64
fn GenericProfiles__sget_DEFAULT_PROFILE_ACTIONS_PATH ()
    returning i64
    (GenericProfiles__clinit)
    return (deref GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH)
# jsig GenericProfiles__sset_DEFAULT_PROFILE_ACTIONS_PATH i64 -> i64
fn GenericProfiles__sset_DEFAULT_PROFILE_ACTIONS_PATH (v)
    returning i64
    let v = (jI v)
    (GenericProfiles__clinit)
    GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH = v
    return v
global GenericProfiles__sv_DEFAULT_FILE = 0:i64
# jsig GenericProfiles__sget_DEFAULT_FILE -> i64
fn GenericProfiles__sget_DEFAULT_FILE ()
    returning i64
    (GenericProfiles__clinit)
    return (deref GenericProfiles__sv_DEFAULT_FILE)
# jsig GenericProfiles__sset_DEFAULT_FILE i64 -> i64
fn GenericProfiles__sset_DEFAULT_FILE (v)
    returning i64
    let v = (jI v)
    (GenericProfiles__clinit)
    GenericProfiles__sv_DEFAULT_FILE = v
    return v
# jsig GenericProfiles__clinit -> i64
fn GenericProfiles__clinit ()
    returning i64
    if ((deref GenericProfiles__sinit) != 0:i64)
        return 0:i64
    GenericProfiles__sinit = 1:i64
    (Object__clinit)
    GenericProfiles__sv_DEFAULT_PROFILES_PATH = (jr_str "./modules/configs/profiles/")
    GenericProfiles__sv_DEFAULT_PROFILE_ACTIONS_PATH = (jr_concat (GenericProfiles__sget_DEFAULT_PROFILES_PATH) (jr_str "actions/"))
    GenericProfiles__sv_DEFAULT_FILE = (jr_concat (GenericProfiles__sget_DEFAULT_PROFILES_PATH) (jr_str "profiles.xml"))
    return 0:i64
# jsig GenericProfiles__initFields i64 -> i64
fn GenericProfiles__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfiles__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfiles__init_1 i64 i64 -> i64
fn GenericProfiles__init_1 (this p_fileName)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    local l_fileName : i64 = p_fileName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfiles__initFields this)
    (GenericProfiles__uset_fileName this (deref l_fileName))
    (GenericProfiles__uset_profilesDefaultListModelHelper this (DefaultListModelHelper__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfiles__uset_hashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFile_0 (File__new_1 (deref l_fileName))))
        local l_bytes : i64 = (jr_newArray 100000:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_idFile : i64 = (FileInputStream__new_1 (deref l_fileName))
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
        local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (GenericProfilesData__sget_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (GenericProfiles__uget_logUtil this) (jr_concat (jr_str "Number Of Profiles Specified: ") (jr_strOf (jm_getLength_0 (deref l_nodeList)))) this (jr_str "Contructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_nodeList) != 0:i64)))
            (jm_initProfiles_1__hU this (jm_item_1__hI (deref l_nodeList) 0:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_concat (GenericProfileActionData__sget_NAME) (jr_str " Name Node Node Children"))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_putF_3__hSOS (GenericProfiles__uget_logUtil this) (jr_concat (jr_concat (jr_str "Loaded: ") (jr_strOfLong (jm_size_0 (GenericProfiles__uget_hashMap this)))) (jr_str " Configuration Profile Actions")) this (jr_str "Contructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GenericProfiles__uget_logUtil this) (jr_concat (jr_str "No Generic Profile: ") (deref l_fileName)) this (jr_str "Contructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_initDefaultModelList_0 (jm_getDefaultListModelHelper_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfiles__new_1 i64 -> i64
fn GenericProfiles__new_1 (p_fileName)
    returning i64
    let p_fileName = (jI p_fileName)
    (GenericProfiles__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfiles) (deref jsize_GenericProfiles))
    (GenericProfiles__init_1 (deref this) p_fileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfiles__m_initProfiles_1__pO__xNode i64 i64 -> i64
fn GenericProfiles__m_initProfiles_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73060 : bool = true
    loop ()
        if (not (deref jfirst_N73060))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73060 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_profileNameNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_profileNameNode)) (GenericProfileData__sget_NAME)) == 0:i64)))
            local l_genericProfile : i64 = (GenericProfile__new_1 (deref l_profileNameNode))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSO__xString_GenericProfile (GenericProfiles__uget_hashMap this) (jm_getName_0 (deref l_genericProfile)) (deref l_genericProfile))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (jm_getDefaultListModelHelper_0 this) (jm_getName_0 (deref l_genericProfile)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfiles__m_getDefaultListModelHelper_0 i64 -> i64
fn GenericProfiles__m_getDefaultListModelHelper_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfiles__uget_profilesDefaultListModelHelper this)
# jsig GenericProfiles__m_get_1__pS i64 i64 -> i64
fn GenericProfiles__m_get_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_genericProfile : i64 = (jm_get_1__hS (GenericProfiles__uget_hashMap this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_genericProfile) == 0:i64)))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (GenericProfiles__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "No Generic Profile Named: ") (deref l_name)) (jr_str " availability was: ")) (jr_strOf (GenericProfiles__uget_hashMap this))) this (jgetf_GET (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_genericProfile)
# jsig GenericProfiles__m_add_1__pS i64 i64 -> i64
fn GenericProfiles__m_add_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_put_2__hSO__xString_GenericProfile (GenericProfiles__uget_hashMap this) (deref l_name) (GenericProfile__new_1 (deref l_name)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (jm_getDefaultListModelHelper_0 this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDefaultModelList_0 (jm_getDefaultListModelHelper_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfiles__m_remove_1__pS i64 i64 -> i64
fn GenericProfiles__m_remove_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_remove_1__hS (GenericProfiles__uget_hashMap this) (deref l_name))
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
# jsig GenericProfiles__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericProfiles__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GenericProfilesData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (GenericProfiles__uget_hashMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_nameArray))
    local l_index : i64 = 0:i64
    local jfirst_N74364 : bool = true
    loop ()
        if (not (deref jfirst_N74364))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74364 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_genericProfile : i64 = (jm_get_1__hO__xString (GenericProfiles__uget_hashMap this) (jr_aget (deref l_nameArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_genericProfile) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig GenericProfiles__m_toXmlDoc_0 i64 -> i64
fn GenericProfiles__m_toXmlDoc_0 (this)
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
# jsig GenericProfiles__m_save_0 i64 -> i64
fn GenericProfiles__m_save_0 (this)
    returning i64
    let this = (jI this)
    local l_idFile : i64 = (FileOutputStream__new_1 (GenericProfiles__uget_fileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_idOutData : i64 = (DataOutputStream__new_1 (deref l_idFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_documentString : i64 = (XmlDocumentHelper__s_toString_1__hO (jm_toXmlDoc_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_writeBytes_1__hS (deref l_idOutData) (deref l_documentString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

