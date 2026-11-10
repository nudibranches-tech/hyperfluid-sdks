// this file is @generated
use super::oci_registry_auth::OciRegistryAuth;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OciRegistryConfigValue {
    pub auths: std::collections::HashMap<String, OciRegistryAuth>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OciRegistryConfigValue {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(auths: std::collections::HashMap<String, OciRegistryAuth>) -> Self {
        Self {
            auths,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OciRegistryConfigValue {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("auths")?;
        let rest = fields.rest()?;
        Ok(Self {
            auths: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OciRegistryConfigValue {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("auths", &self.auths)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OciRegistryConfigValue {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OciRegistryConfigValue {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
