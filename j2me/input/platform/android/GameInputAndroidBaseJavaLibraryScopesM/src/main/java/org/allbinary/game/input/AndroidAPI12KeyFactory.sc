# Generated Code Do Not Modify
# jpackage org.allbinary.game.input
# jclass AndroidAPI12KeyFactory extends AndroidAPI9KeyFactory
global AndroidAPI12KeyFactory__sinit = 0:i64
global AndroidAPI12KeyFactory__sv_instance12 = 0:i64
# jsig AndroidAPI12KeyFactory__sget_instance12 -> i64
fn AndroidAPI12KeyFactory__sget_instance12 ()
    returning i64
    (AndroidAPI12KeyFactory__clinit)
    return (deref AndroidAPI12KeyFactory__sv_instance12)
# jsig AndroidAPI12KeyFactory__sset_instance12 i64 -> i64
fn AndroidAPI12KeyFactory__sset_instance12 (v)
    returning i64
    let v = (jI v)
    (AndroidAPI12KeyFactory__clinit)
    AndroidAPI12KeyFactory__sv_instance12 = v
    return v
# jsig AndroidAPI12KeyFactory__clinit -> i64
fn AndroidAPI12KeyFactory__clinit ()
    returning i64
    if ((deref AndroidAPI12KeyFactory__sinit) != 0:i64)
        return 0:i64
    AndroidAPI12KeyFactory__sinit = 1:i64
    (AndroidAPI9KeyFactory__clinit)
    AndroidAPI12KeyFactory__sv_instance12 = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig AndroidAPI12KeyFactory__initFields i64 -> i64
fn AndroidAPI12KeyFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidAPI12KeyFactory__s_getAPI12Instance_0 -> i64
fn AndroidAPI12KeyFactory__s_getAPI12Instance_0 ()
    returning i64
    (AndroidAPI12KeyFactory__clinit)
    if (jt (jb ((AndroidAPI12KeyFactory__sget_instance12) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (AndroidAPI12KeyFactory__sset_instance12 (AndroidAPI12KeyFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AndroidAPI12KeyFactory__sget_instance12)
# jsig AndroidAPI12KeyFactory__init_0 i64 -> i64
fn AndroidAPI12KeyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (AndroidAPI9KeyFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__initFields this)
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_1 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_1) (jr_str "BUTTON 1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_10 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_10) (jr_str "BUTTON 10")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_11 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_11) (jr_str "BUTTON 11")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_12 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_12) (jr_str "BUTTON 12")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_13 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_13) (jr_str "BUTTON 13")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_14 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_14) (jr_str "BUTTON 14")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_15 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_15) (jr_str "BUTTON 15")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_16 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_16) (jr_str "BUTTON 16")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_2 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_2) (jr_str "BUTTON 2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_3 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_3) (jr_str "BUTTON 3")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_4 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_4) (jr_str "BUTTON 4")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_5 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_5) (jr_str "BUTTON 5")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_6 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_6) (jr_str "BUTTON 6")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_7 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_7) (jr_str "BUTTON 7")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_8 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_8) (jr_str "BUTTON 8")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_9 this (AndroidGameKey__new_2 (KeyEvent__sget_KEYCODE_BUTTON_9) (jr_str "BUTTON 9")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidAPI12KeyFactory__new_0 -> i64
fn AndroidAPI12KeyFactory__new_0 ()
    returning i64
    (AndroidAPI12KeyFactory__clinit)
    local this : i64 = (jnew (deref jcid_AndroidAPI12KeyFactory) (deref jsize_AndroidAPI12KeyFactory))
    (AndroidAPI12KeyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

