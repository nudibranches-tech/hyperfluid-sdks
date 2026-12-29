// this file is @generated
use super::{
    mcp_certification_view::McpCertificationView, mcp_credential_mode::McpCredentialMode,
    mcp_effective_limits::McpEffectiveLimits, mcp_offered_tool::McpOfferedTool,
};

/// A server the platform offers to the organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpOfferedServer {
    /// Whether the platform can serve it now.
    pub available: bool,

    pub certifications: Vec<McpCertificationView>,

    pub credential_mode: McpCredentialMode,

    pub description: Option<String>,

    pub display_name: String,

    /// Name of the catalog entry.
    pub entry: String,

    pub limits: McpEffectiveLimits,

    /// Certifications the organization requires and this server does not have.
    pub missing_certifications: Vec<String>,

    /// Public address the organization's credential is sent to. `null` for a
    /// server run by the platform.
    pub origin: Option<String>,

    pub publisher: Option<String>,

    /// Whether the server runs on this platform rather than at a third party.
    pub run_by_platform: bool,

    /// Name of the organization's server for this entry, when it has one.
    pub server: Option<String>,

    /// A name no server of the organization ever had.
    pub suggested_name: String,

    pub suspended_by_platform: bool,

    /// Send it back with the organization's credential.
    pub target_generation: Option<i64>,

    /// The approved tools.
    pub tools: Vec<McpOfferedTool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpOfferedServer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        certifications: Vec<McpCertificationView>,
        credential_mode: impl Into<McpCredentialMode>,
        display_name: impl Into<String>,
        entry: impl Into<String>,
        limits: McpEffectiveLimits,
        missing_certifications: Vec<String>,
        run_by_platform: bool,
        suggested_name: impl Into<String>,
        suspended_by_platform: bool,
        tools: Vec<McpOfferedTool>,
    ) -> Self {
        Self {
            available,
            certifications,
            credential_mode: credential_mode.into(),
            description: None,
            display_name: display_name.into(),
            entry: entry.into(),
            limits,
            missing_certifications,
            origin: None,
            publisher: None,
            run_by_platform,
            server: None,
            suggested_name: suggested_name.into(),
            suspended_by_platform,
            target_generation: None,
            tools,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpOfferedServer {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("certifications")?;
        let field_2 = fields.required("credential_mode")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("display_name")?;
        let field_5 = fields.required("entry")?;
        let field_6 = fields.required("limits")?;
        let field_7 = fields.required("missing_certifications")?;
        let field_8 = fields.optional("origin")?;
        let field_9 = fields.optional("publisher")?;
        let field_10 = fields.required("run_by_platform")?;
        let field_11 = fields.optional("server")?;
        let field_12 = fields.required("suggested_name")?;
        let field_13 = fields.required("suspended_by_platform")?;
        let field_14 = fields.optional("target_generation")?;
        let field_15 = fields.required("tools")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            certifications: field_1,
            credential_mode: field_2,
            description: field_3,
            display_name: field_4,
            entry: field_5,
            limits: field_6,
            missing_certifications: field_7,
            origin: field_8,
            publisher: field_9,
            run_by_platform: field_10,
            server: field_11,
            suggested_name: field_12,
            suspended_by_platform: field_13,
            target_generation: field_14,
            tools: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpOfferedServer {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("certifications", &self.certifications)?;
        out.put("credential_mode", &self.credential_mode)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        out.put("entry", &self.entry)?;
        out.put("limits", &self.limits)?;
        out.put("missing_certifications", &self.missing_certifications)?;
        crate::models::codec::put_some(out, "origin", &self.origin)?;
        crate::models::codec::put_some(out, "publisher", &self.publisher)?;
        out.put("run_by_platform", &self.run_by_platform)?;
        crate::models::codec::put_some(out, "server", &self.server)?;
        out.put("suggested_name", &self.suggested_name)?;
        out.put("suspended_by_platform", &self.suspended_by_platform)?;
        crate::models::codec::put_some(out, "target_generation", &self.target_generation)?;
        out.put("tools", &self.tools)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpOfferedServer {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpOfferedServer {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
