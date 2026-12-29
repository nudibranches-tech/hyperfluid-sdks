// this file is @generated
use super::mcp_usage_freshness::McpUsageFreshness;

/// The part of the period the numbers stand for. Outside of it nothing is known:
/// show no zero there.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpUsageCoverage {
    pub counted_from: chrono::DateTime<chrono::Utc>,

    pub counted_through: chrono::DateTime<chrono::Utc>,

    pub freshness: McpUsageFreshness,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpUsageCoverage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counted_from: chrono::DateTime<chrono::Utc>,
        counted_through: chrono::DateTime<chrono::Utc>,
        freshness: impl Into<McpUsageFreshness>,
    ) -> Self {
        Self {
            counted_from,
            counted_through,
            freshness: freshness.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpUsageCoverage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counted_from")?;
        let field_1 = fields.required("counted_through")?;
        let field_2 = fields.required("freshness")?;
        let rest = fields.rest()?;
        Ok(Self {
            counted_from: field_0,
            counted_through: field_1,
            freshness: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpUsageCoverage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counted_from", &self.counted_from)?;
        out.put("counted_through", &self.counted_through)?;
        out.put("freshness", &self.freshness)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpUsageCoverage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpUsageCoverage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
