// this file is @generated
use super::target_line::TargetLine;

/// What the requester holds today and how they asked before.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TargetSummary {
    pub approved_90d: i32,

    /// Bindings in environments the viewer cannot read, counted and not named.
    pub hidden_lines: i32,

    /// The requester's own bindings in the organization and in the environments
    /// the viewer can read.
    pub lines: Vec<TargetLine>,

    pub rejected_90d: i32,

    /// Requests the requester opened in the last 90 days, this one excluded.
    pub requests_90d: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TargetSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approved_90d: i32,
        hidden_lines: i32,
        lines: Vec<TargetLine>,
        rejected_90d: i32,
        requests_90d: i32,
    ) -> Self {
        Self {
            approved_90d,
            hidden_lines,
            lines,
            rejected_90d,
            requests_90d,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TargetSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approved_90d")?;
        let field_1 = fields.required("hidden_lines")?;
        let field_2 = fields.required("lines")?;
        let field_3 = fields.required("rejected_90d")?;
        let field_4 = fields.required("requests_90d")?;
        let rest = fields.rest()?;
        Ok(Self {
            approved_90d: field_0,
            hidden_lines: field_1,
            lines: field_2,
            rejected_90d: field_3,
            requests_90d: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TargetSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approved_90d", &self.approved_90d)?;
        out.put("hidden_lines", &self.hidden_lines)?;
        out.put("lines", &self.lines)?;
        out.put("rejected_90d", &self.rejected_90d)?;
        out.put("requests_90d", &self.requests_90d)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TargetSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TargetSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
