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
# jpackage org.allbinary.business.user.commerce.money.tax
# jclass TaxFactory extends Object
# jfield TaxFactory logUtil commonStrings TAXATIONFILENAME
global TaxFactory__sinit = 0:i64
global TaxFactory__sv_instance = 0:i64
# jsig TaxFactory__sget_instance -> i64
fn TaxFactory__sget_instance ()
    returning i64
    (TaxFactory__clinit)
    return (deref TaxFactory__sv_instance)
# jsig TaxFactory__sset_instance i64 -> i64
fn TaxFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TaxFactory__clinit)
    TaxFactory__sv_instance = v
    return v
# jsig TaxFactory__clinit -> i64
fn TaxFactory__clinit ()
    returning i64
    if ((deref TaxFactory__sinit) != 0:i64)
        return 0:i64
    TaxFactory__sinit = 1:i64
    (Object__clinit)
    TaxFactory__sv_instance = (TaxFactory__new_0)
    return 0:i64
# jsig TaxFactory__initFields i64 -> i64
fn TaxFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TaxFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TaxFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TaxFactory__uset_TAXATIONFILENAME this (jr_str "taxationMethod.xml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TaxFactory__s_getInstance_0 -> i64
fn TaxFactory__s_getInstance_0 ()
    returning i64
    (TaxFactory__clinit)
    return (TaxFactory__sget_instance)
# jsig TaxFactory__init_0 i64 -> i64
fn TaxFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TaxFactory__initFields this)
    return 0:i64
# jsig TaxFactory__new_0 -> i64
fn TaxFactory__new_0 ()
    returning i64
    (TaxFactory__clinit)
    local this : i64 = (jnew (deref jcid_TaxFactory) (deref jsize_TaxFactory))
    (TaxFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TaxFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_StoreFrontInterface i64 i64 i64 -> i64
fn TaxFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_StoreFrontInterface (this p_abeClientInformation p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "generic"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "taxes"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (TaxFactory__uget_TAXATIONFILENAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_transformInfoObjectConfigData : i64 = (TransformInfoObjectConfigData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_data : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (deref l_transformInfoObjectConfigData)) (jgetf_ENCRYPTED_EXTENSION (deref l_transformInfoObjectConfigData))) (deref l_abPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_data))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_taxNameNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (TaxData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74206 : bool = true
    loop ()
        if (not (deref jfirst_N74206))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74206 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_taxNameNodeList))))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_taxNameNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_nodeList) != 0:i64)))
            local l_classNameNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (DynamicObjectData__sget_NAME) (deref l_nodeList))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_classNameNode) != 0:i64)))
                local l_className : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_classNameNode))
                if ((deref jexc) != 0:i64)
                    break;
                return (jm_getInstance_2__hOS__xAbeClientInformationInterface_String (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_className))
            else
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAX (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (TaxFactory__uget_logUtil this) (jr_str "Class Node Null") this (jgetf_GET_INSTANCE (TaxFactory__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAX (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (TaxFactory__uget_logUtil this) (jr_str "Tax Name Node Node Children") this (jgetf_GET_INSTANCE (TaxFactory__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SimpleStateTaxModule__new_0)

