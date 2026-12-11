// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserPoolPolicy {
    /// `OrgFeature::UserPoolsEnabled`, deployment kill switch included.
    pub enabled: bool,

    pub open_sign_up: bool,

    pub organization_connections: bool,

    pub social_connections: bool,

    pub without_mfa: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolPolicy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        open_sign_up: bool,
        organization_connections: bool,
        social_connections: bool,
        without_mfa: bool,
    ) -> Self {
        Self {
            enabled,
            open_sign_up,
            organization_connections,
            social_connections,
            without_mfa,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserPoolPolicy {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("enabled")?;
        let field_1 = fields.required("open_sign_up")?;
        let field_2 = fields.required("organization_connections")?;
        let field_3 = fields.required("social_connections")?;
        let field_4 = fields.required("without_mfa")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            open_sign_up: field_1,
            organization_connections: field_2,
            social_connections: field_3,
            without_mfa: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolPolicy {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("enabled", &self.enabled)?;
        out.put("open_sign_up", &self.open_sign_up)?;
        out.put("organization_connections", &self.organization_connections)?;
        out.put("social_connections", &self.social_connections)?;
        out.put("without_mfa", &self.without_mfa)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolPolicy {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolPolicy {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
