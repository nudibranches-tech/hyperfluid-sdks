// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SignComputeDockSshKeyResponse {
    /// The signed OpenSSH user certificate (`ssh-...-cert-v01@openssh.com ...`),
    /// to be written next to the caller's private key as `*-cert.pub`.
    pub certificate: String,

    /// The single principal the certificate is valid for — derived from the
    /// authenticated caller, never from the request.
    pub principal: String,

    /// Certificate lifetime in seconds (3h). The certificate cannot be renewed.
    pub ttl_seconds: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignComputeDockSshKeyResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        certificate: impl Into<String>,
        principal: impl Into<String>,
        ttl_seconds: i32,
    ) -> Self {
        Self {
            certificate: certificate.into(),
            principal: principal.into(),
            ttl_seconds,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignComputeDockSshKeyResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("certificate")?;
        let field_1 = fields.required("principal")?;
        let field_2 = fields.required("ttl_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            certificate: field_0,
            principal: field_1,
            ttl_seconds: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignComputeDockSshKeyResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("certificate", &self.certificate)?;
        out.put("principal", &self.principal)?;
        out.put("ttl_seconds", &self.ttl_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignComputeDockSshKeyResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignComputeDockSshKeyResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
