// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    skill_registry_ref_dto::SkillRegistryRefDto,
    workstation_repository_input::WorkstationRepositoryInput,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateDevWorkstationRequest {
    /// Repositories cloned alongside the primary one, each into its own directory
    /// under `/workspace`. Every entry must use the same `repo_provider` as the
    /// primary: one SCM credential covers the whole workstation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additional_repositories: Option<Vec<WorkstationRepositoryInput>>,

    /// Names of `EgressAllowlist` CRs (created via the harbor-scoped
    /// egress-allowlists API) this workstation may reach on top of
    /// `extra_fqdns`. Each must already exist in the harbor's workstation
    /// namespace.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allowlists: Option<Vec<String>>,

    /// Egress allow-list profile: `default` | `restricted` | `extended`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub egress_profile: Option<String>,

    /// Extra FQDNs this workstation may reach, on top of the profile.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub extra_fqdns: Option<Vec<String>>,

    pub harbor_id: uuid::Uuid,

    /// Provider-qualified opencode model id the agent defaults to, e.g.
    /// `<provider>/<model>`. When omitted,
    /// the workstation entrypoint's curated default for the provider applies.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub inference_model: Option<String>,

    /// Inference provider for the agent: `sapience` (in-cluster LLMaaS, default),
    /// `openrouter` (external), or `claude` (Claude Code as the workstation
    /// agent, Anthropic API). Omitted/empty falls back to `sapience`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub inference_provider: Option<String>,

    /// Managed external LLM providers the agent may reach (openrouter,
    /// anthropic, openai, gemini). Defaults to [openrouter] when omitted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub llm_providers: Option<Vec<String>>,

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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oci_enabled: Option<bool>,

    /// Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to
    /// "20Gi" when oci_enabled is true and size is unset. Only used when enabled.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oci_store_size: Option<String>,

    /// Id of a Passe Partout secret of type `plaintext` holding the external
    /// provider API key (`sk-or-...` for OpenRouter, `sk-ant-...` for Claude).
    /// Required when `inference_provider` is `openrouter`; optional for
    /// `claude` (without it the user signs in interactively in the TUI).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub openrouter_key_secret_id: Option<uuid::Uuid>,

    /// SCM provider: `github` (external, default), `gitlab` (external) or
    /// `forgejo` (in-cluster forge). `gitlab` covers gitlab.com and a
    /// self-managed instance alike; which one is decided by the instance URL on
    /// the `scm_secret_id` credential, not here.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repo_provider: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub repo_ref: Option<String>,

    pub repo_url: String,

    /// Id of a Passe Partout secret of type `scm_credential` holding the git token.
    /// Required for `github` and `gitlab`, where it also carries the instance URL
    /// that identifies a self-managed GitLab; omit for an in-cluster `forgejo`
    /// workstation — the operator mints a token from the owner's OIDC identity
    /// (ADR-0016 phase 2).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scm_secret_id: Option<uuid::Uuid>,

    /// Id of a Hyperfluid Service-Account to authenticate hfctl with inside the
    /// workstation pod. When set, the operator resolves the SA credentials and
    /// mounts them at /run/secrets/hfctl/sa.json. Optional.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_id: Option<uuid::Uuid>,

    /// Skill registries to attach (ADR-0039), by name + scope. Harbor-scoped
    /// entries must already exist in this harbor; platform ones are the stock
    /// registries the chart installs.
    ///
    /// Empty is the wire default. Attach-by-default (the wizard pre-checking the
    /// platform essentials registry and any `auto_attach` harbor registry) is
    /// console policy applied by the caller, never a default filled in here.
    /// Capped at `MAX_SKILL_REGISTRIES_PER_WORKSTATION`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub skill_registries: Option<Vec<SkillRegistryRefDto>>,

    /// CRD name of a [`WorkstationTemplate`] to resolve as the workstation's
    /// environment (ADR-0015). When set, the template is resolved at create time
    /// and the resulting base image + setup script are embedded in the CR spec.
    /// When absent, the workstation uses the platform default base, no extra setup.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub template_ref: Option<String>,

    /// Template version to pin. When set alongside `template_ref`, the resolve
    /// step checks that the template's version matches this value. When absent,
    /// the current version is used and recorded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub template_version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
            openrouter_key_secret_id: None,
            repo_provider: None,
            repo_ref: None,
            repo_url: repo_url.into(),
            scm_secret_id: None,
            service_account_id: None,
            skill_registries: None,
            template_ref: None,
            template_version: None,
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
        self.egress_profile = Some(egress_profile.into());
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
        self.inference_model = Some(inference_model.into());
        self
    }

    /// Sets `inference_provider`.
    #[must_use]
    pub fn inference_provider(mut self, inference_provider: impl Into<String>) -> Self {
        self.inference_provider = Some(inference_provider.into());
        self
    }

    /// Sets `llm_providers`.
    #[must_use]
    pub fn llm_providers(mut self, llm_providers: impl Into<Vec<String>>) -> Self {
        self.llm_providers = Some(llm_providers.into());
        self
    }

    /// Sets `oci_enabled`.
    #[must_use]
    pub fn oci_enabled(mut self, oci_enabled: impl Into<bool>) -> Self {
        self.oci_enabled = Some(oci_enabled.into());
        self
    }

    /// Sets `oci_store_size`.
    #[must_use]
    pub fn oci_store_size(mut self, oci_store_size: impl Into<String>) -> Self {
        self.oci_store_size = Some(oci_store_size.into());
        self
    }

    /// Sets `openrouter_key_secret_id`.
    #[must_use]
    pub fn openrouter_key_secret_id(
        mut self,
        openrouter_key_secret_id: impl Into<uuid::Uuid>,
    ) -> Self {
        self.openrouter_key_secret_id = Some(openrouter_key_secret_id.into());
        self
    }

    /// Sets `repo_provider`.
    #[must_use]
    pub fn repo_provider(mut self, repo_provider: impl Into<String>) -> Self {
        self.repo_provider = Some(repo_provider.into());
        self
    }

    /// Sets `repo_ref`.
    #[must_use]
    pub fn repo_ref(mut self, repo_ref: impl Into<String>) -> Self {
        self.repo_ref = Some(repo_ref.into());
        self
    }

    /// Sets `scm_secret_id`.
    #[must_use]
    pub fn scm_secret_id(mut self, scm_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.scm_secret_id = Some(scm_secret_id.into());
        self
    }

    /// Sets `service_account_id`.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(service_account_id.into());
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
        self.template_ref = Some(template_ref.into());
        self
    }

    /// Sets `template_version`.
    #[must_use]
    pub fn template_version(mut self, template_version: impl Into<String>) -> Self {
        self.template_version = Some(template_version.into());
        self
    }
}
