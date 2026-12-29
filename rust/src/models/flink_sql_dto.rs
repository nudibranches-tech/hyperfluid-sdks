// this file is @generated

/// A SQL script, at most 64 KiB, run by the platform's SQL runner.
#[derive(Clone, Debug, PartialEq)]
pub struct FlinkSqlDto {
    pub script: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkSqlDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(script: impl Into<String>) -> Self {
        Self {
            script: script.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkSqlDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("script")?;
        let rest = fields.rest()?;
        Ok(Self {
            script: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkSqlDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("script", &self.script)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkSqlDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkSqlDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
