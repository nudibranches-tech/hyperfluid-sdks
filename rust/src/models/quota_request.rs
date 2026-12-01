// this file is @generated
use super::custom_limit_field::CustomLimitField;

/// A higher value for one limit of the organization's plan.
#[derive(Clone, Debug, PartialEq)]
pub struct QuotaRequest {
    pub field: CustomLimitField,

    /// The value asked for, at least 1 and within the width of the field.
    pub requested: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuotaRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(field: impl Into<CustomLimitField>, requested: i64) -> Self {
        Self {
            field: field.into(),
            requested,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QuotaRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("field")?;
        let field_1 = fields.required("requested")?;
        let rest = fields.rest()?;
        Ok(Self {
            field: field_0,
            requested: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QuotaRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("field", &self.field)?;
        out.put("requested", &self.requested)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QuotaRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QuotaRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
