// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    test_oci_login_failure::TestOciLoginFailure, test_oci_login_verdict::TestOciLoginVerdict,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TestOciLoginResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub failure: Option<TestOciLoginFailure>,

    /// `true` when the registry validated the credentials or accepted the
    /// request anonymously; `false` for any structured login failure.
    pub ok: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub verdict: Option<TestOciLoginVerdict>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestOciLoginResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ok: bool) -> Self {
        Self {
            failure: None,
            ok,
            verdict: None,
            extra: serde_json::Map::new(),
        }
    }
}
