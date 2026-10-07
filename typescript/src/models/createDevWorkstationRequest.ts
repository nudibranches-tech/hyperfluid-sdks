// this file is @generated
import { extraProperties } from "../json.js";
import {
  type SkillRegistryRefDto,
  SkillRegistryRefDtoSerializer,
} from "./skillRegistryRefDto.js";
import {
  type WorkstationRepositoryInput,
  WorkstationRepositoryInputSerializer,
} from "./workstationRepositoryInput.js";

export interface CreateDevWorkstationRequest {
  /**
   * Repositories cloned alongside the primary one, each into its own directory
   * under `/workspace`. Every entry must use the same `repo_provider` as the
   * primary: one SCM credential covers the whole workstation.
   */
  additionalRepositories?: WorkstationRepositoryInput[] | undefined;
  /**
   * Names of `EgressAllowlist` CRs (created via the harbor-scoped
   * egress-allowlists API) this workstation may reach on top of
   * `extra_fqdns`. Each must already exist in the harbor's workstation
   * namespace.
   */
  allowlists?: string[] | undefined;
  /** Egress allow-list profile: `default` | `restricted` | `extended`. */
  egressProfile?: string | null | undefined;
  /** Extra FQDNs this workstation may reach, on top of the profile. */
  extraFqdns?: string[] | undefined;
  harborId: string;
  /**
   * Provider-qualified opencode model id the agent defaults to, e.g.
   * `deepseek/deepseek-chat` or `anthropic/claude-3.5-sonnet`. When omitted,
   * the workstation entrypoint's curated default for the provider applies.
   */
  inferenceModel?: string | null | undefined;
  /**
   * Inference provider for the agent: `sapience` (in-cluster LLMaaS, default),
   * `openrouter` (external), or `claude` (Claude Code as the workstation
   * agent, Anthropic API). Omitted/empty falls back to `sapience`.
   */
  inferenceProvider?: string | null | undefined;
  /**
   * Managed external LLM providers the agent may reach (openrouter,
   * anthropic, openai, gemini). Defaults to [openrouter] when omitted.
   */
  llmProviders?: string[] | null | undefined;
  name: string;
  /**
   * OCI container runtime (Docker engine sidecar + Block-mode PVC store per
   * ADR-0019, amended; requires the Kata runtime class). When enabled, the
   * operator provisions a privileged dockerd sidecar whose privilege is
   * confined to the workstation microVM.
   *
   * Omitted takes the platform default, which is ON wherever workstations run
   * under Kata (ADR-0019 amendment 2) — pass `false` to opt this workstation
   * out. A template that declares it needs the runtime turns containers on
   * regardless, since its image and setup script assume an engine.
   */
  ociEnabled?: boolean | null | undefined;
  /**
   * Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to
   * "20Gi" when oci_enabled is true and size is unset. Only used when enabled.
   */
  ociStoreSize?: string | null | undefined;
  /**
   * Id of a Passe Partout secret of type `plaintext` holding the external
   * provider API key (`sk-or-...` for OpenRouter, `sk-ant-...` for Claude).
   * Required when `inference_provider` is `openrouter`; optional for
   * `claude` (without it the user signs in interactively in the TUI).
   */
  openrouterKeySecretId?: string | null | undefined;
  /**
   * SCM provider: `github` (external, default), `gitlab` (external) or
   * `forgejo` (in-cluster forge). `gitlab` covers gitlab.com and a
   * self-managed instance alike; which one is decided by the instance URL on
   * the `scm_secret_id` credential, not here.
   */
  repoProvider?: string | null | undefined;
  repoRef?: string | null | undefined;
  repoUrl: string;
  /**
   * Id of a Passe Partout secret of type `scm_credential` holding the git token.
   * Required for `github` and `gitlab`, where it also carries the instance URL
   * that identifies a self-managed GitLab; omit for an in-cluster `forgejo`
   * workstation — the operator mints a token from the owner's OIDC identity
   * (ADR-0016 phase 2).
   */
  scmSecretId?: string | null | undefined;
  /**
   * Id of a Hyperfluid Service-Account to authenticate hfctl with inside the
   * workstation pod. When set, the operator resolves the SA credentials and
   * mounts them at /run/secrets/hfctl/sa.json. Optional.
   */
  serviceAccountId?: string | null | undefined;
  /**
   * Skill registries to attach (ADR-0039), by name + scope. Harbor-scoped
   * entries must already exist in this harbor; platform ones are the stock
   * registries the chart installs.
   *
   * Empty is the wire default. Attach-by-default (the wizard pre-checking the
   * platform essentials registry and any `auto_attach` harbor registry) is
   * console policy applied by the caller, never a default filled in here.
   * Capped at `MAX_SKILL_REGISTRIES_PER_WORKSTATION`.
   */
  skillRegistries?: SkillRegistryRefDto[] | undefined;
  /**
   * CRD name of a [`WorkstationTemplate`] to resolve as the workstation's
   * environment (ADR-0015). When set, the template is resolved at create time
   * and the resulting base image + setup script are embedded in the CR spec.
   * When absent, the workstation uses the platform default base, no extra setup.
   */
  templateRef?: string | null | undefined;
  /**
   * Template version to pin. When set alongside `template_ref`, the resolve
   * step checks that the template's version matches this value. When absent,
   * the current version is used and recorded.
   */
  templateVersion?: string | null | undefined;
}

