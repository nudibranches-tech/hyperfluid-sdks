// this file is @generated

/// An approved request was applied.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestAppliedLog {
    /// An equal permanent allow was already in place, so nothing was written.
    pub already_held: bool,

    /// When a temporary grant ends; absent for a permanent one.
    pub grant_expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The `grants` row written; absent when `already_held`.
    pub grant_id: Option<uuid::Uuid>,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestAppliedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(already_held: bool, organization_id: uuid::Uuid, request_id: uuid::Uuid) -> Self {
        Self {
            already_held,
            grant_expires_at: None,
            grant_id: None,
            organization_id,
            request_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestAppliedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("already_held")?;
        let field_1 = fields.optional("grant_expires_at")?;
        let field_2 = fields.optional("grant_id")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.required("request_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            already_held: field_0,
            grant_expires_at: field_1,
            grant_id: field_2,
            organization_id: field_3,
            request_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestAppliedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("already_held", &self.already_held)?;
        crate::models::codec::put_some(out, "grant_expires_at", &self.grant_expires_at)?;
        crate::models::codec::put_some(out, "grant_id", &self.grant_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestAppliedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestAppliedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
