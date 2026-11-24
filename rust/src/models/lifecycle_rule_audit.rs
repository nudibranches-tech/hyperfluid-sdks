// this file is @generated

/// One lifecycle rule as the audit records it: its id and what it does.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LifecycleRuleAudit {
    /// `expiration`, `expired_object_delete_marker`, `transition`,
    /// `noncurrent_version_expiration`, `noncurrent_version_transition`,
    /// `abort_incomplete_multipart_upload`.
    pub actions: Vec<String>,

    pub enabled: bool,

    pub id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LifecycleRuleAudit {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(actions: Vec<String>, enabled: bool, id: impl Into<String>) -> Self {
        Self {
            actions,
            enabled,
            id: id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LifecycleRuleAudit {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actions")?;
        let field_1 = fields.required("enabled")?;
        let field_2 = fields.required("id")?;
        let rest = fields.rest()?;
        Ok(Self {
            actions: field_0,
            enabled: field_1,
            id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LifecycleRuleAudit {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actions", &self.actions)?;
        out.put("enabled", &self.enabled)?;
        out.put("id", &self.id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LifecycleRuleAudit {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LifecycleRuleAudit {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
