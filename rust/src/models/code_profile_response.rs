// this file is @generated
use super::{
    code_owner_dto::CodeOwnerDto, code_profile_sharing_dto::CodeProfileSharingDto,
    code_sandbox_size_dto::CodeSandboxSizeDto, code_secret_ref_dto::CodeSecretRefDto,
    code_secret_variable_dto::CodeSecretVariableDto, code_variable_dto::CodeVariableDto,
    skill_registry_ref_dto::SkillRegistryRefDto, workload_egress::WorkloadEgress,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeProfileResponse {
    /// The caller may edit and delete it. Never for a managed profile.
    pub can_edit: bool,

    pub description: Option<String>,

    pub display_name: String,

    pub docker: Option<bool>,

    pub egress: Option<WorkloadEgress>,

    pub idle_timeout_minutes: Option<i32>,

    /// The platform feature that keeps this profile in sync itself. It is
    /// listed only on request (`include_managed`), and the update and delete
    /// routes refuse it (409 `PROFILE_MANAGED`). Absent on every other profile.
    pub managed_by: Option<String>,

    pub name: String,

    pub openrouter_key: Option<CodeSecretRefDto>,

    pub owner: Option<CodeOwnerDto>,

    pub secrets: Vec<CodeSecretVariableDto>,

    /// The service account (by name) sessions run as; absent = one per
    /// session.
    pub service_account: Option<String>,

    pub setup_script: Option<String>,

    pub sharing: CodeProfileSharingDto,

    pub size: Option<CodeSandboxSizeDto>,

    /// The registries the profile's sessions mount.
    pub skill_registries: Option<Vec<SkillRegistryRefDto>>,

    pub variables: Vec<CodeVariableDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeProfileResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_edit: bool,
        display_name: impl Into<String>,
        name: impl Into<String>,
        secrets: Vec<CodeSecretVariableDto>,
        sharing: impl Into<CodeProfileSharingDto>,
        variables: Vec<CodeVariableDto>,
    ) -> Self {
        Self {
            can_edit,
            description: None,
            display_name: display_name.into(),
            docker: None,
            egress: None,
            idle_timeout_minutes: None,
            managed_by: None,
            name: name.into(),
            openrouter_key: None,
            owner: None,
            secrets,
            service_account: None,
            setup_script: None,
            sharing: sharing.into(),
            size: None,
            skill_registries: None,
            variables,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeProfileResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_edit")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.optional("docker")?;
        let field_4 = fields.optional("egress")?;
        let field_5 = fields.optional("idle_timeout_minutes")?;
        let field_6 = fields.optional("managed_by")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.optional("openrouter_key")?;
        let field_9 = fields.optional("owner")?;
        let field_10 = fields.required("secrets")?;
        let field_11 = fields.optional("service_account")?;
        let field_12 = fields.optional("setup_script")?;
        let field_13 = fields.required("sharing")?;
        let field_14 = fields.optional("size")?;
        let field_15 = fields.optional("skill_registries")?;
        let field_16 = fields.required("variables")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_edit: field_0,
            description: field_1,
            display_name: field_2,
            docker: field_3,
            egress: field_4,
            idle_timeout_minutes: field_5,
            managed_by: field_6,
            name: field_7,
            openrouter_key: field_8,
            owner: field_9,
            secrets: field_10,
            service_account: field_11,
            setup_script: field_12,
            sharing: field_13,
            size: field_14,
            skill_registries: field_15,
            variables: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeProfileResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_edit", &self.can_edit)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "docker", &self.docker)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "idle_timeout_minutes", &self.idle_timeout_minutes)?;
        crate::models::codec::put_some(out, "managed_by", &self.managed_by)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "openrouter_key", &self.openrouter_key)?;
        crate::models::codec::put_some(out, "owner", &self.owner)?;
        out.put("secrets", &self.secrets)?;
        crate::models::codec::put_some(out, "service_account", &self.service_account)?;
        crate::models::codec::put_some(out, "setup_script", &self.setup_script)?;
        out.put("sharing", &self.sharing)?;
        crate::models::codec::put_some(out, "size", &self.size)?;
        crate::models::codec::put_some(out, "skill_registries", &self.skill_registries)?;
        out.put("variables", &self.variables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeProfileResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeProfileResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
