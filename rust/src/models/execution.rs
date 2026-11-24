// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Execution {
    pub attacker_perspective: String,

    pub instructions: Vec<String>,

    pub observed_result: String,

    pub payloads: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Execution {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attacker_perspective: impl Into<String>,
        instructions: Vec<String>,
        observed_result: impl Into<String>,
        payloads: Vec<String>,
    ) -> Self {
        Self {
            attacker_perspective: attacker_perspective.into(),
            instructions,
            observed_result: observed_result.into(),
            payloads,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Execution {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attacker_perspective")?;
        let field_1 = fields.required("instructions")?;
        let field_2 = fields.required("observed_result")?;
        let field_3 = fields.required("payloads")?;
        let rest = fields.rest()?;
        Ok(Self {
            attacker_perspective: field_0,
            instructions: field_1,
            observed_result: field_2,
            payloads: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Execution {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attacker_perspective", &self.attacker_perspective)?;
        out.put("instructions", &self.instructions)?;
        out.put("observed_result", &self.observed_result)?;
        out.put("payloads", &self.payloads)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Execution {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Execution {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
