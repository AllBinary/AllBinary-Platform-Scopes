#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.ai
# jclass ArtificialIntelligenceFactory extends Object implements ArtificialIntelligenceFactoryInterface
global ArtificialIntelligenceFactory__sinit = 0:i64
# jsig ArtificialIntelligenceFactory__clinit -> i64
fn ArtificialIntelligenceFactory__clinit ()
    returning i64
    if ((deref ArtificialIntelligenceFactory__sinit) != 0:i64)
        return 0:i64
    ArtificialIntelligenceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ArtificialIntelligenceFactory__initFields i64 -> i64
fn ArtificialIntelligenceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ArtificialIntelligenceFactory__init_0 i64 -> i64
fn ArtificialIntelligenceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ArtificialIntelligenceFactory__initFields this)
# jsig ArtificialIntelligenceFactory__new_0 -> i64
fn ArtificialIntelligenceFactory__new_0 ()
    returning i64
    (ArtificialIntelligenceFactory__clinit)
    local this : i64 = (jnew (deref jcid_ArtificialIntelligenceFactory) (deref jsize_ArtificialIntelligenceFactory))
    (ArtificialIntelligenceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ArtificialIntelligenceFactory__m_getInstance_1__pO__xAny i64 i64 -> i64
fn ArtificialIntelligenceFactory__m_getInstance_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

