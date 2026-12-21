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
# jpackage views.generic.user
# jclass UsersView extends HttpStoreComponentView implements DomNodeInterface
# jfield UsersView logUtil userVector
global UsersView__sinit = 0:i64
# jsig UsersView__clinit -> i64
fn UsersView__clinit ()
    returning i64
    if ((deref UsersView__sinit) != 0:i64)
        return 0:i64
    UsersView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig UsersView__initFields i64 -> i64
fn UsersView__initFields (this)
    returning i64
    let this = (jI this)
    (UsersView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UsersView__init_1 i64 i64 -> i64
fn UsersView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UsersView__initFields this)
    return 0:i64
# jsig UsersView__new_1 i64 -> i64
fn UsersView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (UsersView__clinit)
    local this : i64 = (jnew (deref jcid_UsersView) (deref jsize_UsersView))
    (UsersView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UsersView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UsersView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_usersNode : i64 = (jm_createElement_1__hS (deref l_document) (UsersData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (UsersView__uget_userVector this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N73468 : bool = true
        loop ()
            if (not (deref jfirst_N73468))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73468 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_userInterface : i64 = (jm_get_1__hI (UsersView__uget_userVector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_userInterface) != 0:i64)))
                local l_node : i64 = (jm_toXmlNode_1__hO__xDocument (UserDomNode__new_1 (deref l_userInterface)) (deref l_document))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hO__xNode (deref l_usersNode) (deref l_node))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_putF_3__hSOS (UsersView__uget_logUtil this) (jr_str "UserHelper") this (jr_str "toXmlNode"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_usersNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UsersView__uget_logUtil this) (jgetf_FAILURE (UsersView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UsersView__m_addDomNodeInterfaces_0 i64 -> i64
fn UsersView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UsersView__m_view_0 i64 -> i64
fn UsersView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addDomNodeInterfaces_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (HttpStoreComponentView__m_view_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UsersView__uget_logUtil this) (jgetf_EXCEPTION (UsersView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

