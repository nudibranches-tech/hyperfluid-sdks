// this file is @generated

/// Response for a contextual restriction.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContextualRestrictionResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_dock_id: Option<uuid::Uuid>,

    pub data_selector: serde_json::Value,

    pub description: Option<String>,

    pub enabled: bool,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub priority: i32,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub user_requirement: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContextualRestrictionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        data_selector: serde_json::Value,
        enabled: bool,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        priority: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
        user_requirement: serde_json::Value,
    ) -> Self {
        Self {
            created_at,
            data_dock_id: None,
            data_selector,
            description: None,
            enabled,
            id,
            name: name.into(),
            organization_id,
            priority,
            updated_at,
            user_requirement,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContextualRestrictionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("data_dock_id")?;
        let field_2 = fields.required("data_selector")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("enabled")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("organization_id")?;
        let field_8 = fields.required("priority")?;
        let field_9 = fields.required("updated_at")?;
        let field_10 = fields.required("user_requirement")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            data_dock_id: field_1,
            data_selector: field_2,
            description: field_3,
            enabled: field_4,
            id: field_5,
            name: field_6,
            organization_id: field_7,
            priority: field_8,
            updated_at: field_9,
            user_requirement: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContextualRestrictionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "data_dock_id", &self.data_dock_id)?;
        out.put("data_selector", &self.data_selector)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("enabled", &self.enabled)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("priority", &self.priority)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("user_requirement", &self.user_requirement)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContextualRestrictionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContextualRestrictionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
