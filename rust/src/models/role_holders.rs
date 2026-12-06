// this file is @generated

/// Who holds a role, by kind.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RoleHolders {
    pub groups: i32,

    pub service_accounts: i32,

    pub users: i32,

    /// Holders that got the role through an approved access request.
    pub via_requests: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RoleHolders {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(groups: i32, service_accounts: i32, users: i32, via_requests: i32) -> Self {
        Self {
            groups,
            service_accounts,
            users,
            via_requests,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RoleHolders {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("groups")?;
        let field_1 = fields.required("service_accounts")?;
        let field_2 = fields.required("users")?;
        let field_3 = fields.required("via_requests")?;
        let rest = fields.rest()?;
        Ok(Self {
            groups: field_0,
            service_accounts: field_1,
            users: field_2,
            via_requests: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RoleHolders {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("groups", &self.groups)?;
        out.put("service_accounts", &self.service_accounts)?;
        out.put("users", &self.users)?;
        out.put("via_requests", &self.via_requests)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RoleHolders {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RoleHolders {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
