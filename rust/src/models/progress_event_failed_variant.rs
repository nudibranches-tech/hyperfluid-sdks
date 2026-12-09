// this file is @generated

/// The step under way failed: the status and the body the same request would have been
/// refused with, so that the page says it in the same words.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProgressEventFailedVariant {
    pub problem: std::collections::HashMap<String, serde_json::Value>,

    pub status: i32,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProgressEventFailedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(problem: std::collections::HashMap<String, serde_json::Value>, status: i32) -> Self {
        Self {
            problem,
            status,
            r#type: "failed".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProgressEventFailedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("problem")?;
        let field_1 = fields.required("status")?;
        let field_2 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            problem: field_0,
            status: field_1,
            r#type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProgressEventFailedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("problem", &self.problem)?;
        out.put("status", &self.status)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProgressEventFailedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProgressEventFailedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
