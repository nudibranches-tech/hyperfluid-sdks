// this file is @generated

/// A named, org-scoped collection of principals. Binding an access level to a
/// group (a [`Grant`] with `principal_type = "group"` and `principal_id` = this
/// id) applies that access to every member, resolved through the OPA projection.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Group {
    pub description: Option<String>,

    pub id: uuid::Uuid,

    /// Number of principals (users + service accounts) in the group. Computed by
    /// every group-returning query via a correlated count, so it is always
    /// populated — a query that omits it fails loudly in `FromRow` rather than
    /// silently reporting 0.
    pub member_count: i64,

    pub name: String,

    pub organization_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Group {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        member_count: i64,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
    ) -> Self {
        Self {
            description: None,
            id,
            member_count,
            name: name.into(),
            organization_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Group {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("member_count")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            id: field_1,
            member_count: field_2,
            name: field_3,
            organization_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Group {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("member_count", &self.member_count)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Group {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Group {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
