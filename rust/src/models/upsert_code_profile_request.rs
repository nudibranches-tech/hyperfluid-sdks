// this file is @generated
use super::{
    code_profile_sharing_dto::CodeProfileSharingDto, code_sandbox_size_dto::CodeSandboxSizeDto,
    code_secret_ref_dto::CodeSecretRefDto, code_secret_variable_dto::CodeSecretVariableDto,
    code_variable_dto::CodeVariableDto, skill_registry_ref_dto::SkillRegistryRefDto,
    workload_egress::WorkloadEgress,
};

#[derive(Clone, Debug, PartialEq)]
pub struct UpsertCodeProfileRequest {
    pub description: Option<Option<String>>,

    pub display_name: String,

    pub docker: Option<Option<bool>>,

    pub egress: Option<Option<WorkloadEgress>>,

    pub idle_timeout_minutes: Option<Option<i32>>,

    /// DNS label (`[a-z0-9-]`, at most 63). Required on create, ignored on
    /// update.
    pub name: Option<Option<String>>,

    pub openrouter_key: Option<Option<CodeSecretRefDto>>,

    pub secrets: Option<Vec<CodeSecretVariableDto>>,

    pub service_account: Option<Option<String>>,

    pub setup_script: Option<Option<String>>,

    pub sharing: CodeProfileSharingDto,

    pub size: Option<Option<CodeSandboxSizeDto>>,

    /// Absent = the platform essentials and the environment's auto-attached
    /// registries, written out explicitly on the profile.
    pub skill_registries: Option<Option<Vec<SkillRegistryRefDto>>>,

    pub variables: Option<Vec<CodeVariableDto>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpsertCodeProfileRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(display_name: impl Into<String>, sharing: impl Into<CodeProfileSharingDto>) -> Self {
        Self {
            description: None,
            display_name: display_name.into(),
            docker: None,
            egress: None,
            idle_timeout_minutes: None,
            name: None,
            openrouter_key: None,
            secrets: None,
            service_account: None,
            setup_script: None,
            sharing: sharing.into(),
            size: None,
            skill_registries: None,
            variables: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `docker`.
    #[must_use]
    pub fn docker(mut self, docker: impl Into<bool>) -> Self {
        self.docker = Some(Some(docker.into()));
        self
    }

    /// Sends `docker` as `null`, clearing it.
    #[must_use]
    pub fn clear_docker(mut self) -> Self {
        self.docker = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `idle_timeout_minutes`.
    #[must_use]
    pub fn idle_timeout_minutes(mut self, idle_timeout_minutes: impl Into<i32>) -> Self {
        self.idle_timeout_minutes = Some(Some(idle_timeout_minutes.into()));
        self
    }

    /// Sends `idle_timeout_minutes` as `null`, clearing it.
    #[must_use]
    pub fn clear_idle_timeout_minutes(mut self) -> Self {
        self.idle_timeout_minutes = Some(None);
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }

    /// Sets `openrouter_key`.
    #[must_use]
    pub fn openrouter_key(mut self, openrouter_key: impl Into<CodeSecretRefDto>) -> Self {
        self.openrouter_key = Some(Some(openrouter_key.into()));
        self
    }

    /// Sends `openrouter_key` as `null`, clearing it.
    #[must_use]
    pub fn clear_openrouter_key(mut self) -> Self {
        self.openrouter_key = Some(None);
        self
    }

    /// Sets `secrets`.
    #[must_use]
    pub fn secrets(mut self, secrets: impl Into<Vec<CodeSecretVariableDto>>) -> Self {
        self.secrets = Some(secrets.into());
        self
    }

    /// Sets `service_account`.
    #[must_use]
    pub fn service_account(mut self, service_account: impl Into<String>) -> Self {
        self.service_account = Some(Some(service_account.into()));
        self
    }

    /// Sends `service_account` as `null`, clearing it.
    #[must_use]
    pub fn clear_service_account(mut self) -> Self {
        self.service_account = Some(None);
        self
    }

    /// Sets `setup_script`.
    #[must_use]
    pub fn setup_script(mut self, setup_script: impl Into<String>) -> Self {
        self.setup_script = Some(Some(setup_script.into()));
        self
    }

    /// Sends `setup_script` as `null`, clearing it.
    #[must_use]
    pub fn clear_setup_script(mut self) -> Self {
        self.setup_script = Some(None);
        self
    }

    /// Sets `size`.
    #[must_use]
    pub fn size(mut self, size: impl Into<CodeSandboxSizeDto>) -> Self {
        self.size = Some(Some(size.into()));
        self
    }

    /// Sends `size` as `null`, clearing it.
    #[must_use]
    pub fn clear_size(mut self) -> Self {
        self.size = Some(None);
        self
    }

    /// Sets `skill_registries`.
    #[must_use]
    pub fn skill_registries(
        mut self,
        skill_registries: impl Into<Vec<SkillRegistryRefDto>>,
    ) -> Self {
        self.skill_registries = Some(Some(skill_registries.into()));
        self
    }

    /// Sends `skill_registries` as `null`, clearing it.
    #[must_use]
    pub fn clear_skill_registries(mut self) -> Self {
        self.skill_registries = Some(None);
        self
    }

    /// Sets `variables`.
    #[must_use]
    pub fn variables(mut self, variables: impl Into<Vec<CodeVariableDto>>) -> Self {
        self.variables = Some(variables.into());
        self
    }
}

impl crate::models::codec::Decode for UpsertCodeProfileRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.required("display_name")?;
        let field_2 = fields.nullable("docker")?;
        let field_3 = fields.nullable("egress")?;
        let field_4 = fields.nullable("idle_timeout_minutes")?;
        let field_5 = fields.nullable("name")?;
        let field_6 = fields.nullable("openrouter_key")?;
        let field_7 = fields.optional("secrets")?;
        let field_8 = fields.nullable("service_account")?;
        let field_9 = fields.nullable("setup_script")?;
        let field_10 = fields.required("sharing")?;
        let field_11 = fields.nullable("size")?;
        let field_12 = fields.nullable("skill_registries")?;
        let field_13 = fields.optional("variables")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            display_name: field_1,
            docker: field_2,
            egress: field_3,
            idle_timeout_minutes: field_4,
            name: field_5,
            openrouter_key: field_6,
            secrets: field_7,
            service_account: field_8,
            setup_script: field_9,
            sharing: field_10,
            size: field_11,
            skill_registries: field_12,
            variables: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpsertCodeProfileRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "docker", &self.docker)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "idle_timeout_minutes", &self.idle_timeout_minutes)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "openrouter_key", &self.openrouter_key)?;
        crate::models::codec::put_some(out, "secrets", &self.secrets)?;
        crate::models::codec::put_some(out, "service_account", &self.service_account)?;
        crate::models::codec::put_some(out, "setup_script", &self.setup_script)?;
        out.put("sharing", &self.sharing)?;
        crate::models::codec::put_some(out, "size", &self.size)?;
        crate::models::codec::put_some(out, "skill_registries", &self.skill_registries)?;
        crate::models::codec::put_some(out, "variables", &self.variables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpsertCodeProfileRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpsertCodeProfileRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
