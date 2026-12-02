# Generated Code Do Not Modify
# jpackage org.allbinary.animation
# jclass NullIndexedAnimation extends IndexedAnimation
global NullIndexedAnimation__sinit = 0:i64
# jsig NullIndexedAnimation__clinit -> i64
fn NullIndexedAnimation__clinit ()
    returning i64
    if ((deref NullIndexedAnimation__sinit) != 0:i64)
        return 0:i64
    NullIndexedAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig NullIndexedAnimation__initFields i64 -> i64
fn NullIndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullIndexedAnimation__init_1 i64 i64 -> i64
fn NullIndexedAnimation__init_1 (this p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullIndexedAnimation__initFields this)
    return 0:i64
# jsig NullIndexedAnimation__new_1 i64 -> i64
fn NullIndexedAnimation__new_1 (p_animationBehavior)
    returning i64
    let p_animationBehavior = (jI p_animationBehavior)
    (NullIndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_NullIndexedAnimation) (deref jsize_NullIndexedAnimation))
    (NullIndexedAnimation__init_1 (deref this) p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullIndexedAnimation__m_getAnimationSize_0 i64 -> i64
fn NullIndexedAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

