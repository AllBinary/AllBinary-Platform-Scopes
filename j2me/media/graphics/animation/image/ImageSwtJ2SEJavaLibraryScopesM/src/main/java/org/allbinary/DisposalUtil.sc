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
# jpackage org.allbinary
# jclass DisposalUtil extends Object
# jfield DisposalUtil commonStrings
global DisposalUtil__sinit = 0:i64
global DisposalUtil__sv_instance = 0:i64
# jsig DisposalUtil__sget_instance -> i64
fn DisposalUtil__sget_instance ()
    returning i64
    (DisposalUtil__clinit)
    return (deref DisposalUtil__sv_instance)
# jsig DisposalUtil__sset_instance i64 -> i64
fn DisposalUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (DisposalUtil__clinit)
    DisposalUtil__sv_instance = v
    return v
# jsig DisposalUtil__clinit -> i64
fn DisposalUtil__clinit ()
    returning i64
    if ((deref DisposalUtil__sinit) != 0:i64)
        return 0:i64
    DisposalUtil__sinit = 1:i64
    (Object__clinit)
    DisposalUtil__sv_instance = (DisposalUtil__new_0)
    return 0:i64
# jsig DisposalUtil__initFields i64 -> i64
fn DisposalUtil__initFields (this)
    returning i64
    let this = (jI this)
    (DisposalUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DisposalUtil__init_0 i64 -> i64
fn DisposalUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DisposalUtil__initFields this)
# jsig DisposalUtil__new_0 -> i64
fn DisposalUtil__new_0 ()
    returning i64
    (DisposalUtil__clinit)
    local this : i64 = (jnew (deref jcid_DisposalUtil) (deref jsize_DisposalUtil))
    (DisposalUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DisposalUtil__s_getInstance_0 -> i64
fn DisposalUtil__s_getInstance_0 ()
    returning i64
    (DisposalUtil__clinit)
    return (DisposalUtil__sget_instance)
# jsig DisposalUtil__m_disposeImage_1__pO__xImage i64 i64 -> i64
fn DisposalUtil__m_disposeImage_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    if (jt (jb ((deref l_image) == 0:i64)))
        return 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_mutableImage : i64 = (deref l_image)
        (jm_disposeResource_1__hO__xResource this (jm_getImage_0 (deref l_mutableImage)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    return 0:i64
# jsig DisposalUtil__m_disposeResource_1__pO__xResource i64 i64 -> i64
fn DisposalUtil__m_disposeResource_1__pO__xResource (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    if (jt (jnot (jm_isDisposed_0 (deref l_resource))))
        (jr_println (jgetf_CLOSE (DisposalUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_dispose_0 (deref l_resource))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

