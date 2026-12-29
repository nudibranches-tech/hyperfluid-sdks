// this file is @generated
use super::{
    mcp_certification_view::McpCertificationView, mcp_effective_limits::McpEffectiveLimits,
    mcp_limits::McpLimits, mcp_server_credential_view::McpServerCredentialView,
    mcp_server_summary::McpServerSummary, mcp_server_tool::McpServerTool,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServerDetail {
    pub all_approved_tools: bool,

    pub certifications: Vec<McpCertificationView>,

    /// Address for an agent, `null` when the installation publishes no gateway.
    pub connection_url: Option<String>,

    pub credential: McpServerCredentialView,

    pub effective_limits: McpEffectiveLimits,

    /// Send it back with an update.
    pub generation: i64,

    pub limits: Option<McpLimits>,

    pub platform_limits: McpEffectiveLimits,

    pub summary: McpServerSummary,

    /// Send it back with a credential.
    pub target_generation: Option<i64>,

    /// Every approved tool, and the enabled ones that are not any more.
    pub tools: Vec<McpServerTool>,

    pub write_tools_allowed: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        all_approved_tools: bool,
        certifications: Vec<McpCertificationView>,
        credential: McpServerCredentialView,
        effective_limits: McpEffectiveLimits,
        generation: i64,
        platform_limits: McpEffectiveLimits,
        summary: McpServerSummary,
        tools: Vec<McpServerTool>,
        write_tools_allowed: bool,
    ) -> Self {
        Self {
            all_approved_tools,
            certifications,
            connection_url: None,
            credential,
            effective_limits,
            generation,
            limits: None,
            platform_limits,
            summary,
            target_generation: None,
            tools,
            write_tools_allowed,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServerDetail {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("all_approved_tools")?;
        let field_1 = fields.required("certifications")?;
        let field_2 = fields.optional("connection_url")?;
        let field_3 = fields.required("credential")?;
        let field_4 = fields.required("effective_limits")?;
        let field_5 = fields.required("generation")?;
        let field_6 = fields.optional("limits")?;
        let field_7 = fields.required("platform_limits")?;
        let field_8 = fields.required("summary")?;
        let field_9 = fields.optional("target_generation")?;
        let field_10 = fields.required("tools")?;
        let field_11 = fields.required("write_tools_allowed")?;
        let rest = fields.rest()?;
        Ok(Self {
            all_approved_tools: field_0,
            certifications: field_1,
            connection_url: field_2,
            credential: field_3,
            effective_limits: field_4,
            generation: field_5,
            limits: field_6,
            platform_limits: field_7,
            summary: field_8,
            target_generation: field_9,
            tools: field_10,
            write_tools_allowed: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerDetail {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("all_approved_tools", &self.all_approved_tools)?;
        out.put("certifications", &self.certifications)?;
        crate::models::codec::put_some(out, "connection_url", &self.connection_url)?;
        out.put("credential", &self.credential)?;
        out.put("effective_limits", &self.effective_limits)?;
        out.put("generation", &self.generation)?;
        crate::models::codec::put_some(out, "limits", &self.limits)?;
        out.put("platform_limits", &self.platform_limits)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::put_some(out, "target_generation", &self.target_generation)?;
        out.put("tools", &self.tools)?;
        out.put("write_tools_allowed", &self.write_tools_allowed)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerDetail {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerDetail {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
