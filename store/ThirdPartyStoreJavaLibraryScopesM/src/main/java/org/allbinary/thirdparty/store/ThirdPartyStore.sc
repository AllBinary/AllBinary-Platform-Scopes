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
# jpackage org.allbinary.thirdparty.store
# jclass ThirdPartyStore extends Object
# jfield ThirdPartyStore authorized name
global ThirdPartyStore__sinit = 0:i64
# jsig ThirdPartyStore__clinit -> i64
fn ThirdPartyStore__clinit ()
    returning i64
    if ((deref ThirdPartyStore__sinit) != 0:i64)
        return 0:i64
    ThirdPartyStore__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ThirdPartyStore__initFields i64 -> i64
fn ThirdPartyStore__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyStore__init_1 i64 i64 -> i64
fn ThirdPartyStore__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThirdPartyStore__initFields this)
    (ThirdPartyStore__uset_name this (deref l_name))
    return 0:i64
# jsig ThirdPartyStore__new_1 i64 -> i64
fn ThirdPartyStore__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (ThirdPartyStore__clinit)
    local this : i64 = (jnew (deref jcid_ThirdPartyStore) (deref jsize_ThirdPartyStore))
    (ThirdPartyStore__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThirdPartyStore__m_authorize_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn ThirdPartyStore__m_authorize_1__pO__xAbeClientInformationInterface (this p_clientInformationInterface)
    returning i64
    let this = (jI this)
    let p_clientInformationInterface = (jI p_clientInformationInterface)
    local l_clientInformationInterface : i64 = p_clientInformationInterface
    return 0:i64
# jsig ThirdPartyStore__m_isAuthorized_0 i64 -> i64
fn ThirdPartyStore__m_isAuthorized_0 (this)
    returning i64
    let this = (jI this)
    return (ThirdPartyStore__uget_authorized this)
# jsig ThirdPartyStore__m_setAuthorized_1__pZ i64 i64 -> i64
fn ThirdPartyStore__m_setAuthorized_1__pZ (this p_authorized)
    returning i64
    let this = (jI this)
    let p_authorized = (jI p_authorized)
    local l_authorized : i64 = p_authorized
    (ThirdPartyStore__uset_authorized this (deref l_authorized))
    return 0:i64
# jsig ThirdPartyStore__m_getName_0 i64 -> i64
fn ThirdPartyStore__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (ThirdPartyStore__uget_name this)

