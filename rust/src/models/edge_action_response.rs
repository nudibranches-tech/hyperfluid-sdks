// this file is @generated
use super::edge_cut::EdgeCut;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EdgeActionResponse {
    pub cut: Option<EdgeCut>,

    pub edge_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EdgeActionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(edge_id: uuid::Uuid) -> Self {
        Self {
            cut: None,
            edge_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EdgeActionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cut")?;
        let field_1 = fields.required("edge_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            cut: field_0,
            edge_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EdgeActionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cut", &self.cut)?;
        out.put("edge_id", &self.edge_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EdgeActionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EdgeActionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
