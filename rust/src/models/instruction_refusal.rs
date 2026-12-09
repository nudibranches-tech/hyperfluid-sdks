// this file is @generated

/// Why an instruction failed, as the route would have refused it: the status and the body, so the
/// console words it as it words any refusal.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionRefusal {
    /// The `Problem` the route would have answered.
    pub problem: std::collections::HashMap<String, serde_json::Value>,

    pub status: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionRefusal {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(problem: std::collections::HashMap<String, serde_json::Value>, status: i32) -> Self {
        Self {
            problem,
            status,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionRefusal {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("problem")?;
        let field_1 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            problem: field_0,
            status: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionRefusal {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("problem", &self.problem)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionRefusal {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionRefusal {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
