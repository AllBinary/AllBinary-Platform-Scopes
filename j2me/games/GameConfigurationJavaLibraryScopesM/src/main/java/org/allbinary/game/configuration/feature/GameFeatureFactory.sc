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
# jpackage org.allbinary.game.configuration.feature
# jclass GameFeatureFactory extends Object
# jfield GameFeatureFactory SOUND MUSIC SCREEN_SHAKE POST_IMAGE_LOADING_MODIFICATION HEALTH_BARS DAMAGE_FLOATERS GAME_INPUT_LAYER_PROCESSOR ARTIFICIAL_INTELLEGENCE_PROCESSOR COLLIDABLE_INTERFACE_LAYER_PROCESSOR TICKABLE_LAYER_PROCESSOR CHEATING DROPPED_ITEMS DROPPED_ITEMS_FROM_DEATH TEST_DESTROYED_LAYER_PROCESSOR COLLISIONS_WITH_SOURCE COLLISIONS_FORCED_TWO_DIMENSIONAL
global GameFeatureFactory__sinit = 0:i64
global GameFeatureFactory__sv_instance = 0:i64
# jsig GameFeatureFactory__sget_instance -> i64
fn GameFeatureFactory__sget_instance ()
    returning i64
    (GameFeatureFactory__clinit)
    return (deref GameFeatureFactory__sv_instance)
# jsig GameFeatureFactory__sset_instance i64 -> i64
fn GameFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameFeatureFactory__clinit)
    GameFeatureFactory__sv_instance = v
    return v
# jsig GameFeatureFactory__clinit -> i64
fn GameFeatureFactory__clinit ()
    returning i64
    if ((deref GameFeatureFactory__sinit) != 0:i64)
        return 0:i64
    GameFeatureFactory__sinit = 1:i64
    (Object__clinit)
    GameFeatureFactory__sv_instance = (GameFeatureFactory__new_0)
    return 0:i64
# jsig GameFeatureFactory__initFields i64 -> i64
fn GameFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameFeatureFactory__uset_SOUND this (GameFeature__new_1 (jr_str "Sound")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_MUSIC this (GameFeature__new_1 (jr_str "Music")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_SCREEN_SHAKE this (Feature__new_1 (jr_str "Screen Shake")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_POST_IMAGE_LOADING_MODIFICATION this (Feature__new_1 (jr_str "Post Image Loading Modification (Scaling, Rotation, or Other)")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_HEALTH_BARS this (GameFeature__new_1 (jr_str "Health Bars")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_DAMAGE_FLOATERS this (GameFeature__new_1 (jr_str "Damage Floaters")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_GAME_INPUT_LAYER_PROCESSOR this (GameFeature__new_1 (jr_str "Game Input Layer Processor")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_ARTIFICIAL_INTELLEGENCE_PROCESSOR this (GameFeature__new_1 (jr_str "Artificial Intelligence Layer Processor")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_COLLIDABLE_INTERFACE_LAYER_PROCESSOR this (GameFeature__new_1 (jr_str "Collidable Interface Layer Processor")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_TICKABLE_LAYER_PROCESSOR this (GameFeature__new_1 (jr_str "Tickable Layer Processor")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_CHEATING this (GameFeature__new_1 (jr_str "Cheating")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_DROPPED_ITEMS this (GameFeature__new_1 (jr_str "Drops")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_DROPPED_ITEMS_FROM_DEATH this (GameFeature__new_1 (jr_str "Drops from Dead")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_TEST_DESTROYED_LAYER_PROCESSOR this (GameFeature__new_1 (jr_str "Destroyed Layer Processor")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_COLLISIONS_WITH_SOURCE this (GameFeature__new_1 (jr_str "Allow Collisions With Source")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__uset_COLLISIONS_FORCED_TWO_DIMENSIONAL this (GameFeature__new_1 (jr_str "Collisions Forced Two Dimensional")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureFactory__s_getInstance_0 -> i64
fn GameFeatureFactory__s_getInstance_0 ()
    returning i64
    (GameFeatureFactory__clinit)
    return (GameFeatureFactory__sget_instance)
# jsig GameFeatureFactory__init_0 i64 -> i64
fn GameFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFactory__initFields this)
    return 0:i64
# jsig GameFeatureFactory__new_0 -> i64
fn GameFeatureFactory__new_0 ()
    returning i64
    (GameFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureFactory) (deref jsize_GameFeatureFactory))
    (GameFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

