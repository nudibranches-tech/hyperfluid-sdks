// this file is @generated
use super::ai_usage_point::AiUsagePoint;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiUsageSeries {
    /// Organization id, model name or `{principal_type}:{principal_id}`;
    /// `__other__` for the folded remainder.
    pub key: String,

    pub label: String,

    /// One point per step of the window, ascending, zero-filled.
    pub points: Vec<AiUsagePoint>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiUsageSeries {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        key: impl Into<String>,
        label: impl Into<String>,
        points: Vec<AiUsagePoint>,
    ) -> Self {
        Self {
            key: key.into(),
            label: label.into(),
            points,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiUsageSeries {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("label")?;
        let field_2 = fields.required("points")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            label: field_1,
            points: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiUsageSeries {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("label", &self.label)?;
        out.put("points", &self.points)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiUsageSeries {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiUsageSeries {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
