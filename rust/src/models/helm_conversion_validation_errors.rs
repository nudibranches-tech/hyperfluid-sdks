// this file is @generated
use super::helm_conversion_validation_error::HelmConversionValidationError;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionValidationErrors {
    pub errors: Vec<HelmConversionValidationError>,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionValidationErrors {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(errors: Vec<HelmConversionValidationError>, total: i64) -> Self {
        Self {
            errors,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionValidationErrors {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("errors")?;
        let field_1 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            errors: field_0,
            total: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionValidationErrors {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("errors", &self.errors)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionValidationErrors {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionValidationErrors {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
