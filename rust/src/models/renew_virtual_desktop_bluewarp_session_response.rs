// this file is @generated
use super::bluewarp_grant::BluewarpGrant;

/// The answer of a renewal: a `use: renew` token with the same `sid`, `cnf`,
/// `send` and `hid`. `Debug` never prints the token.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RenewVirtualDesktopBluewarpSessionResponse {
    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub grants: Vec<BluewarpGrant>,

    pub token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RenewVirtualDesktopBluewarpSessionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        expires_at: chrono::DateTime<chrono::Utc>,
        grants: Vec<BluewarpGrant>,
        token: impl Into<String>,
    ) -> Self {
        Self {
            expires_at,
            grants,
            token: token.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RenewVirtualDesktopBluewarpSessionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("expires_at")?;
        let field_1 = fields.required("grants")?;
        let field_2 = fields.required("token")?;
        let rest = fields.rest()?;
        Ok(Self {
            expires_at: field_0,
            grants: field_1,
            token: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RenewVirtualDesktopBluewarpSessionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("expires_at", &self.expires_at)?;
        out.put("grants", &self.grants)?;
        out.put("token", &self.token)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RenewVirtualDesktopBluewarpSessionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RenewVirtualDesktopBluewarpSessionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
