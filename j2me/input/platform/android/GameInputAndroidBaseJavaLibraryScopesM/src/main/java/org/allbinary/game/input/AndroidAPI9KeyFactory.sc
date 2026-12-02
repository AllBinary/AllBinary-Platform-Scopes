# Generated Code Do Not Modify
# jpackage org.allbinary.game.input
# jclass AndroidAPI9KeyFactory extends AndroidKeyFactory
global AndroidAPI9KeyFactory__sinit = 0:i64
global AndroidAPI9KeyFactory__sv_instance = 0:i64
# jsig AndroidAPI9KeyFactory__sget_instance -> i64
fn AndroidAPI9KeyFactory__sget_instance ()
    returning i64
    (AndroidAPI9KeyFactory__clinit)
    return (deref AndroidAPI9KeyFactory__sv_instance)
# jsig AndroidAPI9KeyFactory__sset_instance i64 -> i64
fn AndroidAPI9KeyFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AndroidAPI9KeyFactory__clinit)
    AndroidAPI9KeyFactory__sv_instance = v
    return v
# jsig AndroidAPI9KeyFactory__clinit -> i64
fn AndroidAPI9KeyFactory__clinit ()
    returning i64
    if ((deref AndroidAPI9KeyFactory__sinit) != 0:i64)
        return 0:i64
    AndroidAPI9KeyFactory__sinit = 1:i64
    (AndroidKeyFactory__clinit)
    AndroidAPI9KeyFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig AndroidAPI9KeyFactory__initFields i64 -> i64
fn AndroidAPI9KeyFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidAPI9KeyFactory__s_getInstance_0 -> i64
fn AndroidAPI9KeyFactory__s_getInstance_0 ()
    returning i64
    (AndroidAPI9KeyFactory__clinit)
    if (jt (jb ((AndroidAPI9KeyFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (AndroidAPI9KeyFactory__sset_instance (AndroidAPI9KeyFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AndroidAPI9KeyFactory__sget_instance)
# jsig AndroidAPI9KeyFactory__init_0 i64 -> i64
fn AndroidAPI9KeyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (AndroidKeyFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__initFields this)
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_L1 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_L1) (jr_str "BUTTON L1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_R1 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_R1) (jr_str "BUTTON R1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_THUMBR this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_THUMBR) (jr_str "BUTTON THUMBR")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_THUMBL this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_THUMBL) (jr_str "BUTTON THUMBL")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_START this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_START) (jr_str "BUTTON START")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_MODE this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_MODE) (jr_str "BUTTON MODE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_B this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_B) (jr_str "BUTTON B")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_A this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_A) (jr_str "BUTTON A")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_X this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_X) (jr_str "BUTTON X")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_Y this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_Y) (jr_str "BUTTON Y")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_L2 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_L2) (jr_str "BUTTON L2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_R2 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_R2) (jr_str "BUTTON R2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_SELECT this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_SELECT) (jr_str "BUTTON SELECT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_C this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_C) (jr_str "BUTTON C")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_Z this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_Z) (jr_str "BUTTON Z")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidAPI9KeyFactory__new_0 -> i64
fn AndroidAPI9KeyFactory__new_0 ()
    returning i64
    (AndroidAPI9KeyFactory__clinit)
    local this : i64 = (jnew (deref jcid_AndroidAPI9KeyFactory) (deref jsize_AndroidAPI9KeyFactory))
    (AndroidAPI9KeyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

