// this file is @generated
use super::{
    mcp_call_counts::McpCallCounts, mcp_caller_usage::McpCallerUsage,
    mcp_server_usage::McpServerUsage, mcp_tool_usage::McpToolUsage,
    mcp_usage_coverage::McpUsageCoverage, mcp_usage_point::McpUsagePoint,
};

/// Tool calls of the organization. They use no tokens and no credits.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpUsageView {
    pub bucket_seconds: i64,

    /// The 50 that call the most.
    pub callers: Vec<McpCallerUsage>,

    pub coverage: McpUsageCoverage,

    /// The period read, in whole hours.
    pub from: chrono::DateTime<chrono::Utc>,

    /// Whether there are others.
    pub more_callers: bool,

    /// Whether there are others.
    pub more_tools: bool,

    pub series: Vec<McpUsagePoint>,

    pub servers: Vec<McpServerUsage>,

    pub to: chrono::DateTime<chrono::Utc>,

    /// The 50 most called.
    pub tools: Vec<McpToolUsage>,

    pub totals: McpCallCounts,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpUsageView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_seconds: i64,
        callers: Vec<McpCallerUsage>,
        coverage: McpUsageCoverage,
        from: chrono::DateTime<chrono::Utc>,
        more_callers: bool,
        more_tools: bool,
        series: Vec<McpUsagePoint>,
        servers: Vec<McpServerUsage>,
        to: chrono::DateTime<chrono::Utc>,
        tools: Vec<McpToolUsage>,
        totals: McpCallCounts,
    ) -> Self {
        Self {
            bucket_seconds,
            callers,
            coverage,
            from,
            more_callers,
            more_tools,
            series,
            servers,
            to,
            tools,
            totals,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpUsageView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_seconds")?;
        let field_1 = fields.required("callers")?;
        let field_2 = fields.required("coverage")?;
        let field_3 = fields.required("from")?;
        let field_4 = fields.required("more_callers")?;
        let field_5 = fields.required("more_tools")?;
        let field_6 = fields.required("series")?;
        let field_7 = fields.required("servers")?;
        let field_8 = fields.required("to")?;
        let field_9 = fields.required("tools")?;
        let field_10 = fields.required("totals")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_seconds: field_0,
            callers: field_1,
            coverage: field_2,
            from: field_3,
            more_callers: field_4,
            more_tools: field_5,
            series: field_6,
            servers: field_7,
            to: field_8,
            tools: field_9,
            totals: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpUsageView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_seconds", &self.bucket_seconds)?;
        out.put("callers", &self.callers)?;
        out.put("coverage", &self.coverage)?;
        out.put("from", &self.from)?;
        out.put("more_callers", &self.more_callers)?;
        out.put("more_tools", &self.more_tools)?;
        out.put("series", &self.series)?;
        out.put("servers", &self.servers)?;
        out.put("to", &self.to)?;
        out.put("tools", &self.tools)?;
        out.put("totals", &self.totals)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpUsageView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpUsageView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
