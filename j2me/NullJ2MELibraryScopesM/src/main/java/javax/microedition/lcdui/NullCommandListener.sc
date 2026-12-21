# Generated Code Do Not Modify
# jpackage javax.microedition.lcdui
# jclass NullCommandListener extends Object implements CommandListener
global NullCommandListener__sinit = 0:i64
global NullCommandListener__sv_NULL_COMMAND_LISTENER = 0:i64
# jsig NullCommandListener__sget_NULL_COMMAND_LISTENER -> i64
fn NullCommandListener__sget_NULL_COMMAND_LISTENER ()
    returning i64
    (NullCommandListener__clinit)
    return (deref NullCommandListener__sv_NULL_COMMAND_LISTENER)
# jsig NullCommandListener__sset_NULL_COMMAND_LISTENER i64 -> i64
fn NullCommandListener__sset_NULL_COMMAND_LISTENER (v)
    returning i64
    let v = (jI v)
    (NullCommandListener__clinit)
    NullCommandListener__sv_NULL_COMMAND_LISTENER = v
    return v
# jsig NullCommandListener__clinit -> i64
fn NullCommandListener__clinit ()
    returning i64
    if ((deref NullCommandListener__sinit) != 0:i64)
        return 0:i64
    NullCommandListener__sinit = 1:i64
    (Object__clinit)
    NullCommandListener__sv_NULL_COMMAND_LISTENER = (NullCommandListener__new_0)
    return 0:i64
# jsig NullCommandListener__initFields i64 -> i64
fn NullCommandListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCommandListener__init_0 i64 -> i64
fn NullCommandListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullCommandListener__initFields this)
# jsig NullCommandListener__new_0 -> i64
fn NullCommandListener__new_0 ()
    returning i64
    (NullCommandListener__clinit)
    local this : i64 = (jnew (deref jcid_NullCommandListener) (deref jsize_NullCommandListener))
    (NullCommandListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullCommandListener__m_commandAction_2__pOO__xCommand_Displayable i64 i64 i64 -> i64
fn NullCommandListener__m_commandAction_2__pOO__xCommand_Displayable (this p_c p_d)
    returning i64
    let this = (jI this)
    let p_c = (jI p_c)
    let p_d = (jI p_d)
    local l_c : i64 = p_c
    local l_d : i64 = p_d
    return 0:i64

