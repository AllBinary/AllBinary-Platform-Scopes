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
# jpackage org.allbinary.media.audio
# jclass CompositeSound extends Sound
global CompositeSound__sinit = 0:i64
# jsig CompositeSound__clinit -> i64
fn CompositeSound__clinit ()
    returning i64
    if ((deref CompositeSound__sinit) != 0:i64)
        return 0:i64
    CompositeSound__sinit = 1:i64
    (Sound__clinit)
    return 0:i64
# jsig CompositeSound__initFields i64 -> i64
fn CompositeSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CompositeSound__init_1 i64 i64 -> i64
fn CompositeSound__init_1 (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    (Sound__init_1 this (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeSound__initFields this)
    return 0:i64
# jsig CompositeSound__new_1 i64 -> i64
fn CompositeSound__new_1 (p_resource)
    returning i64
    let p_resource = (jI p_resource)
    (CompositeSound__clinit)
    local this : i64 = (jnew (deref jcid_CompositeSound) (deref jsize_CompositeSound))
    (CompositeSound__init_1 (deref this) p_resource)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompositeSound__m_init_0 i64 -> i64
fn CompositeSound__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_setPlayerP_1__hO__xPlayerComposite this (PlayerComposite__new_2 (AllBinaryMediaManager__s_createPlayer_1__hU (jm_getResource_0 this)) 570:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

