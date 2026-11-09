// this file is @generated
use super::{
    egress_destination_kind_dto::EgressDestinationKindDto, egress_verdict_dto::EgressVerdictDto,
};

/// One aggregated (destination, verdict, port) row.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressFlowSummaryDto {
    pub count: i64,

    pub destination: String,

    pub kind: EgressDestinationKindDto,

    pub last_seen: chrono::DateTime<chrono::Utc>,

    /// Destination port shared by every flow counted in this row — the same
    /// host on two ports is two rows. `null` when the L4 protocol was neither
    /// TCP nor UDP.
    pub port: Option<i32>,

    pub verdict: EgressVerdictDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressFlowSummaryDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        count: i64,
        destination: impl Into<String>,
        kind: impl Into<EgressDestinationKindDto>,
        last_seen: chrono::DateTime<chrono::Utc>,
        verdict: impl Into<EgressVerdictDto>,
    ) -> Self {
        Self {
            count,
            destination: destination.into(),
            kind: kind.into(),
            last_seen,
            port: None,
            verdict: verdict.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressFlowSummaryDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("last_seen")?;
        let field_4 = fields.optional("port")?;
        let field_5 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            destination: field_1,
            kind: field_2,
            last_seen: field_3,
            port: field_4,
            verdict: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressFlowSummaryDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("destination", &self.destination)?;
        out.put("kind", &self.kind)?;
        out.put("last_seen", &self.last_seen)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressFlowSummaryDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressFlowSummaryDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
