// this file is @generated
use super::{
    bluewarp_client_kind::BluewarpClientKind, bluewarp_key_algorithm::BluewarpKeyAlgorithm,
};

/// The body of `POST …/bluewarp-sessions`. The two names are read as text so
/// a value outside the enums answers its pinned code (`DESKTOP_CLIENT_UNSUPPORTED`,
/// `DESKTOP_KEY_INVALID`) at its place in the check order.
#[derive(Clone, Debug, PartialEq)]
pub struct OpenVirtualDesktopBluewarpSessionBody {
    pub client: BluewarpClientKind,

    pub key_algorithm: BluewarpKeyAlgorithm,

    /// base64url (no padding) of SHA-256 of the raw public key: 43 characters.
    pub key_thumbprint: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenVirtualDesktopBluewarpSessionBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client: impl Into<BluewarpClientKind>,
        key_algorithm: impl Into<BluewarpKeyAlgorithm>,
        key_thumbprint: impl Into<String>,
    ) -> Self {
        Self {
            client: client.into(),
            key_algorithm: key_algorithm.into(),
            key_thumbprint: key_thumbprint.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpenVirtualDesktopBluewarpSessionBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client")?;
        let field_1 = fields.required("key_algorithm")?;
        let field_2 = fields.required("key_thumbprint")?;
        let rest = fields.rest()?;
        Ok(Self {
            client: field_0,
            key_algorithm: field_1,
            key_thumbprint: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpenVirtualDesktopBluewarpSessionBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client", &self.client)?;
        out.put("key_algorithm", &self.key_algorithm)?;
        out.put("key_thumbprint", &self.key_thumbprint)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpenVirtualDesktopBluewarpSessionBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpenVirtualDesktopBluewarpSessionBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
