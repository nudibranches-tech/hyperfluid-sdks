// this file is @generated
use super::resource_source::ResourceSource;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FakerSchemaOverview {
    /// Annotations of the schema when `source = Crd`. Empty otherwise.
    pub annotations: Option<std::collections::HashMap<String, String>>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_container_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub source: Option<ResourceSource>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerSchemaOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        data_container_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            annotations: None,
            created_at,
            data_container_id,
            id,
            name: name.into(),
            source: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FakerSchemaOverview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("annotations")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("data_container_id")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("source")?;
        let field_6 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            annotations: field_0,
            created_at: field_1,
            data_container_id: field_2,
            id: field_3,
            name: field_4,
            source: field_5,
            updated_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FakerSchemaOverview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "annotations", &self.annotations)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_container_id", &self.data_container_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FakerSchemaOverview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FakerSchemaOverview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
