// this file is @generated
use super::stored_validation_error::StoredValidationError;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamValidationErrorsResponse {
    pub errors: Vec<StoredValidationError>,

    pub run_id: uuid::Uuid,

    /// Every violation the bundle had; `errors` keeps the first twenty.
    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamValidationErrorsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(errors: Vec<StoredValidationError>, run_id: uuid::Uuid, total: i32) -> Self {
        Self {
            errors,
            run_id,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamValidationErrorsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("errors")?;
        let field_1 = fields.required("run_id")?;
        let field_2 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            errors: field_0,
            run_id: field_1,
            total: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamValidationErrorsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("errors", &self.errors)?;
        out.put("run_id", &self.run_id)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamValidationErrorsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamValidationErrorsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
