// this file is @generated
use super::contextual_restriction_response::ContextualRestrictionResponse;

/// Response for list of contextual restrictions.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListContextualRestrictionsResponse {
    pub restrictions: Vec<ContextualRestrictionResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListContextualRestrictionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(restrictions: Vec<ContextualRestrictionResponse>) -> Self {
        Self {
            restrictions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListContextualRestrictionsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("restrictions")?;
        let rest = fields.rest()?;
        Ok(Self {
            restrictions: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListContextualRestrictionsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("restrictions", &self.restrictions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListContextualRestrictionsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListContextualRestrictionsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
