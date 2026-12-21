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
# jclass UserView extends HttpStoreComponentView
# jfield UserView logUtil user
global UserView__sinit = 0:i64
# jsig UserView__clinit -> i64
fn UserView__clinit ()
    returning i64
    if ((deref UserView__sinit) != 0:i64)
        return 0:i64
    UserView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig UserView__initFields i64 -> i64
fn UserView__initFields (this)
    returning i64
    let this = (jI this)
    (UserView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserView__init_1 i64 i64 -> i64
fn UserView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserView__initFields this)
    return 0:i64
# jsig UserView__new_1 i64 -> i64
fn UserView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (UserView__clinit)
    local this : i64 = (jnew (deref jcid_UserView) (deref jsize_UserView))
    (UserView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserView__m_addDomNodeInterfaces_0 i64 -> i64
fn UserView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this (UserDomNode__new_1 (UserView__uget_user this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserView__m_view_0 i64 -> i64
fn UserView__m_view_0 (this)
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
            (jm_put_4__hSOSU (UserView__uget_logUtil this) (jgetf_EXCEPTION (UserView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

