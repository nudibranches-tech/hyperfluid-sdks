// this file is @generated

/// Audit payload for a break-glass bypass. One entry per authorized request that
/// resolved via the platform recovery subject.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuthzBreakGlassUsedLog {
    /// The action that was allowed (`<resource_type>:<action>`).
    pub action: String,

    /// Canonical HRN of the targeted resource.
    pub resource_hrn: String,

    /// The break-glass subject that was used.
    pub subject: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthzBreakGlassUsedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        resource_hrn: impl Into<String>,
        subject: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            resource_hrn: resource_hrn.into(),
            subject: subject.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuthzBreakGlassUsedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("resource_hrn")?;
        let field_2 = fields.required("subject")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            resource_hrn: field_1,
            subject: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuthzBreakGlassUsedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("resource_hrn", &self.resource_hrn)?;
        out.put("subject", &self.subject)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuthzBreakGlassUsedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuthzBreakGlassUsedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
