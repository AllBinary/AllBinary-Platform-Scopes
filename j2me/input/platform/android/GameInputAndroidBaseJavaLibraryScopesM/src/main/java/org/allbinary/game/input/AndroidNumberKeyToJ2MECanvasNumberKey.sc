# Generated Code Do Not Modify
# jpackage org.allbinary.game.input
# jclass AndroidNumberKeyToJ2MECanvasNumberKey extends Object
global AndroidNumberKeyToJ2MECanvasNumberKey__sinit = 0:i64
global AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap = 0:i64
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap ()
    returning i64
    (AndroidNumberKeyToJ2MECanvasNumberKey__clinit)
    return (deref AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap)
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__sset_androidtoJavaMicroEditionKeyMap i64 -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__sset_androidtoJavaMicroEditionKeyMap (v)
    returning i64
    let v = (jI v)
    (AndroidNumberKeyToJ2MECanvasNumberKey__clinit)
    AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap = v
    return v
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__clinit -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__clinit ()
    returning i64
    if ((deref AndroidNumberKeyToJ2MECanvasNumberKey__sinit) != 0:i64)
        return 0:i64
    AndroidNumberKeyToJ2MECanvasNumberKey__sinit = 1:i64
    (Object__clinit)
    AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap = (jr_newArray 17:i64)
    return 0:i64
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__initFields i64 -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__s_init_0 -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__s_init_0 ()
    returning i64
    (AndroidNumberKeyToJ2MECanvasNumberKey__clinit)
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_0) (Canvas__sget_KEY_NUM0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_1) (Canvas__sget_KEY_NUM1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_2) (Canvas__sget_KEY_NUM2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_3) (Canvas__sget_KEY_NUM3))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_4) (Canvas__sget_KEY_NUM4))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_5) (Canvas__sget_KEY_NUM5))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_6) (Canvas__sget_KEY_NUM6))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_7) (Canvas__sget_KEY_NUM7))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_8) (Canvas__sget_KEY_NUM8))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (KeyEvent__sget_KEYCODE_9) (Canvas__sget_KEY_NUM9))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__init_0 i64 -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidNumberKeyToJ2MECanvasNumberKey__initFields this)
    return 0:i64
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__new_0 -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__new_0 ()
    returning i64
    (AndroidNumberKeyToJ2MECanvasNumberKey__clinit)
    local this : i64 = (jnew (deref jcid_AndroidNumberKeyToJ2MECanvasNumberKey) (deref jsize_AndroidNumberKeyToJ2MECanvasNumberKey))
    (AndroidNumberKeyToJ2MECanvasNumberKey__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidNumberKeyToJ2MECanvasNumberKey__s_getKey_1__pI i64 -> i64
fn AndroidNumberKeyToJ2MECanvasNumberKey__s_getKey_1__pI (p_key)
    returning i64
    let p_key = (jI p_key)
    (AndroidNumberKeyToJ2MECanvasNumberKey__clinit)
    local l_key : i64 = p_key
    if (jt (jb ((deref l_key) < (jr_alen (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap)))))
        local l_value : i64 = (jr_aget (AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap) (deref l_key))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_value) != 0:i64)))
            return (deref l_value)
        _;
    return (deref l_key)

