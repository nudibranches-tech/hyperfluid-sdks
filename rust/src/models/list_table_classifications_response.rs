// this file is @generated
use super::table_classification_response::TableClassificationResponse;

/// Response for list of table classifications.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListTableClassificationsResponse {
    pub classifications: Vec<TableClassificationResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListTableClassificationsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(classifications: Vec<TableClassificationResponse>) -> Self {
        Self {
            classifications,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListTableClassificationsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classifications")?;
        let rest = fields.rest()?;
        Ok(Self {
            classifications: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListTableClassificationsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classifications", &self.classifications)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListTableClassificationsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListTableClassificationsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
