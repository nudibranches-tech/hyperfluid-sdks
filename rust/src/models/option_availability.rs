// this file is @generated
use super::bucket_option_unavailable::BucketOptionUnavailable;

/// Whether an option can be set on a bucket of a zone, and why not.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OptionAvailability {
    pub available: bool,

    pub unavailable_reason: Option<BucketOptionUnavailable>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OptionAvailability {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(available: bool) -> Self {
        Self {
            available,
            unavailable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OptionAvailability {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.optional("unavailable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            unavailable_reason: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OptionAvailability {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        crate::models::codec::put_some(out, "unavailable_reason", &self.unavailable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OptionAvailability {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OptionAvailability {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
