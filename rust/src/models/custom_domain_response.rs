// this file is @generated

/// Combined spec + status for one `customDomains[]` entry, returned to the UI.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomDomainResponse {
    /// Live TLS Secret backing the route (either user-provided or cert-manager-issued).
    pub certificate_secret_name: Option<String>,

    pub fqdn: String,

    /// Operator-supplied explanation for every non-`ready` state.
    pub message: Option<String>,

    /// Addresses this FQDN currently resolves to, as last observed by the operator.
    /// Populated when the entry is stuck in `pendingDns`.
    pub observed_addresses: Option<Vec<String>>,

    /// Per-domain lifecycle from `status.customDomains[]`. One of
    /// `pendingVerification`, `conflict`, `pendingDns`, `provisioning`, `ready`,
    /// `error`. `None` until the operator has reconciled this entry.
    pub state: Option<String>,

    /// IPv4 address the user must point this FQDN at with an `A` record.
    pub target: Option<String>,

    /// `"acme"` or `"secret"`.
    pub tls_mode: String,

    /// User-provided TLS Secret name when `tls_mode == "secret"`.
    pub tls_secret_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdn: impl Into<String>, tls_mode: impl Into<String>) -> Self {
        Self {
            certificate_secret_name: None,
            fqdn: fqdn.into(),
            message: None,
            observed_addresses: None,
            state: None,
            target: None,
            tls_mode: tls_mode.into(),
            tls_secret_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomDomainResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("certificate_secret_name")?;
        let field_1 = fields.required("fqdn")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.optional("observed_addresses")?;
        let field_4 = fields.optional("state")?;
        let field_5 = fields.optional("target")?;
        let field_6 = fields.required("tls_mode")?;
        let field_7 = fields.optional("tls_secret_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            certificate_secret_name: field_0,
            fqdn: field_1,
            message: field_2,
            observed_addresses: field_3,
            state: field_4,
            target: field_5,
            tls_mode: field_6,
            tls_secret_name: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomDomainResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "certificate_secret_name",
            &self.certificate_secret_name,
        )?;
        out.put("fqdn", &self.fqdn)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "observed_addresses", &self.observed_addresses)?;
        crate::models::codec::put_some(out, "state", &self.state)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        out.put("tls_mode", &self.tls_mode)?;
        crate::models::codec::put_some(out, "tls_secret_name", &self.tls_secret_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomDomainResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomDomainResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
