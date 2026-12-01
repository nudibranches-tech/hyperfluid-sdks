// this file is @generated
use super::feature_request::FeatureRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct RequestPayloadFeatureVariant {
    pub kind: String,

    pub payload: FeatureRequest,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RequestPayloadFeatureVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(payload: FeatureRequest) -> Self {
        Self {
            kind: "feature".into(),
            payload,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RequestPayloadFeatureVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("payload")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            payload: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RequestPayloadFeatureVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("payload", &self.payload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RequestPayloadFeatureVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RequestPayloadFeatureVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
