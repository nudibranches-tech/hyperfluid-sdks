// this file is @generated
use super::test_oci_login_failure_reason::TestOciLoginFailureReason;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TestOciLoginFailure {
    pub code: String,

    pub message: String,

    pub reason: TestOciLoginFailureReason,

    pub registry: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestOciLoginFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        code: impl Into<String>,
        message: impl Into<String>,
        reason: impl Into<TestOciLoginFailureReason>,
        registry: impl Into<String>,
    ) -> Self {
        Self {
            code: code.into(),
            message: message.into(),
            reason: reason.into(),
            registry: registry.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TestOciLoginFailure {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code")?;
        let field_1 = fields.required("message")?;
        let field_2 = fields.required("reason")?;
        let field_3 = fields.required("registry")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            message: field_1,
            reason: field_2,
            registry: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestOciLoginFailure {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code", &self.code)?;
        out.put("message", &self.message)?;
        out.put("reason", &self.reason)?;
        out.put("registry", &self.registry)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestOciLoginFailure {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestOciLoginFailure {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
