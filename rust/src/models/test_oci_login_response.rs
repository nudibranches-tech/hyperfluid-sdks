// this file is @generated
use super::{
    test_oci_login_failure::TestOciLoginFailure, test_oci_login_verdict::TestOciLoginVerdict,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TestOciLoginResponse {
    pub failure: Option<TestOciLoginFailure>,

    /// `true` when the registry validated the credentials or accepted the
    /// request anonymously; `false` for any structured login failure.
    pub ok: bool,

    pub verdict: Option<TestOciLoginVerdict>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for TestOciLoginResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("failure")?;
        let field_1 = fields.required("ok")?;
        let field_2 = fields.optional("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            failure: field_0,
            ok: field_1,
            verdict: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestOciLoginResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "failure", &self.failure)?;
        out.put("ok", &self.ok)?;
        crate::models::codec::put_some(out, "verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestOciLoginResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestOciLoginResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
