// this file is @generated
use super::principal_ref::PrincipalRef;

/// An approved access request.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessOriginRequestVariant {
    pub decided_by: Option<PrincipalRef>,

    pub decided_by_platform: bool,

    pub kind: String,

    pub request_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessOriginRequestVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(decided_by_platform: bool, request_id: uuid::Uuid) -> Self {
        Self {
            decided_by: None,
            decided_by_platform,
            kind: "request".into(),
            request_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessOriginRequestVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("decided_by")?;
        let field_1 = fields.required("decided_by_platform")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("request_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            decided_by: field_0,
            decided_by_platform: field_1,
            kind: field_2,
            request_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessOriginRequestVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "decided_by", &self.decided_by)?;
        out.put("decided_by_platform", &self.decided_by_platform)?;
        out.put("kind", &self.kind)?;
        out.put("request_id", &self.request_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessOriginRequestVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessOriginRequestVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