/** Converts `CreateDevWorkstationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDevWorkstationRequestSerializer = {
  parse(json: any): CreateDevWorkstationRequest {
    return {
      ...extraProperties(json, [
        "additional_repositories",
        "allowlists",
        "egress_profile",
        "extra_fqdns",
        "harbor_id",
        "inference_model",
        "inference_provider",
        "llm_providers",
        "name",
        "oci_enabled",
        "oci_store_size",
        "openrouter_key_secret_id",
        "repo_provider",
        "repo_ref",
        "repo_url",
        "scm_secret_id",
        "service_account_id",
        "skill_registries",
        "template_ref",
        "template_version",
      ]),
      additionalRepositories:
        json["additional_repositories"] != null
          ? json["additional_repositories"].map((item: any) =>
              WorkstationRepositoryInputSerializer.parse(item)
            )
          : undefined,
      allowlists: json["allowlists"],
      egressProfile: json["egress_profile"],
      extraFqdns: json["extra_fqdns"],
      harborId: json["harbor_id"],
      inferenceModel: json["inference_model"],
      inferenceProvider: json["inference_provider"],
      llmProviders: json["llm_providers"],
      name: json["name"],
      ociEnabled: json["oci_enabled"],
      ociStoreSize: json["oci_store_size"],
      openrouterKeySecretId: json["openrouter_key_secret_id"],
      repoProvider: json["repo_provider"],
      repoRef: json["repo_ref"],
      repoUrl: json["repo_url"],
      scmSecretId: json["scm_secret_id"],
      serviceAccountId: json["service_account_id"],
      skillRegistries:
        json["skill_registries"] != null
          ? json["skill_registries"].map((item: any) =>
              SkillRegistryRefDtoSerializer.parse(item)
            )
          : undefined,
      templateRef: json["template_ref"],
      templateVersion: json["template_version"],
    };
  },

  serialize(value: CreateDevWorkstationRequest): any {
    return {
      ...extraProperties(value, [
        "additionalRepositories",
        "allowlists",
        "egressProfile",
        "extraFqdns",
        "harborId",
        "inferenceModel",
        "inferenceProvider",
        "llmProviders",
        "name",
        "ociEnabled",
        "ociStoreSize",
        "openrouterKeySecretId",
        "repoProvider",
        "repoRef",
        "repoUrl",
        "scmSecretId",
        "serviceAccountId",
        "skillRegistries",
        "templateRef",
        "templateVersion",
      ]),
      additional_repositories:
        value.additionalRepositories != null
          ? value.additionalRepositories.map((item: any) =>
              WorkstationRepositoryInputSerializer.serialize(item)
            )
          : undefined,
      allowlists: value.allowlists,
      egress_profile: value.egressProfile,
      extra_fqdns: value.extraFqdns,
      harbor_id: value.harborId,
      inference_model: value.inferenceModel,
      inference_provider: value.inferenceProvider,
      llm_providers: value.llmProviders,
      name: value.name,
      oci_enabled: value.ociEnabled,
      oci_store_size: value.ociStoreSize,
      openrouter_key_secret_id: value.openrouterKeySecretId,
      repo_provider: value.repoProvider,
      repo_ref: value.repoRef,
      repo_url: value.repoUrl,
      scm_secret_id: value.scmSecretId,
      service_account_id: value.serviceAccountId,
      skill_registries:
        value.skillRegistries != null
          ? value.skillRegistries.map((item: any) =>
              SkillRegistryRefDtoSerializer.serialize(item)
            )
          : undefined,
      template_ref: value.templateRef,
      template_version: value.templateVersion,
    };
  },
};
