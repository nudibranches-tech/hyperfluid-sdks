// this file is @generated

/// A condition the operator reports on a session.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSessionConditionDto {
    pub message: Option<String>,

    pub reason: String,

    /// `True`, `False` or `Unknown`.
    pub status: String,

    /// `Registered`, `ProfileResolved`, `RepositoriesCloned`,
    /// `SetupSucceeded`, `Suspended` or `Ready`.
    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSessionConditionDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        reason: impl Into<String>,
        status: impl Into<String>,
        r#type: impl Into<String>,
    ) -> Self {
        Self {
            message: None,
            reason: reason.into(),
            status: status.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSessionConditionDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("message")?;
        let field_1 = fields.required("reason")?;
        let field_2 = fields.required("status")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            reason: field_1,
            status: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSessionConditionDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("reason", &self.reason)?;
        out.put("status", &self.status)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSessionConditionDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSessionConditionDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
