// this file is @generated

/// The sponsor of a service account.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccountSponsor {
    /// The sponsor's name, their address when the profile carries no name.
    pub display: Option<String>,

    /// When the sponsor was found gone or no longer able to manage the account.
    pub lost_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Request-born grants of the account the change removed because the new
    /// sponsor does not hold them; zero on a read.
    pub removed_grants: i32,

    /// Since when this member is the sponsor.
    pub since: Option<chrono::DateTime<chrono::Utc>>,

    /// The sponsor's `users.id`; absent when the account has none (never
    /// recorded, or the sponsor's user is gone).
    pub user_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountSponsor {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(removed_grants: i32) -> Self {
        Self {
            display: None,
            lost_at: None,
            removed_grants,
            since: None,
            user_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountSponsor {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("display")?;
        let field_1 = fields.optional("lost_at")?;
        let field_2 = fields.required("removed_grants")?;
        let field_3 = fields.optional("since")?;
        let field_4 = fields.optional("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            display: field_0,
            lost_at: field_1,
            removed_grants: field_2,
            since: field_3,
            user_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountSponsor {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "display", &self.display)?;
        crate::models::codec::put_some(out, "lost_at", &self.lost_at)?;
        out.put("removed_grants", &self.removed_grants)?;
        crate::models::codec::put_some(out, "since", &self.since)?;
        crate::models::codec::put_some(out, "user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountSponsor {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountSponsor {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
