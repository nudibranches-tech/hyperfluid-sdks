// this file is @generated
use super::service_account_access_request::ServiceAccountAccessRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct RequestPayloadServiceAccountAccessVariant {
    pub kind: String,

    pub payload: ServiceAccountAccessRequest,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RequestPayloadServiceAccountAccessVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(payload: ServiceAccountAccessRequest) -> Self {
        Self {
            kind: "service_account_access".into(),
            payload,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RequestPayloadServiceAccountAccessVariant {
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

impl crate::models::codec::Encode for RequestPayloadServiceAccountAccessVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("payload", &self.payload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RequestPayloadServiceAccountAccessVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RequestPayloadServiceAccountAccessVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
