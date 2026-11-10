// this file is @generated
use super::{antivirus_config::AntivirusConfig, email_auth_policy::EmailAuthPolicy};

/// Security policy applied to every email, regardless of transport.
/// Verdicts from SPF/DKIM/DMARC are always surfaced in attachment metadata so downstream
/// consumers can apply their own policy on top of whatever the pipeline enforces.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct InboundEmailSecurityConfig {
    /// If set, only these MIME content-types are accepted.
    /// Takes precedence over `blocked_content_types`.
    pub allowed_content_types: Option<Vec<String>>,

    pub antivirus: Option<AntivirusConfig>,

    pub auth_policy: Option<EmailAuthPolicy>,

    /// MIME content-types that are always rejected (e.g. `["application/x-msdownload"]`).
    /// Matched as a prefix so `"application/x-"` blocks all `application/x-*` types.
    pub blocked_content_types: Option<Vec<String>>,

    /// Maximum size in bytes for a single attachment. `null` = unlimited.
    pub max_attachment_bytes: Option<i64>,

    /// Maximum total raw email size in bytes. `null` = unlimited.
    pub max_email_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboundEmailSecurityConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowed_content_types: None,
            antivirus: None,
            auth_policy: None,
            blocked_content_types: None,
            max_attachment_bytes: None,
            max_email_bytes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowed_content_types`.
    #[must_use]
    pub fn allowed_content_types(mut self, allowed_content_types: impl Into<Vec<String>>) -> Self {
        self.allowed_content_types = Some(allowed_content_types.into());
        self
    }

    /// Sets `antivirus`.
    #[must_use]
    pub fn antivirus(mut self, antivirus: impl Into<AntivirusConfig>) -> Self {
        self.antivirus = Some(antivirus.into());
        self
    }

    /// Sets `auth_policy`.
    #[must_use]
    pub fn auth_policy(mut self, auth_policy: impl Into<EmailAuthPolicy>) -> Self {
        self.auth_policy = Some(auth_policy.into());
        self
    }

    /// Sets `blocked_content_types`.
    #[must_use]
    pub fn blocked_content_types(mut self, blocked_content_types: impl Into<Vec<String>>) -> Self {
        self.blocked_content_types = Some(blocked_content_types.into());
        self
    }

    /// Sets `max_attachment_bytes`.
    #[must_use]
    pub fn max_attachment_bytes(mut self, max_attachment_bytes: impl Into<i64>) -> Self {
        self.max_attachment_bytes = Some(max_attachment_bytes.into());
        self
    }

    /// Sets `max_email_bytes`.
    #[must_use]
    pub fn max_email_bytes(mut self, max_email_bytes: impl Into<i64>) -> Self {
        self.max_email_bytes = Some(max_email_bytes.into());
        self
    }
}

impl crate::models::codec::Decode for InboundEmailSecurityConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowed_content_types")?;
        let field_1 = fields.optional("antivirus")?;
        let field_2 = fields.optional("auth_policy")?;
        let field_3 = fields.optional("blocked_content_types")?;
        let field_4 = fields.optional("max_attachment_bytes")?;
        let field_5 = fields.optional("max_email_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_content_types: field_0,
            antivirus: field_1,
            auth_policy: field_2,
            blocked_content_types: field_3,
            max_attachment_bytes: field_4,
            max_email_bytes: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InboundEmailSecurityConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowed_content_types", &self.allowed_content_types)?;
        crate::models::codec::put_some(out, "antivirus", &self.antivirus)?;
        crate::models::codec::put_some(out, "auth_policy", &self.auth_policy)?;
        crate::models::codec::put_some(out, "blocked_content_types", &self.blocked_content_types)?;
        crate::models::codec::put_some(out, "max_attachment_bytes", &self.max_attachment_bytes)?;
        crate::models::codec::put_some(out, "max_email_bytes", &self.max_email_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InboundEmailSecurityConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InboundEmailSecurityConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
