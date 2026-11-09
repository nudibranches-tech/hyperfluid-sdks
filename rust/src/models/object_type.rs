// this file is @generated

/// A class of business entity (Customer, Invoice, Flight...), optionally
/// grounded to one Iceberg table (`backing_*`, all nullable — a type can be
/// authored as a pure concept first).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObjectType {
    /// Stable machine name, unique per org — the identity consumers/SDKs bind
    /// to. Immutable after creation (mirrors why `Label.key`/`value` are
    /// mutable but an Object Type's `api_name` is not: renaming it would
    /// break every Link Type and external SDK reference to it).
    pub api_name: String,

    pub backing_catalog: Option<String>,

    pub backing_schema: Option<String>,

    pub backing_table: Option<String>,

    pub color: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub data_dock_id: Option<uuid::Uuid>,

    pub description: Option<String>,

    pub display_name: String,

    pub icon: Option<String>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub plural_display_name: Option<String>,

    pub primary_key_column: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            backing_catalog: None,
            backing_schema: None,
            backing_table: None,
            color: None,
            created_at,
            creator_id,
            data_dock_id: None,
            description: None,
            display_name: display_name.into(),
            icon: None,
            id,
            organization_id,
            plural_display_name: None,
            primary_key_column: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObjectType {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.optional("backing_catalog")?;
        let field_2 = fields.optional("backing_schema")?;
        let field_3 = fields.optional("backing_table")?;
        let field_4 = fields.optional("color")?;
        let field_5 = fields.required("created_at")?;
        let field_6 = fields.required("creator_id")?;
        let field_7 = fields.optional("data_dock_id")?;
        let field_8 = fields.optional("description")?;
        let field_9 = fields.required("display_name")?;
        let field_10 = fields.optional("icon")?;
        let field_11 = fields.required("id")?;
        let field_12 = fields.required("organization_id")?;
        let field_13 = fields.optional("plural_display_name")?;
        let field_14 = fields.optional("primary_key_column")?;
        let field_15 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            backing_catalog: field_1,
            backing_schema: field_2,
            backing_table: field_3,
            color: field_4,
            created_at: field_5,
            creator_id: field_6,
            data_dock_id: field_7,
            description: field_8,
            display_name: field_9,
            icon: field_10,
            id: field_11,
            organization_id: field_12,
            plural_display_name: field_13,
            primary_key_column: field_14,
            updated_at: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectType {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        crate::models::codec::put_some(out, "backing_catalog", &self.backing_catalog)?;
        crate::models::codec::put_some(out, "backing_schema", &self.backing_schema)?;
        crate::models::codec::put_some(out, "backing_table", &self.backing_table)?;
        crate::models::codec::put_some(out, "color", &self.color)?;
        out.put("created_at", &self.created_at)?;
        out.put("creator_id", &self.creator_id)?;
        crate::models::codec::put_some(out, "data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "icon", &self.icon)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "plural_display_name", &self.plural_display_name)?;
        crate::models::codec::put_some(out, "primary_key_column", &self.primary_key_column)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectType {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectType {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
