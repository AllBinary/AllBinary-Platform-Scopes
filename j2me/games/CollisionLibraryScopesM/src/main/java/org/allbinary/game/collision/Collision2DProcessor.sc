# Generated Code Do Not Modify
# jpackage org.allbinary.game.collision
# jclass Collision2DProcessor extends CollisionProcessor
global Collision2DProcessor__sinit = 0:i64
# jsig Collision2DProcessor__clinit -> i64
fn Collision2DProcessor__clinit ()
    returning i64
    if ((deref Collision2DProcessor__sinit) != 0:i64)
        return 0:i64
    Collision2DProcessor__sinit = 1:i64
    (CollisionProcessor__clinit)
    return 0:i64
# jsig Collision2DProcessor__initFields i64 -> i64
fn Collision2DProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Collision2DProcessor__init_0 i64 -> i64
fn Collision2DProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (CollisionProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Collision2DProcessor__initFields this)
# jsig Collision2DProcessor__new_0 -> i64
fn Collision2DProcessor__new_0 ()
    returning i64
    (Collision2DProcessor__clinit)
    local this : i64 = (jnew (deref jcid_Collision2DProcessor) (deref jsize_Collision2DProcessor))
    (Collision2DProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Collision2DProcessor__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer i64 i64 i64 -> i64
fn Collision2DProcessor__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer (this p_myLayer p_myLayer2)
    returning i64
    let this = (jI this)
    let p_myLayer = (jI p_myLayer)
    let p_myLayer2 = (jI p_myLayer2)
    local l_myLayer : i64 = p_myLayer
    local l_myLayer2 : i64 = p_myLayer2
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getXP_0 (deref l_myLayer2)) >= (jm_getX2_0 (deref l_myLayer))))) or (jt (jb ((jm_getYP_0 (deref l_myLayer2)) >= (jm_getY2_0 (deref l_myLayer)))))))) or (jt (jb ((jm_getX2_0 (deref l_myLayer2)) <= (jm_getXP_0 (deref l_myLayer)))))))) or (jt (jb ((jm_getY2_0 (deref l_myLayer2)) <= (jm_getYP_0 (deref l_myLayer))))))))
        return 0:i64
    else
        return 1:i64

