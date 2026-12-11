// this file is @generated
use super::sign_up_mode::SignUpMode;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct SignUpSpec {
    /// Only these email domains may sign up. Empty = any.
    pub allowed_email_domains: Option<Vec<String>>,

    pub mode: Option<SignUpMode>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignUpSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowed_email_domains: None,
            mode: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowed_email_domains`.
    #[must_use]
    pub fn allowed_email_domains(mut self, allowed_email_domains: impl Into<Vec<String>>) -> Self {
        self.allowed_email_domains = Some(allowed_email_domains.into());
        self
    }

    /// Sets `mode`.
    #[must_use]
    pub fn mode(mut self, mode: impl Into<SignUpMode>) -> Self {
        self.mode = Some(mode.into());
        self
    }
}

impl crate::models::codec::Decode for SignUpSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowedEmailDomains")?;
        let field_1 = fields.optional("mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_email_domains: field_0,
            mode: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignUpSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowedEmailDomains", &self.allowed_email_domains)?;
        crate::models::codec::put_some(out, "mode", &self.mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignUpSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignUpSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
