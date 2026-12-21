# Generated Code Do Not Modify
# jpackage org.allbinary.game.collision
# jclass CollisionThreedProcessor extends CollisionProcessor
global CollisionThreedProcessor__sinit = 0:i64
# jsig CollisionThreedProcessor__clinit -> i64
fn CollisionThreedProcessor__clinit ()
    returning i64
    if ((deref CollisionThreedProcessor__sinit) != 0:i64)
        return 0:i64
    CollisionThreedProcessor__sinit = 1:i64
    (CollisionProcessor__clinit)
    return 0:i64
# jsig CollisionThreedProcessor__initFields i64 -> i64
fn CollisionThreedProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollisionThreedProcessor__init_0 i64 -> i64
fn CollisionThreedProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (CollisionProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CollisionThreedProcessor__initFields this)
# jsig CollisionThreedProcessor__new_0 -> i64
fn CollisionThreedProcessor__new_0 ()
    returning i64
    (CollisionThreedProcessor__clinit)
    local this : i64 = (jnew (deref jcid_CollisionThreedProcessor) (deref jsize_CollisionThreedProcessor))
    (CollisionThreedProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollisionThreedProcessor__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer i64 i64 i64 -> i64
fn CollisionThreedProcessor__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer (this p_myLayer p_myLayer2)
    returning i64
    let this = (jI this)
    let p_myLayer = (jI p_myLayer)
    let p_myLayer2 = (jI p_myLayer2)
    local l_myLayer : i64 = p_myLayer
    local l_myLayer2 : i64 = p_myLayer2
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getXP_0 (deref l_myLayer2)) >= (jm_getX2_0 (deref l_myLayer))))) or (jt (jb ((jm_getYP_0 (deref l_myLayer2)) >= (jm_getY2_0 (deref l_myLayer)))))))) or (jt (jb ((jm_getX2_0 (deref l_myLayer2)) <= (jm_getXP_0 (deref l_myLayer)))))))) or (jt (jb ((jm_getY2_0 (deref l_myLayer2)) <= (jm_getYP_0 (deref l_myLayer)))))))) or (jt (jb ((jm_getZP_0 (deref l_myLayer2)) < (jm_getZ2_0 (deref l_myLayer)))))))) or (jt (jb ((jm_getZ2_0 (deref l_myLayer2)) > (jm_getZP_0 (deref l_myLayer))))))))
        return 0:i64
    else
        return 1:i64

