// this file is @generated
use super::analytics_trend_point::AnalyticsTrendPoint;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AnalyticsTrends {
    pub granularity: String,

    pub points: Vec<AnalyticsTrendPoint>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AnalyticsTrends {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(granularity: impl Into<String>, points: Vec<AnalyticsTrendPoint>) -> Self {
        Self {
            granularity: granularity.into(),
            points,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AnalyticsTrends {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("granularity")?;
        let field_1 = fields.required("points")?;
        let rest = fields.rest()?;
        Ok(Self {
            granularity: field_0,
            points: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AnalyticsTrends {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("granularity", &self.granularity)?;
        out.put("points", &self.points)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AnalyticsTrends {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AnalyticsTrends {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
