// this file is @generated
use super::egress_attacher_dto::EgressAttacherDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressListImpactResponse {
    pub attached: Vec<EgressAttacherDto>,

    pub count: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressListImpactResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attached: Vec<EgressAttacherDto>, count: i32) -> Self {
        Self {
            attached,
            count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressListImpactResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attached")?;
        let field_1 = fields.required("count")?;
        let rest = fields.rest()?;
        Ok(Self {
            attached: field_0,
            count: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressListImpactResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attached", &self.attached)?;
        out.put("count", &self.count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressListImpactResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressListImpactResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
