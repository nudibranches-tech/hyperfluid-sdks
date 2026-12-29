// this file is @generated

/// Calls by how they ended. Refusals are in `calls`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpCallCounts {
    pub calls: i64,

    /// The server returned an error, or could not be reached.
    pub failed: i64,

    /// Stopped by the gateway.
    pub refused: i64,

    pub succeeded: i64,

    /// The tool may have run.
    pub unknown: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpCallCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(calls: i64, failed: i64, refused: i64, succeeded: i64, unknown: i64) -> Self {
        Self {
            calls,
            failed,
            refused,
            succeeded,
            unknown,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpCallCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("calls")?;
        let field_1 = fields.required("failed")?;
        let field_2 = fields.required("refused")?;
        let field_3 = fields.required("succeeded")?;
        let field_4 = fields.required("unknown")?;
        let rest = fields.rest()?;
        Ok(Self {
            calls: field_0,
            failed: field_1,
            refused: field_2,
            succeeded: field_3,
            unknown: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpCallCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("calls", &self.calls)?;
        out.put("failed", &self.failed)?;
        out.put("refused", &self.refused)?;
        out.put("succeeded", &self.succeeded)?;
        out.put("unknown", &self.unknown)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpCallCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpCallCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
