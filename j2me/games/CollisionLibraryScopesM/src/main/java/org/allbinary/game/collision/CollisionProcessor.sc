# Generated Code Do Not Modify
# jpackage org.allbinary.game.collision
# jclass CollisionProcessor extends Object
global CollisionProcessor__sinit = 0:i64
# jsig CollisionProcessor__clinit -> i64
fn CollisionProcessor__clinit ()
    returning i64
    if ((deref CollisionProcessor__sinit) != 0:i64)
        return 0:i64
    CollisionProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CollisionProcessor__initFields i64 -> i64
fn CollisionProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollisionProcessor__init_0 i64 -> i64
fn CollisionProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CollisionProcessor__initFields this)
# jsig CollisionProcessor__new_0 -> i64
fn CollisionProcessor__new_0 ()
    returning i64
    (CollisionProcessor__clinit)
    local this : i64 = (jnew (deref jcid_CollisionProcessor) (deref jsize_CollisionProcessor))
    (CollisionProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollisionProcessor__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer i64 i64 i64 -> i64
fn CollisionProcessor__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer (this p_myLayer p_myLayer2)
    returning i64
    let this = (jI this)
    let p_myLayer = (jI p_myLayer)
    let p_myLayer2 = (jI p_myLayer2)
    local l_myLayer : i64 = p_myLayer
    local l_myLayer2 : i64 = p_myLayer2
    return 0:i64

