# Generated Code Do Not Modify
# jpackage org.allbinary.game.input
# jclass CompleteMotionGestureInputEventListener extends Object implements CompleteMotionGestureInputEventListenerInterface
global CompleteMotionGestureInputEventListener__sinit = 0:i64
# jsig CompleteMotionGestureInputEventListener__clinit -> i64
fn CompleteMotionGestureInputEventListener__clinit ()
    returning i64
    if ((deref CompleteMotionGestureInputEventListener__sinit) != 0:i64)
        return 0:i64
    CompleteMotionGestureInputEventListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CompleteMotionGestureInputEventListener__initFields i64 -> i64
fn CompleteMotionGestureInputEventListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CompleteMotionGestureInputEventListener__init_0 i64 -> i64
fn CompleteMotionGestureInputEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CompleteMotionGestureInputEventListener__initFields this)
# jsig CompleteMotionGestureInputEventListener__new_0 -> i64
fn CompleteMotionGestureInputEventListener__new_0 ()
    returning i64
    (CompleteMotionGestureInputEventListener__clinit)
    local this : i64 = (jnew (deref jcid_CompleteMotionGestureInputEventListener) (deref jsize_CompleteMotionGestureInputEventListener))
    (CompleteMotionGestureInputEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompleteMotionGestureInputEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn CompleteMotionGestureInputEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    return 0:i64
# jsig CompleteMotionGestureInputEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent i64 i64 -> i64
fn CompleteMotionGestureInputEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent (this p_completeMotionGestureInputEvent)
    returning i64
    let this = (jI this)
    let p_completeMotionGestureInputEvent = (jI p_completeMotionGestureInputEvent)
    local l_completeMotionGestureInputEvent : i64 = p_completeMotionGestureInputEvent
    return 0:i64

