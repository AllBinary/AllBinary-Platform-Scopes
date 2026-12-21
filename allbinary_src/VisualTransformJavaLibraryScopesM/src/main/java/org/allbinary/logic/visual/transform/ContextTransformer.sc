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
# jpackage org.allbinary.logic.visual.transform
# jclass ContextTransformer extends BasicTransformer
global ContextTransformer__sinit = 0:i64
# jsig ContextTransformer__clinit -> i64
fn ContextTransformer__clinit ()
    returning i64
    if ((deref ContextTransformer__sinit) != 0:i64)
        return 0:i64
    ContextTransformer__sinit = 1:i64
    (BasicTransformer__clinit)
    return 0:i64
# jsig ContextTransformer__initFields i64 -> i64
fn ContextTransformer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ContextTransformer__init_2 i64 i64 i64 -> i64
fn ContextTransformer__init_2 (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (BasicTransformer__init_2 this (deref l_abeClientInformation) (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextTransformer__initFields this)
    (jm_setURIResolver_1__hO__xURIResolver this (ContextUriResolver__new_1 (jm_getURIResolver_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextTransformer__new_2 i64 i64 -> i64
fn ContextTransformer__new_2 (p_abeClientInformation p_transformInfoInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (ContextTransformer__clinit)
    local this : i64 = (jnew (deref jcid_ContextTransformer) (deref jsize_ContextTransformer))
    (ContextTransformer__init_2 (deref this) p_abeClientInformation p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

