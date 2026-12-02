// this file is @generated
use super::helm_conversion_object_ref::HelmConversionObjectRef;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionMaskedValue {
    pub pointer: String,

    pub source: HelmConversionObjectRef,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionMaskedValue {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pointer: impl Into<String>, source: HelmConversionObjectRef) -> Self {
        Self {
            pointer: pointer.into(),
            source,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionMaskedValue {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("pointer")?;
        let field_1 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            pointer: field_0,
            source: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionMaskedValue {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("pointer", &self.pointer)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionMaskedValue {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionMaskedValue {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
