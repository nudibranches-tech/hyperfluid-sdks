// this file is @generated
use super::identity_provider::IdentityProvider;

/// The organization's brokers, and whether it may change them.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IdentityProviderList {
    pub providers: Vec<IdentityProvider>,

    /// A platform provider owns this organization's sign-in exclusively: its
    /// own brokers cannot be created, edited or enabled until it lets go.
    pub sign_in_enforced_by_platform: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IdentityProviderList {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(providers: Vec<IdentityProvider>, sign_in_enforced_by_platform: bool) -> Self {
        Self {
            providers,
            sign_in_enforced_by_platform,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IdentityProviderList {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("providers")?;
        let field_1 = fields.required("sign_in_enforced_by_platform")?;
        let rest = fields.rest()?;
        Ok(Self {
            providers: field_0,
            sign_in_enforced_by_platform: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IdentityProviderList {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("providers", &self.providers)?;
        out.put(
            "sign_in_enforced_by_platform",
            &self.sign_in_enforced_by_platform,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IdentityProviderList {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IdentityProviderList {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
