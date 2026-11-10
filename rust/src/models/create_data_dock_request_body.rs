// this file is @generated
use super::data_dock_kind_request::DataDockKindRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateDataDockRequestBody {
    pub connection_kind: DataDockKindRequest,

    pub harbor_id: uuid::Uuid,

    pub name: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDataDockRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection_kind: impl Into<DataDockKindRequest>,
        harbor_id: uuid::Uuid,
        name: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            connection_kind: connection_kind.into(),
            harbor_id,
            name: name.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateDataDockRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connection_kind")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection_kind: field_0,
            harbor_id: field_1,
            name: field_2,
            slug: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateDataDockRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connection_kind", &self.connection_kind)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("name", &self.name)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateDataDockRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateDataDockRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
