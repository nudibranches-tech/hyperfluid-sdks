// this file is @generated

/// Generic Kubernetes-style condition surfaced to the console UI.
///
/// Mirrors the shape used on `OrgStorageStatus.conditions` and
/// `HarborStorageBindingStatus.conditions`. The CRD-side enums for
/// `type_` are flattened to plain strings (the variant names) so the
/// frontend can render unknown future condition types without a code
/// update.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ConditionView {
    pub last_transition_time: Option<chrono::DateTime<chrono::Utc>>,

    pub message: Option<String>,

    pub reason: Option<String>,

    /// "True" | "False" | "Unknown".
    pub status: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConditionView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: impl Into<String>, r#type: impl Into<String>) -> Self {
        Self {
            last_transition_time: None,
            message: None,
            reason: None,
            status: status.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConditionView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("last_transition_time")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.optional("reason")?;
        let field_3 = fields.required("status")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            last_transition_time: field_0,
            message: field_1,
            reason: field_2,
            status: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConditionView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "last_transition_time", &self.last_transition_time)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("status", &self.status)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConditionView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConditionView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
