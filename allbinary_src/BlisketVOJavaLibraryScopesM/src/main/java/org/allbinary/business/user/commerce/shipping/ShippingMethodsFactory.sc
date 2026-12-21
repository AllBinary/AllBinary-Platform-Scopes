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
# jpackage org.allbinary.business.user.commerce.shipping
# jclass ShippingMethodsFactory extends Object
# jfield ShippingMethodsFactory defaultShippingMethodInterface document shippingVector
global ShippingMethodsFactory__sinit = 0:i64
global ShippingMethodsFactory__sv_SHIPPINGMETHODSFILEPATHSTRING = 0:i64
# jsig ShippingMethodsFactory__sget_SHIPPINGMETHODSFILEPATHSTRING -> i64
fn ShippingMethodsFactory__sget_SHIPPINGMETHODSFILEPATHSTRING ()
    returning i64
    (ShippingMethodsFactory__clinit)
    return (deref ShippingMethodsFactory__sv_SHIPPINGMETHODSFILEPATHSTRING)
# jsig ShippingMethodsFactory__sset_SHIPPINGMETHODSFILEPATHSTRING i64 -> i64
fn ShippingMethodsFactory__sset_SHIPPINGMETHODSFILEPATHSTRING (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsFactory__clinit)
    ShippingMethodsFactory__sv_SHIPPINGMETHODSFILEPATHSTRING = v
    return v
global ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME = 0:i64
# jsig ShippingMethodsFactory__sget_SHIPPINGMETHODSFILENAME -> i64
fn ShippingMethodsFactory__sget_SHIPPINGMETHODSFILENAME ()
    returning i64
    (ShippingMethodsFactory__clinit)
    return (deref ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME)
# jsig ShippingMethodsFactory__sset_SHIPPINGMETHODSFILENAME i64 -> i64
fn ShippingMethodsFactory__sset_SHIPPINGMETHODSFILENAME (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsFactory__clinit)
    ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME = v
    return v
# jsig ShippingMethodsFactory__clinit -> i64
fn ShippingMethodsFactory__clinit ()
    returning i64
    if ((deref ShippingMethodsFactory__sinit) != 0:i64)
        return 0:i64
    ShippingMethodsFactory__sinit = 1:i64
    (Object__clinit)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sep : i64 = (jgetf_SEPARATOR (AbPathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "generic"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "shipping"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodsFactory__uset_SHIPPINGMETHODSFILEPATHSTRING 0:i64 (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    ShippingMethodsFactory__sv_SHIPPINGMETHODSFILENAME = (jr_str "shippingMethods.xml")
    return 0:i64
# jsig ShippingMethodsFactory__initFields i64 -> i64
fn ShippingMethodsFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShippingMethodsFactory__init_2 i64 i64 i64 -> i64
fn ShippingMethodsFactory__init_2 (this p_abeClientInformation p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodsFactory__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sep : i64 = (jgetf_SEPARATOR (AbPathData__s_getInstance_0))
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
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingMethodsFactory__sget_SHIPPINGMETHODSFILEPATHSTRING))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (ShippingMethodsFactory__uget_SHIPPINGMETHODSFILENAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_data : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0))) (deref l_abPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodsFactory__uset_document this (DomDocumentHelper__s_create_1__hS (deref l_data)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodsFactory__uset_shippingVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (ShippingMethodsFactory__uget_document this) (ShippingMethodsData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73852 : bool = true
    loop ()
        if (not (deref jfirst_N73852))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73852 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingMethodNodeChildren : i64 = (jm_getChildNodes_0 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingMethodNameNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (ShippingMethodData__sget_NAME) (deref l_shippingMethodNodeChildren))
        if ((deref jexc) != 0:i64)
            break;
        local l_classNameNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DynamicObjectData__sget_NAME) (jm_getChildNodes_0 (deref l_shippingMethodNameNode)))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingMethodClassName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_classNameNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingMethodInterface : i64 = (jm_getInstance_2__hOS__xAbeClientInformationInterface_String (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_shippingMethodClassName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xShippingInterface (ShippingMethodsFactory__uget_shippingVector this) (deref l_shippingMethodInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_defaultShippingMethodNameNode : i64 = (DomSearchHelper__s_getNode_2__hSU (ShippingMethodData__sget_DEFAULT) (jm_getChildNodes_0 (deref l_shippingMethodNameNode)))
        if ((deref jexc) != 0:i64)
            break;
        local l_defaultShippingMethodNameNodeValue : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_defaultShippingMethodNameNode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_defaultShippingMethodNameNodeValue) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_defaultShippingMethodNameNodeValue) (ShippingMethodData__sget_DEFAULT)) == 0:i64))))))
            (ShippingMethodsFactory__uset_defaultShippingMethodInterface this (deref l_shippingMethodInterface))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (ShippingMethodsFactory__uget_shippingVector this)) < 1:i64)))
        (ShippingMethodsFactory__uset_defaultShippingMethodInterface this (BasicWeightShippingModuleView__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (ShippingMethodsFactory__uget_shippingVector this) (ShippingMethodsFactory__uget_defaultShippingMethodInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xNoShippingModuleView (ShippingMethodsFactory__uget_shippingVector this) (NoShippingModuleView__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ShippingMethodsFactory__new_2 i64 i64 -> i64
fn ShippingMethodsFactory__new_2 (p_abeClientInformation p_storeFrontInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (ShippingMethodsFactory__clinit)
    local this : i64 = (jnew (deref jcid_ShippingMethodsFactory) (deref jsize_ShippingMethodsFactory))
    (ShippingMethodsFactory__init_2 (deref this) p_abeClientInformation p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingMethodsFactory__m_getInstance_0 i64 -> i64
fn ShippingMethodsFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingMethodsFactory__uget_shippingVector this)
# jsig ShippingMethodsFactory__m_getDefaultInstance_0 i64 -> i64
fn ShippingMethodsFactory__m_getDefaultInstance_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingMethodsFactory__uget_defaultShippingMethodInterface this)

