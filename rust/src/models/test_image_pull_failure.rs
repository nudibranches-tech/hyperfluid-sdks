// this file is @generated
use super::test_image_pull_failure_reason::TestImagePullFailureReason;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TestImagePullFailure {
    /// Stable identifier the frontend can branch on.
    pub code: String,

    /// Human-readable detail, mostly for surfacing in the UI.
    pub message: String,

    pub reason: TestImagePullFailureReason,

    /// Registry host the request was made against.
    pub registry: String,

    /// Repository portion of the reference.
    pub repository: String,

    /// Tag (or digest) portion of the reference.
    pub tag: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestImagePullFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        code: impl Into<String>,
        message: impl Into<String>,
        reason: impl Into<TestImagePullFailureReason>,
        registry: impl Into<String>,
        repository: impl Into<String>,
        tag: impl Into<String>,
    ) -> Self {
        Self {
            code: code.into(),
            message: message.into(),
            reason: reason.into(),
            registry: registry.into(),
            repository: repository.into(),
            tag: tag.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TestImagePullFailure {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code")?;
        let field_1 = fields.required("message")?;
        let field_2 = fields.required("reason")?;
        let field_3 = fields.required("registry")?;
        let field_4 = fields.required("repository")?;
        let field_5 = fields.required("tag")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            message: field_1,
            reason: field_2,
            registry: field_3,
            repository: field_4,
            tag: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestImagePullFailure {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code", &self.code)?;
        out.put("message", &self.message)?;
        out.put("reason", &self.reason)?;
        out.put("registry", &self.registry)?;
        out.put("repository", &self.repository)?;
        out.put("tag", &self.tag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestImagePullFailure {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestImagePullFailure {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
