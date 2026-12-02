#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.logic.system.security.licensing
# jclass ClientInformationFactory extends Object
global ClientInformationFactory__sinit = 0:i64
# jsig ClientInformationFactory__clinit -> i64
fn ClientInformationFactory__clinit ()
    returning i64
    if ((deref ClientInformationFactory__sinit) != 0:i64)
        return 0:i64
    ClientInformationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ClientInformationFactory__initFields i64 -> i64
fn ClientInformationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ClientInformationFactory__init_0 i64 -> i64
fn ClientInformationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ClientInformationFactory__initFields this)
# jsig ClientInformationFactory__new_0 -> i64
fn ClientInformationFactory__new_0 ()
    returning i64
    (ClientInformationFactory__clinit)
    local this : i64 = (jnew (deref jcid_ClientInformationFactory) (deref jsize_ClientInformationFactory))
    (ClientInformationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ClientInformationFactory__m_getInstance_0 i64 -> i64
fn ClientInformationFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (deref l_logUtil) (jgetf_NOT_IMPLEMENTED (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ClientInformation__new_4 (jgetf_NULL_STRING (deref l_stringUtil)) (jgetf_NULL_STRING (deref l_stringUtil)) (jgetf_NULL_STRING (deref l_stringUtil)) (jgetf_NULL_STRING (deref l_stringUtil)))

