// this file is @generated
use super::{
    skill_registry_ref_dto::SkillRegistryRefDto, volume_backup_input::VolumeBackupInput,
    workstation_repository_input::WorkstationRepositoryInput,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateDevWorkstationRequest {
    /// Repositories cloned alongside the primary one, each into its own directory
    /// under `/workspace`. Every entry must use the same `repo_provider` as the
    /// primary: one SCM credential covers the whole workstation.
    pub additional_repositories: Option<Vec<WorkstationRepositoryInput>>,

    /// Names of `EgressAllowlist` CRs (created via the harbor-scoped
    /// egress-allowlists API) this workstation may reach on top of
    /// `extra_fqdns`. Each must already exist in the harbor's workstation
    /// namespace.
    pub allowlists: Option<Vec<String>>,

    /// Egress allow-list profile: `default` | `restricted` | `extended`.
    pub egress_profile: Option<Option<String>>,

    /// Extra FQDNs this workstation may reach, on top of the profile.
    pub extra_fqdns: Option<Vec<String>>,

    pub harbor_id: uuid::Uuid,

    /// Provider-qualified opencode model id the agent defaults to, e.g.
    /// `<provider>/<model>`. When omitted,
    /// the workstation entrypoint's curated default for the provider applies.
    pub inference_model: Option<Option<String>>,

    /// Inference provider for the agent: `sapience` (in-cluster LLMaaS, default),
    /// `openrouter` (external), or `claude` (Claude Code as the workstation
    /// agent, Anthropic API). Omitted/empty falls back to `sapience`.
    pub inference_provider: Option<Option<String>>,

    /// Managed external LLM providers the agent may reach (openrouter,
    /// anthropic, openai, gemini). Defaults to [openrouter] when omitted.
    pub llm_providers: Option<Option<Vec<String>>>,

    pub name: String,

    /// OCI container runtime (Docker engine sidecar + Block-mode PVC store per
    /// ADR-0019, amended; requires the Kata runtime class). When enabled, the
    /// operator provisions a privileged dockerd sidecar whose privilege is
    /// confined to the workstation microVM.
    ///
    /// Omitted takes the platform default, which is ON wherever workstations run
    /// under Kata (ADR-0019 amendment 2) — pass `false` to opt this workstation
    /// out. A template that declares it needs the runtime turns containers on
    /// regardless, since its image and setup script assume an engine.
    pub oci_enabled: Option<Option<bool>>,

    /// Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to
    /// "20Gi" when oci_enabled is true and size is unset. Only used when enabled.
    pub oci_store_size: Option<Option<String>>,

    /// With `inference_provider: claude` and a key: the workstation's opencode
    /// (the agent chat) also answers, through opencode's native `anthropic`
    /// provider, on that key; `inference_model` is then an Anthropic model id.
    /// Refused with any other provider or without a key. Omitted is off.
    pub opencode_anthropic: Option<Option<bool>>,

    /// Id of a Passe Partout secret of type `plaintext` holding the external
    /// provider API key (`sk-or-...` for OpenRouter, `sk-ant-...` for Claude).
    /// Required when `inference_provider` is `openrouter`; optional for
    /// `claude` (without it the user signs in interactively in the TUI).
    pub openrouter_key_secret_id: Option<Option<uuid::Uuid>>,

    /// SCM provider: `github` (external, default), `gitlab` (external) or
    /// `forgejo` (in-cluster forge). `gitlab` covers gitlab.com and a
    /// self-managed instance alike; which one is decided by the instance URL on
    /// the `scm_secret_id` credential, not here.
    pub repo_provider: Option<Option<String>>,

    pub repo_ref: Option<Option<String>>,

    pub repo_url: String,

    /// A restore point (`GET /volume-backups`) of a workspace to start the new workstation's
    /// `/workspace` volume from (ADR-0063 D9). The restore is started before the workstation
    /// and holds the volume until it is done. The caller must own the point, or hold
    /// `volume_backup:manage_workspaces` (audited), and hold `volume_backup:restore`. `409`
    /// when the point is not complete.
    pub restore_workspace_from: Option<Option<String>>,

    /// Id of a Passe Partout secret of type `scm_credential` holding the git token.
    /// Required for `github` and `gitlab`, where it also carries the instance URL
    /// that identifies a self-managed GitLab; omit for an in-cluster `forgejo`
    /// workstation — the operator mints a token from the owner's OIDC identity
    /// (ADR-0016 phase 2).
    pub scm_secret_id: Option<Option<uuid::Uuid>>,

    /// Id of a Hyperfluid Service-Account to authenticate hfctl with inside the
    /// workstation pod. When set, the operator resolves the SA credentials and
    /// mounts them at /run/secrets/hfctl/sa.json. Optional.
    pub service_account_id: Option<Option<uuid::Uuid>>,

    /// Skill registries to attach (ADR-0039), by name + scope. Harbor-scoped
    /// entries must already exist in this harbor; platform ones are the stock
    /// registries the chart installs.
    ///
    /// Empty is the wire default. Attach-by-default (the wizard pre-checking the
    /// platform essentials registry and any `auto_attach` harbor registry) is
    /// console policy applied by the caller, never a default filled in here.
    /// Capped at `MAX_SKILL_REGISTRIES_PER_WORKSTATION`.
    pub skill_registries: Option<Vec<SkillRegistryRefDto>>,

    /// CRD name of a [`WorkstationTemplate`] to resolve as the workstation's
    /// environment (ADR-0015). When set, the template is resolved at create time
    /// and the resulting base image + setup script are embedded in the CR spec.
    /// When absent, the workstation uses the platform default base, no extra setup.
    pub template_ref: Option<Option<String>>,

    /// Template version to pin. When set alongside `template_ref`, the resolve
    /// step checks that the template's version matches this value. When absent,
    /// the current version is used and recorded.
    pub template_version: Option<Option<String>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDevWorkstationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        name: impl Into<String>,
        repo_url: impl Into<String>,
    ) -> Self {
        Self {
            additional_repositories: None,
            allowlists: None,
            egress_profile: None,
            extra_fqdns: None,
            harbor_id,
            inference_model: None,
            inference_provider: None,
            llm_providers: None,
            name: name.into(),
            oci_enabled: None,
            oci_store_size: None,
            opencode_anthropic: None,
            openrouter_key_secret_id: None,
            repo_provider: None,
            repo_ref: None,
            repo_url: repo_url.into(),
            restore_workspace_from: None,
            scm_secret_id: None,
            service_account_id: None,
            skill_registries: None,
            template_ref: None,
            template_version: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `additional_repositories`.
    #[must_use]
    pub fn additional_repositories(
        mut self,
        additional_repositories: impl Into<Vec<WorkstationRepositoryInput>>,
    ) -> Self {
        self.additional_repositories = Some(additional_repositories.into());
        self
    }

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(allowlists.into());
        self
    }

    /// Sets `egress_profile`.
    #[must_use]
    pub fn egress_profile(mut self, egress_profile: impl Into<String>) -> Self {
        self.egress_profile = Some(Some(egress_profile.into()));
        self
    }

    /// Sends `egress_profile` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress_profile(mut self) -> Self {
        self.egress_profile = Some(None);
        self
    }

    /// Sets `extra_fqdns`.
    #[must_use]
    pub fn extra_fqdns(mut self, extra_fqdns: impl Into<Vec<String>>) -> Self {
        self.extra_fqdns = Some(extra_fqdns.into());
        self
    }

    /// Sets `inference_model`.
    #[must_use]
    pub fn inference_model(mut self, inference_model: impl Into<String>) -> Self {
        self.inference_model = Some(Some(inference_model.into()));
        self
    }

    /// Sends `inference_model` as `null`, clearing it.
    #[must_use]
    pub fn clear_inference_model(mut self) -> Self {
        self.inference_model = Some(None);
        self
    }

    /// Sets `inference_provider`.
    #[must_use]
    pub fn inference_provider(mut self, inference_provider: impl Into<String>) -> Self {
        self.inference_provider = Some(Some(inference_provider.into()));
        self
    }

    /// Sends `inference_provider` as `null`, clearing it.
    #[must_use]
    pub fn clear_inference_provider(mut self) -> Self {
        self.inference_provider = Some(None);
        self
    }

    /// Sets `llm_providers`.
    #[must_use]
    pub fn llm_providers(mut self, llm_providers: impl Into<Vec<String>>) -> Self {
        self.llm_providers = Some(Some(llm_providers.into()));
        self
    }

    /// Sends `llm_providers` as `null`, clearing it.
    #[must_use]
    pub fn clear_llm_providers(mut self) -> Self {
        self.llm_providers = Some(None);
        self
    }

    /// Sets `oci_enabled`.
    #[must_use]
    pub fn oci_enabled(mut self, oci_enabled: impl Into<bool>) -> Self {
        self.oci_enabled = Some(Some(oci_enabled.into()));
        self
    }

    /// Sends `oci_enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_oci_enabled(mut self) -> Self {
        self.oci_enabled = Some(None);
        self
    }

    /// Sets `oci_store_size`.
    #[must_use]
    pub fn oci_store_size(mut self, oci_store_size: impl Into<String>) -> Self {
        self.oci_store_size = Some(Some(oci_store_size.into()));
        self
    }

    /// Sends `oci_store_size` as `null`, clearing it.
    #[must_use]
    pub fn clear_oci_store_size(mut self) -> Self {
        self.oci_store_size = Some(None);
        self
    }

    /// Sets `opencode_anthropic`.
    #[must_use]
    pub fn opencode_anthropic(mut self, opencode_anthropic: impl Into<bool>) -> Self {
        self.opencode_anthropic = Some(Some(opencode_anthropic.into()));
        self
    }

    /// Sends `opencode_anthropic` as `null`, clearing it.
    #[must_use]
    pub fn clear_opencode_anthropic(mut self) -> Self {
        self.opencode_anthropic = Some(None);
        self
    }

    /// Sets `openrouter_key_secret_id`.
    #[must_use]
    pub fn openrouter_key_secret_id(
        mut self,
        openrouter_key_secret_id: impl Into<uuid::Uuid>,
    ) -> Self {
        self.openrouter_key_secret_id = Some(Some(openrouter_key_secret_id.into()));
        self
    }

    /// Sends `openrouter_key_secret_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_openrouter_key_secret_id(mut self) -> Self {
        self.openrouter_key_secret_id = Some(None);
        self
    }

    /// Sets `repo_provider`.
    #[must_use]
    pub fn repo_provider(mut self, repo_provider: impl Into<String>) -> Self {
        self.repo_provider = Some(Some(repo_provider.into()));
        self
    }

    /// Sends `repo_provider` as `null`, clearing it.
    #[must_use]
    pub fn clear_repo_provider(mut self) -> Self {
        self.repo_provider = Some(None);
        self
    }

    /// Sets `repo_ref`.
    #[must_use]
    pub fn repo_ref(mut self, repo_ref: impl Into<String>) -> Self {
        self.repo_ref = Some(Some(repo_ref.into()));
        self
    }

    /// Sends `repo_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_repo_ref(mut self) -> Self {
        self.repo_ref = Some(None);
        self
    }

    /// Sets `restore_workspace_from`.
    #[must_use]
    pub fn restore_workspace_from(mut self, restore_workspace_from: impl Into<String>) -> Self {
        self.restore_workspace_from = Some(Some(restore_workspace_from.into()));
        self
    }

    /// Sends `restore_workspace_from` as `null`, clearing it.
    #[must_use]
    pub fn clear_restore_workspace_from(mut self) -> Self {
        self.restore_workspace_from = Some(None);
        self
    }

    /// Sets `scm_secret_id`.
    #[must_use]
    pub fn scm_secret_id(mut self, scm_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.scm_secret_id = Some(Some(scm_secret_id.into()));
        self
    }

    /// Sends `scm_secret_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_scm_secret_id(mut self) -> Self {
        self.scm_secret_id = Some(None);
        self
    }

    /// Sets `service_account_id`.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(Some(service_account_id.into()));
        self
    }

    /// Sends `service_account_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_service_account_id(mut self) -> Self {
        self.service_account_id = Some(None);
        self
    }

    /// Sets `skill_registries`.
    #[must_use]
    pub fn skill_registries(
        mut self,
        skill_registries: impl Into<Vec<SkillRegistryRefDto>>,
    ) -> Self {
        self.skill_registries = Some(skill_registries.into());
        self
    }

    /// Sets `template_ref`.
    #[must_use]
    pub fn template_ref(mut self, template_ref: impl Into<String>) -> Self {
        self.template_ref = Some(Some(template_ref.into()));
        self
    }

    /// Sends `template_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_template_ref(mut self) -> Self {
        self.template_ref = Some(None);
        self
    }

    /// Sets `template_version`.
    #[must_use]
    pub fn template_version(mut self, template_version: impl Into<String>) -> Self {
        self.template_version = Some(Some(template_version.into()));
        self
    }

    /// Sends `template_version` as `null`, clearing it.
    #[must_use]
    pub fn clear_template_version(mut self) -> Self {
        self.template_version = Some(None);
        self
    }

    /// Sets `volume_backup`.
    #[must_use]
    pub fn volume_backup(mut self, volume_backup: impl Into<VolumeBackupInput>) -> Self {
        self.volume_backup = Some(Some(volume_backup.into()));
        self
    }

    /// Sends `volume_backup` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backup(mut self) -> Self {
        self.volume_backup = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateDevWorkstationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("additional_repositories")?;
        let field_1 = fields.optional("allowlists")?;
        let field_2 = fields.nullable("egress_profile")?;
        let field_3 = fields.optional("extra_fqdns")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.nullable("inference_model")?;
        let field_6 = fields.nullable("inference_provider")?;
        let field_7 = fields.nullable("llm_providers")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.nullable("oci_enabled")?;
        let field_10 = fields.nullable("oci_store_size")?;
        let field_11 = fields.nullable("opencode_anthropic")?;
        let field_12 = fields.nullable("openrouter_key_secret_id")?;
        let field_13 = fields.nullable("repo_provider")?;
        let field_14 = fields.nullable("repo_ref")?;
        let field_15 = fields.required("repo_url")?;
        let field_16 = fields.nullable("restore_workspace_from")?;
        let field_17 = fields.nullable("scm_secret_id")?;
        let field_18 = fields.nullable("service_account_id")?;
        let field_19 = fields.optional("skill_registries")?;
        let field_20 = fields.nullable("template_ref")?;
        let field_21 = fields.nullable("template_version")?;
        let field_22 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            additional_repositories: field_0,
            allowlists: field_1,
            egress_profile: field_2,
            extra_fqdns: field_3,
            harbor_id: field_4,
            inference_model: field_5,
            inference_provider: field_6,
            llm_providers: field_7,
            name: field_8,
            oci_enabled: field_9,
            oci_store_size: field_10,
            opencode_anthropic: field_11,
            openrouter_key_secret_id: field_12,
            repo_provider: field_13,
            repo_ref: field_14,
            repo_url: field_15,
            restore_workspace_from: field_16,
            scm_secret_id: field_17,
            service_account_id: field_18,
            skill_registries: field_19,
            template_ref: field_20,
            template_version: field_21,
            volume_backup: field_22,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateDevWorkstationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "additional_repositories",
            &self.additional_repositories,
        )?;
        crate::models::codec::put_some(out, "allowlists", &self.allowlists)?;
        crate::models::codec::put_some(out, "egress_profile", &self.egress_profile)?;
        crate::models::codec::put_some(out, "extra_fqdns", &self.extra_fqdns)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "inference_model", &self.inference_model)?;
        crate::models::codec::put_some(out, "inference_provider", &self.inference_provider)?;
        crate::models::codec::put_some(out, "llm_providers", &self.llm_providers)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "oci_enabled", &self.oci_enabled)?;
        crate::models::codec::put_some(out, "oci_store_size", &self.oci_store_size)?;
        crate::models::codec::put_some(out, "opencode_anthropic", &self.opencode_anthropic)?;
        crate::models::codec::put_some(
            out,
            "openrouter_key_secret_id",
            &self.openrouter_key_secret_id,
        )?;
        crate::models::codec::put_some(out, "repo_provider", &self.repo_provider)?;
        crate::models::codec::put_some(out, "repo_ref", &self.repo_ref)?;
        out.put("repo_url", &self.repo_url)?;
        crate::models::codec::put_some(
            out,
            "restore_workspace_from",
            &self.restore_workspace_from,
        )?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "skill_registries", &self.skill_registries)?;
        crate::models::codec::put_some(out, "template_ref", &self.template_ref)?;
        crate::models::codec::put_some(out, "template_version", &self.template_version)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateDevWorkstationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateDevWorkstationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
