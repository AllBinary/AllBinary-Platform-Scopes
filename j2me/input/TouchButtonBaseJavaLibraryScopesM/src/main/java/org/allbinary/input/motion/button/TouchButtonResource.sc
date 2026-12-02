#
# * 
# * To change this license header, choose License Headers in Project Properties. 
# * To change this template file, choose Tools | Templates 
# * and open the template in the editor.  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonResource extends Object
# jfield TouchButtonResource RESOURCE HINT
global TouchButtonResource__sinit = 0:i64
# jsig TouchButtonResource__clinit -> i64
fn TouchButtonResource__clinit ()
    returning i64
    if ((deref TouchButtonResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonResource__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TouchButtonResource__initFields i64 -> i64
fn TouchButtonResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonResource__init_2 i64 i64 i64 -> i64
fn TouchButtonResource__init_2 (this p_resource p_hint)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_hint = (jI p_hint)
    local l_resource : i64 = p_resource
    local l_hint : i64 = p_hint
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonResource__initFields this)
    (TouchButtonResource__uset_RESOURCE this (deref l_resource))
    (TouchButtonResource__uset_HINT this (deref l_hint))
    return 0:i64
# jsig TouchButtonResource__new_2 i64 i64 -> i64
fn TouchButtonResource__new_2 (p_resource p_hint)
    returning i64
    let p_resource = (jI p_resource)
    let p_hint = (jI p_hint)
    (TouchButtonResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonResource) (deref jsize_TouchButtonResource))
    (TouchButtonResource__init_2 (deref this) p_resource p_hint)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

