// this file is @generated
use super::eligibility_via::EligibilityVia;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EligibilitySource {
    /// The role or group name; the permission key for a direct grant.
    pub name: String,

    pub via: EligibilityVia,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EligibilitySource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, via: impl Into<EligibilityVia>) -> Self {
        Self {
            name: name.into(),
            via: via.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EligibilitySource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("via")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            via: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EligibilitySource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("via", &self.via)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EligibilitySource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EligibilitySource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
