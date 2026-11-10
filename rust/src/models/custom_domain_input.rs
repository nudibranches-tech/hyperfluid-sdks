// this file is @generated
use super::custom_domain_tls_mode_input::CustomDomainTlsModeInput;

#[derive(Clone, Debug, PartialEq)]
pub struct CustomDomainInput {
    /// FQDN to expose, e.g. `app.acme.com`.
    pub fqdn: String,

    pub tls_mode: CustomDomainTlsModeInput,

    /// Required when `tls_mode == "secret"`; ignored otherwise.
    pub tls_secret_name: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdn: impl Into<String>, tls_mode: impl Into<CustomDomainTlsModeInput>) -> Self {
        Self {
            fqdn: fqdn.into(),
            tls_mode: tls_mode.into(),
            tls_secret_name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `tls_secret_name`.
    #[must_use]
    pub fn tls_secret_name(mut self, tls_secret_name: impl Into<String>) -> Self {
        self.tls_secret_name = Some(Some(tls_secret_name.into()));
        self
    }

    /// Sends `tls_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_tls_secret_name(mut self) -> Self {
        self.tls_secret_name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CustomDomainInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fqdn")?;
        let field_1 = fields.required("tls_mode")?;
        let field_2 = fields.nullable("tls_secret_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            fqdn: field_0,
            tls_mode: field_1,
            tls_secret_name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomDomainInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fqdn", &self.fqdn)?;
        out.put("tls_mode", &self.tls_mode)?;
        crate::models::codec::put_some(out, "tls_secret_name", &self.tls_secret_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomDomainInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomDomainInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
