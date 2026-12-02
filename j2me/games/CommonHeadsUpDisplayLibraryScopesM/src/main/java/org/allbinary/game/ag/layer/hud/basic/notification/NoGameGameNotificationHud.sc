#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jpackage org.allbinary.game.ag.layer.hud.basic.notification
# jclass NoGameGameNotificationHud extends GameNotificationHud
global NoGameGameNotificationHud__sinit = 0:i64
# jsig NoGameGameNotificationHud__clinit -> i64
fn NoGameGameNotificationHud__clinit ()
    returning i64
    if ((deref NoGameGameNotificationHud__sinit) != 0:i64)
        return 0:i64
    NoGameGameNotificationHud__sinit = 1:i64
    (GameNotificationHud__clinit)
    return 0:i64
# jsig NoGameGameNotificationHud__initFields i64 -> i64
fn NoGameGameNotificationHud__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoGameGameNotificationHud__init_0 i64 -> i64
fn NoGameGameNotificationHud__init_0 (this)
    returning i64
    let this = (jI this)
    (GameNotificationHud__init_4 this (jgetf_TOPCENTER (BasicHudFactory__s_getInstance_0)) (jgetf_HORIZONTAL (BasicHudFactory__s_getInstance_0)) 2:i64 (jgetf_RED (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoGameGameNotificationHud__initFields this)
    (NoGameGameNotificationHud__uset_updateMaxWidth this 40:i64)
    (NoGameGameNotificationHud__uset_updateMaxHeight this 14:i64)
    return 0:i64
# jsig NoGameGameNotificationHud__new_0 -> i64
fn NoGameGameNotificationHud__new_0 ()
    returning i64
    (NoGameGameNotificationHud__clinit)
    local this : i64 = (jnew (deref jcid_NoGameGameNotificationHud) (deref jsize_NoGameGameNotificationHud))
    (NoGameGameNotificationHud__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

