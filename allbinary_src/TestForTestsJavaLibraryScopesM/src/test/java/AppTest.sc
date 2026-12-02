# Generated Code Do Not Modify
# jclass AppTest extends Object
global AppTest__sinit = 0:i64
# jsig AppTest__clinit -> i64
fn AppTest__clinit ()
    returning i64
    if ((deref AppTest__sinit) != 0:i64)
        return 0:i64
    AppTest__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AppTest__initFields i64 -> i64
fn AppTest__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AppTest__init_0 i64 -> i64
fn AppTest__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AppTest__initFields this)
# jsig AppTest__new_0 -> i64
fn AppTest__new_0 ()
    returning i64
    (AppTest__clinit)
    local this : i64 = (jnew (deref jcid_AppTest) (deref jsize_AppTest))
    (AppTest__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AppTest__m_testAddition_0 i64 -> i64
fn AppTest__m_testAddition_0 (this)
    returning i64
    let this = (jI this)
    (Assertions__s_assertEquals_2__hII 2:i64 (ji (1:i64 + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AppTest__m_testStringEquality_0 i64 -> i64
fn AppTest__m_testStringEquality_0 (this)
    returning i64
    let this = (jI this)
    local l_expected : i64 = (jr_str "Hello World!")
    local l_actual : i64 = (jr_str "Hello World!")
    (Assertions__s_assertEquals_2__hSS (deref l_expected) (deref l_actual))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AppTest__m_testBooleanAssertions_0 i64 -> i64
fn AppTest__m_testBooleanAssertions_0 (this)
    returning i64
    let this = (jI this)
    (Assertions__s_assertTrue_1__hZ 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Assertions__s_assertFalse_1__hZ 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

