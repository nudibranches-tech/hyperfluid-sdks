// this file is @generated
use super::self_limit_input::SelfLimitInput;

/// `PUT .../sapience/budgets/limits` body: the WHOLE list of the organization's
/// rows. A row absent from it is deleted, and sending the same list twice
/// changes nothing.
#[derive(Clone, Debug, PartialEq)]
pub struct SetSelfLimitsRequest {
    pub limits: Vec<SelfLimitInput>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetSelfLimitsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(limits: Vec<SelfLimitInput>) -> Self {
        Self {
            limits,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetSelfLimitsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("limits")?;
        let rest = fields.rest()?;
        Ok(Self {
            limits: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetSelfLimitsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("limits", &self.limits)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetSelfLimitsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetSelfLimitsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
