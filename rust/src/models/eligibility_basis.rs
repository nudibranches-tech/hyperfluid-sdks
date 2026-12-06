// this file is @generated
use super::eligibility_source::EligibilitySource;

/// Why the viewer may decide.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EligibilityBasis {
    /// What the viewer must hold to decide this request.
    pub keys: Vec<String>,

    /// The viewer holds all of it with no end.
    pub permanent: bool,

    pub via: Vec<EligibilitySource>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EligibilityBasis {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(keys: Vec<String>, permanent: bool, via: Vec<EligibilitySource>) -> Self {
        Self {
            keys,
            permanent,
            via,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EligibilityBasis {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("keys")?;
        let field_1 = fields.required("permanent")?;
        let field_2 = fields.required("via")?;
        let rest = fields.rest()?;
        Ok(Self {
            keys: field_0,
            permanent: field_1,
            via: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EligibilityBasis {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("keys", &self.keys)?;
        out.put("permanent", &self.permanent)?;
        out.put("via", &self.via)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EligibilityBasis {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EligibilityBasis {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
