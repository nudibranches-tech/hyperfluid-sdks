// this file is @generated
use super::contrast_result::ContrastResult;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContrastReport {
    pub pairs: Vec<ContrastResult>,

    pub pass: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContrastReport {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pairs: Vec<ContrastResult>, pass: bool) -> Self {
        Self {
            pairs,
            pass,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContrastReport {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("pairs")?;
        let field_1 = fields.required("pass")?;
        let rest = fields.rest()?;
        Ok(Self {
            pairs: field_0,
            pass: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContrastReport {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("pairs", &self.pairs)?;
        out.put("pass", &self.pass)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContrastReport {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContrastReport {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
