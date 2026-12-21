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
# jclass NoThirdPartyStore extends ThirdPartyStore
global NoThirdPartyStore__sinit = 0:i64
# jsig NoThirdPartyStore__clinit -> i64
fn NoThirdPartyStore__clinit ()
    returning i64
    if ((deref NoThirdPartyStore__sinit) != 0:i64)
        return 0:i64
    NoThirdPartyStore__sinit = 1:i64
    (ThirdPartyStore__clinit)
    return 0:i64
# jsig NoThirdPartyStore__initFields i64 -> i64
fn NoThirdPartyStore__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoThirdPartyStore__init_0 i64 -> i64
fn NoThirdPartyStore__init_0 (this)
    returning i64
    let this = (jI this)
    (ThirdPartyStore__init_1 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoThirdPartyStore__initFields this)
    return 0:i64
# jsig NoThirdPartyStore__new_0 -> i64
fn NoThirdPartyStore__new_0 ()
    returning i64
    (NoThirdPartyStore__clinit)
    local this : i64 = (jnew (deref jcid_NoThirdPartyStore) (deref jsize_NoThirdPartyStore))
    (NoThirdPartyStore__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoThirdPartyStore__m_authorize_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn NoThirdPartyStore__m_authorize_1__pO__xAbeClientInformationInterface (this p_clientInformationInterface)
    returning i64
    let this = (jI this)
    let p_clientInformationInterface = (jI p_clientInformationInterface)
    local l_clientInformationInterface : i64 = p_clientInformationInterface
    (jm_setAuthorized_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

