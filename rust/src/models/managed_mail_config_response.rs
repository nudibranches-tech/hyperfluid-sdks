// this file is @generated

/// Managed agent-mail availability (ADR-0027 / PRD-006). Contract with the
/// console wizard — keep this exact shape: `enabled` is always present,
/// `domain` is the platform mail domain (e.g. `"agents.acme-cloud.eu"`) and
/// `null` when managed mail is disabled.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedMailConfigResponse {
    /// Domain managed mailboxes are provisioned under. `null` iff `enabled`
    /// is false.
    pub domain: Option<String>,

    /// True when the platform is configured for managed mailboxes
    /// (`HF_MAIL_DOMAIN` set on the console).
    pub enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedMailConfigResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool) -> Self {
        Self {
            domain: None,
            enabled,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedMailConfigResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("domain")?;
        let field_1 = fields.required("enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            domain: field_0,
            enabled: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedMailConfigResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "domain", &self.domain)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedMailConfigResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedMailConfigResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
