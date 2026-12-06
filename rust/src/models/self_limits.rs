// this file is @generated
use super::self_limit::SelfLimit;

/// `GET|PUT .../sapience/budgets/limits` answer: every row the organization
/// set, narrowest scope first.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SelfLimits {
    pub limits: Vec<SelfLimit>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SelfLimits {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(limits: Vec<SelfLimit>) -> Self {
        Self {
            limits,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SelfLimits {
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

impl crate::models::codec::Encode for SelfLimits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("limits", &self.limits)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SelfLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SelfLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
