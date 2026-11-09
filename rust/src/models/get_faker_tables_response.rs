// this file is @generated
use super::faker_table_overview::FakerTableOverview;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GetFakerTablesResponse {
    pub data: Vec<FakerTableOverview>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GetFakerTablesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<FakerTableOverview>) -> Self {
        Self {
            data,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GetFakerTablesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GetFakerTablesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GetFakerTablesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GetFakerTablesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
