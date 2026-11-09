// this file is @generated

/// A Passe-Partout secret, addressed the way the secret store addresses one:
/// `organizations/{organization_id}/{secret_id}`.
///
/// Deliberately not `hf_lib_domain_core::dev_workstations::crd::ScmSecretRef`,
/// which carries the same two fields for the agent's model key: that one is
/// named for source-control credentials, lives in the workstation module, and
/// derives neither `PartialEq` nor `ToSchema`, both of which this needs. Kept
/// structurally identical so the two can be merged if a neutral home appears.
#[derive(Clone, Debug, PartialEq)]
pub struct SecretRef {
    pub organization_id: uuid::Uuid,

    pub secret_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(organization_id: uuid::Uuid, secret_id: uuid::Uuid) -> Self {
        Self {
            organization_id,
            secret_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SecretRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_id")?;
        let field_1 = fields.required("secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_id: field_0,
            secret_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SecretRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("organization_id", &self.organization_id)?;
        out.put("secret_id", &self.secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SecretRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SecretRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
