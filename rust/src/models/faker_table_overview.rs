// this file is @generated
use super::{faker_table_fields::FakerTableFields, resource_source::ResourceSource};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FakerTableOverview {
    /// Annotations of the table when `source = Crd`. Empty otherwise.
    pub annotations: Option<std::collections::HashMap<String, String>>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_container_id: uuid::Uuid,

    pub fields: Vec<FakerTableFields>,

    pub id: uuid::Uuid,

    pub name: String,

    pub raw_sql: Option<String>,

    pub source: Option<ResourceSource>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        data_container_id: uuid::Uuid,
        fields: Vec<FakerTableFields>,
        id: uuid::Uuid,
        name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            annotations: None,
            created_at,
            data_container_id,
            fields,
            id,
            name: name.into(),
            raw_sql: None,
            source: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FakerTableOverview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("annotations")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("data_container_id")?;
        let field_3 = fields.required("fields")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("raw_sql")?;
        let field_7 = fields.optional("source")?;
        let field_8 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            annotations: field_0,
            created_at: field_1,
            data_container_id: field_2,
            fields: field_3,
            id: field_4,
            name: field_5,
            raw_sql: field_6,
            source: field_7,
            updated_at: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FakerTableOverview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "annotations", &self.annotations)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_container_id", &self.data_container_id)?;
        out.put("fields", &self.fields)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "raw_sql", &self.raw_sql)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FakerTableOverview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FakerTableOverview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
