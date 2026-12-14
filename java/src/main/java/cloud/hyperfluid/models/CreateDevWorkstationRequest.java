// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateDevWorkstationRequest {
    @JsonProperty("additional_repositories")
    private List<WorkstationRepositoryInput> additionalRepositories;

    @JsonProperty("allowlists")
    private List<String> allowlists;

    @JsonProperty("egress_profile")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> egressProfile = JsonField.missing();

    @JsonProperty("extra_fqdns")
    private List<String> extraFqdns;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("inference_model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> inferenceModel = JsonField.missing();

    @JsonProperty("inference_provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> inferenceProvider = JsonField.missing();

    @JsonProperty("llm_providers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> llmProviders = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("oci_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> ociEnabled = JsonField.missing();

    @JsonProperty("oci_store_size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ociStoreSize = JsonField.missing();

    @JsonProperty("opencode_anthropic")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> opencodeAnthropic = JsonField.missing();

    @JsonProperty("openrouter_key_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> openrouterKeySecretId = JsonField.missing();

    @JsonProperty("repo_provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repoProvider = JsonField.missing();

    @JsonProperty("repo_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repoRef = JsonField.missing();

    @JsonProperty("repo_url")
    private String repoUrl;

    @JsonProperty("restore_workspace_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> restoreWorkspaceFrom = JsonField.missing();

    @JsonProperty("scm_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scmSecretId = JsonField.missing();

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("skill_registries")
    private List<SkillRegistryRefDto> skillRegistries;

    @JsonProperty("template_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> templateRef = JsonField.missing();

    @JsonProperty("template_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> templateVersion = JsonField.missing();

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateDevWorkstationRequest() {}

    private CreateDevWorkstationRequest(Builder builder) {
        this.additionalRepositories = Utils.copyList(builder.additionalRepositories);
        this.allowlists = Utils.copyList(builder.allowlists);
        this.egressProfile = builder.egressProfile;
        this.extraFqdns = Utils.copyList(builder.extraFqdns);
        this.harborId = builder.harborId;
        this.inferenceModel = builder.inferenceModel;
        this.inferenceProvider = builder.inferenceProvider;
        this.llmProviders = builder.llmProviders.map(Utils::copyList);
        this.name = builder.name;
        this.ociEnabled = builder.ociEnabled;
        this.ociStoreSize = builder.ociStoreSize;
        this.opencodeAnthropic = builder.opencodeAnthropic;
        this.openrouterKeySecretId = builder.openrouterKeySecretId;
        this.repoProvider = builder.repoProvider;
        this.repoRef = builder.repoRef;
        this.repoUrl = builder.repoUrl;
        this.restoreWorkspaceFrom = builder.restoreWorkspaceFrom;
        this.scmSecretId = builder.scmSecretId;
        this.serviceAccountId = builder.serviceAccountId;
        this.skillRegistries = Utils.copyList(builder.skillRegistries);
        this.templateRef = builder.templateRef;
        this.templateVersion = builder.templateVersion;
        this.volumeBackup = builder.volumeBackup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateDevWorkstationRequest}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.additionalRepositories = Utils.mutableList(additionalRepositories);
        builder.allowlists = Utils.mutableList(allowlists);
        builder.egressProfile = egressProfile;
        builder.extraFqdns = Utils.mutableList(extraFqdns);
        builder.harborId = harborId;
        builder.inferenceModel = inferenceModel;
        builder.inferenceProvider = inferenceProvider;
        builder.llmProviders = llmProviders.map(Utils::mutableList);
        builder.name = name;
        builder.ociEnabled = ociEnabled;
        builder.ociStoreSize = ociStoreSize;
        builder.opencodeAnthropic = opencodeAnthropic;
        builder.openrouterKeySecretId = openrouterKeySecretId;
        builder.repoProvider = repoProvider;
        builder.repoRef = repoRef;
        builder.repoUrl = repoUrl;
        builder.restoreWorkspaceFrom = restoreWorkspaceFrom;
        builder.scmSecretId = scmSecretId;
        builder.serviceAccountId = serviceAccountId;
        builder.skillRegistries = Utils.mutableList(skillRegistries);
        builder.templateRef = templateRef;
        builder.templateVersion = templateVersion;
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Repositories cloned alongside the primary one, each into its own directory under <code>
     * /workspace</code>. Every entry must use the same <code>repo_provider</code> as the primary:
     * one SCM credential covers the whole workstation.
     *
     * @return the value, empty when unset
     */
    public Optional<List<WorkstationRepositoryInput>> additionalRepositories() {
        return Optional.ofNullable(additionalRepositories);
    }

    /**
     * Names of <code>EgressAllowlist</code> CRs (created via the harbor-scoped egress-allowlists
     * API) this workstation may reach on top of <code>extra_fqdns</code>. Each must already exist
     * in the harbor's workstation namespace.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowlists() {
        return Optional.ofNullable(allowlists);
    }

    /**
     * Egress allow-list profile: <code>default</code> | <code>restricted</code> | <code>extended
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> egressProfile() {
        return egressProfile.asOptional();
    }

    /**
     * Extra FQDNs this workstation may reach, on top of the profile.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> extraFqdns() {
        return Optional.ofNullable(extraFqdns);
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * Provider-qualified opencode model id the agent defaults to, e.g. <code>
     * &lt;provider&gt;/&lt;model&gt;</code>. When omitted, the workstation entrypoint's curated
     * default for the provider applies.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> inferenceModel() {
        return inferenceModel.asOptional();
    }

    /**
     * Inference provider for the agent: <code>sapience</code> (in-cluster LLMaaS, default), <code>
     * openrouter</code> (external), or <code>claude</code> (Claude Code as the workstation agent,
     * Anthropic API). Omitted/empty falls back to <code>sapience</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> inferenceProvider() {
        return inferenceProvider.asOptional();
    }

    /**
     * Managed external LLM providers the agent may reach (openrouter, anthropic, openai, gemini).
     * Defaults to [openrouter] when omitted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> llmProviders() {
        return llmProviders.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * OCI container runtime (Docker engine sidecar + Block-mode PVC store per ADR-0019, amended;
     * requires the Kata runtime class). When enabled, the operator provisions a privileged dockerd
     * sidecar whose privilege is confined to the workstation microVM.
     *
     * <p>Omitted takes the platform default, which is ON wherever workstations run under Kata
     * (ADR-0019 amendment 2) — pass <code>false</code> to opt this workstation out. A template that
     * declares it needs the runtime turns containers on regardless, since its image and setup
     * script assume an engine.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> ociEnabled() {
        return ociEnabled.asOptional();
    }

    /**
     * Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to "20Gi" when
     * oci_enabled is true and size is unset. Only used when enabled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ociStoreSize() {
        return ociStoreSize.asOptional();
    }

    /**
     * With <code>inference_provider: claude</code> and a key: the workstation's opencode (the agent
     * chat) also answers, through opencode's native <code>anthropic</code> provider, on that key;
     * <code>inference_model</code> is then an Anthropic model id. Refused with any other provider
     * or without a key. Omitted is off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> opencodeAnthropic() {
        return opencodeAnthropic.asOptional();
    }

    /**
     * Id of a Passe Partout secret of type <code>plaintext</code> holding the external provider API
     * key (<code>sk-or-...</code> for OpenRouter, <code>sk-ant-...</code> for Claude). Required
     * when <code>inference_provider</code> is <code>openrouter</code>; optional for <code>claude
     * </code> (without it the user signs in interactively in the TUI).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> openrouterKeySecretId() {
        return openrouterKeySecretId.asOptional();
    }

    /**
     * SCM provider: <code>github</code> (external, default), <code>gitlab</code> (external) or
     * <code>forgejo</code> (in-cluster forge). <code>gitlab</code> covers gitlab.com and a
     * self-managed instance alike; which one is decided by the instance URL on the <code>
     * scm_secret_id</code> credential, not here.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repoProvider() {
        return repoProvider.asOptional();
    }

    /**
     * The {@code repo_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repoRef() {
        return repoRef.asOptional();
    }

    /**
     * The {@code repo_url} property.
     *
     * @return the value, never null
     */
    public String repoUrl() {
        return Utils.required(repoUrl, "repo_url");
    }

    /**
     * A restore point (<code>GET /volume-backups</code>) of a workspace to start the new
     * workstation's <code>/workspace</code> volume from (ADR-0063 D9). The restore is started
     * before the workstation and holds the volume until it is done. The caller must own the point,
     * or hold <code>volume_backup:manage_workspaces</code> (audited), and hold <code>
     * volume_backup:restore</code>. <code>409</code> when the point is not complete.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> restoreWorkspaceFrom() {
        return restoreWorkspaceFrom.asOptional();
    }

    /**
     * Id of a Passe Partout secret of type <code>scm_credential</code> holding the git token.
     * Required for <code>github</code> and <code>gitlab</code>, where it also carries the instance
     * URL that identifies a self-managed GitLab; omit for an in-cluster <code>forgejo</code>
     * workstation — the operator mints a token from the owner's OIDC identity (ADR-0016 phase 2).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
    }

    /**
     * Id of a Hyperfluid Service-Account to authenticate hfctl with inside the workstation pod.
     * When set, the operator resolves the SA credentials and mounts them at
     * /run/secrets/hfctl/sa.json. Optional.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * Skill registries to attach (ADR-0039), by name + scope. Harbor-scoped entries must already
     * exist in this harbor; platform ones are the stock registries the chart installs.
     *
     * <p>Empty is the wire default. Attach-by-default (the wizard pre-checking the platform
     * essentials registry and any <code>auto_attach</code> harbor registry) is console policy
     * applied by the caller, never a default filled in here. Capped at <code>
     * MAX_SKILL_REGISTRIES_PER_WORKSTATION</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<SkillRegistryRefDto>> skillRegistries() {
        return Optional.ofNullable(skillRegistries);
    }

    /**
     * CRD name of a [<code>WorkstationTemplate</code>] to resolve as the workstation's environment
     * (ADR-0015). When set, the template is resolved at create time and the resulting base image +
     * setup script are embedded in the CR spec. When absent, the workstation uses the platform
     * default base, no extra setup.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> templateRef() {
        return templateRef.asOptional();
    }

    /**
     * Template version to pin. When set alongside <code>template_ref</code>, the resolve step
     * checks that the template's version matches this value. When absent, the current version is
     * used and recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> templateVersion() {
        return templateVersion.asOptional();
    }

    /**
     * The {@code volume_backup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupInput> volumeBackup() {
        return volumeBackup.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreateDevWorkstationRequest that = (CreateDevWorkstationRequest) o;
        return Objects.equals(additionalRepositories, that.additionalRepositories)
                && Objects.equals(allowlists, that.allowlists)
                && Objects.equals(egressProfile, that.egressProfile)
                && Objects.equals(extraFqdns, that.extraFqdns)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(inferenceModel, that.inferenceModel)
                && Objects.equals(inferenceProvider, that.inferenceProvider)
                && Objects.equals(llmProviders, that.llmProviders)
                && Objects.equals(name, that.name)
                && Objects.equals(ociEnabled, that.ociEnabled)
                && Objects.equals(ociStoreSize, that.ociStoreSize)
                && Objects.equals(opencodeAnthropic, that.opencodeAnthropic)
                && Objects.equals(openrouterKeySecretId, that.openrouterKeySecretId)
                && Objects.equals(repoProvider, that.repoProvider)
                && Objects.equals(repoRef, that.repoRef)
                && Objects.equals(repoUrl, that.repoUrl)
                && Objects.equals(restoreWorkspaceFrom, that.restoreWorkspaceFrom)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(skillRegistries, that.skillRegistries)
                && Objects.equals(templateRef, that.templateRef)
                && Objects.equals(templateVersion, that.templateVersion)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                additionalRepositories,
                allowlists,
                egressProfile,
                extraFqdns,
                harborId,
                inferenceModel,
                inferenceProvider,
                llmProviders,
                name,
                ociEnabled,
                ociStoreSize,
                opencodeAnthropic,
                openrouterKeySecretId,
                repoProvider,
                repoRef,
                repoUrl,
                restoreWorkspaceFrom,
                scmSecretId,
                serviceAccountId,
                skillRegistries,
                templateRef,
                templateVersion,
                volumeBackup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateDevWorkstationRequest{"
                + "additionalRepositories="
                + additionalRepositories
                + ", allowlists="
                + allowlists
                + ", egressProfile="
                + egressProfile
                + ", extraFqdns="
                + extraFqdns
                + ", harborId="
                + harborId
                + ", inferenceModel="
                + inferenceModel
                + ", inferenceProvider="
                + inferenceProvider
                + ", llmProviders="
                + llmProviders
                + ", name="
                + name
                + ", ociEnabled="
                + ociEnabled
                + ", ociStoreSize="
                + ociStoreSize
                + ", opencodeAnthropic="
                + opencodeAnthropic
                + ", openrouterKeySecretId="
                + openrouterKeySecretId
                + ", repoProvider="
                + repoProvider
                + ", repoRef="
                + repoRef
                + ", repoUrl="
                + repoUrl
                + ", restoreWorkspaceFrom="
                + restoreWorkspaceFrom
                + ", scmSecretId="
                + scmSecretId
                + ", serviceAccountId="
                + serviceAccountId
                + ", skillRegistries="
                + skillRegistries
                + ", templateRef="
                + templateRef
                + ", templateVersion="
                + templateVersion
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateDevWorkstationRequest}. */
    public static final class Builder {
        private List<WorkstationRepositoryInput> additionalRepositories;
        private List<String> allowlists;
        private JsonField<String> egressProfile = JsonField.missing();
        private List<String> extraFqdns;
        private UUID harborId;
        private JsonField<String> inferenceModel = JsonField.missing();
        private JsonField<String> inferenceProvider = JsonField.missing();
        private JsonField<List<String>> llmProviders = JsonField.missing();
        private String name;
        private JsonField<Boolean> ociEnabled = JsonField.missing();
        private JsonField<String> ociStoreSize = JsonField.missing();
        private JsonField<Boolean> opencodeAnthropic = JsonField.missing();
        private JsonField<UUID> openrouterKeySecretId = JsonField.missing();
        private JsonField<String> repoProvider = JsonField.missing();
        private JsonField<String> repoRef = JsonField.missing();
        private String repoUrl;
        private JsonField<String> restoreWorkspaceFrom = JsonField.missing();
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private List<SkillRegistryRefDto> skillRegistries;
        private JsonField<String> templateRef = JsonField.missing();
        private JsonField<String> templateVersion = JsonField.missing();
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Repositories cloned alongside the primary one, each into its own directory under <code>
         * /workspace</code>. Every entry must use the same <code>repo_provider</code> as the
         * primary: one SCM credential covers the whole workstation.
         *
         * @param additionalRepositories the value
         * @return this builder
         */
        public Builder additionalRepositories(
                List<WorkstationRepositoryInput> additionalRepositories) {
            this.additionalRepositories = Utils.mutableList(additionalRepositories);
            return this;
        }

        /**
         * Adds an item to {@code additional_repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAdditionalRepositoriesItem(WorkstationRepositoryInput item) {
            if (this.additionalRepositories == null) {
                this.additionalRepositories = new ArrayList<>();
            }
            this.additionalRepositories.add(item);
            return this;
        }

        /**
         * Names of <code>EgressAllowlist</code> CRs (created via the harbor-scoped
         * egress-allowlists API) this workstation may reach on top of <code>extra_fqdns</code>.
         * Each must already exist in the harbor's workstation namespace.
         *
         * @param allowlists the value
         * @return this builder
         */
        public Builder allowlists(List<String> allowlists) {
            this.allowlists = Utils.mutableList(allowlists);
            return this;
        }

        /**
         * Adds an item to {@code allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowlistsItem(String item) {
            if (this.allowlists == null) {
                this.allowlists = new ArrayList<>();
            }
            this.allowlists.add(item);
            return this;
        }

        /**
         * Egress allow-list profile: <code>default</code> | <code>restricted</code> | <code>
         * extended</code>.
         *
         * @param egressProfile the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressProfile(String egressProfile) {
            this.egressProfile = JsonField.ofNullable(egressProfile);
            return this;
        }

        /**
         * Extra FQDNs this workstation may reach, on top of the profile.
         *
         * @param extraFqdns the value
         * @return this builder
         */
        public Builder extraFqdns(List<String> extraFqdns) {
            this.extraFqdns = Utils.mutableList(extraFqdns);
            return this;
        }

        /**
         * Adds an item to {@code extra_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraFqdnsItem(String item) {
            if (this.extraFqdns == null) {
                this.extraFqdns = new ArrayList<>();
            }
            this.extraFqdns.add(item);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Provider-qualified opencode model id the agent defaults to, e.g. <code>
         * &lt;provider&gt;/&lt;model&gt;</code>. When omitted, the workstation entrypoint's curated
         * default for the provider applies.
         *
         * @param inferenceModel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceModel(String inferenceModel) {
            this.inferenceModel = JsonField.ofNullable(inferenceModel);
            return this;
        }

        /**
         * Inference provider for the agent: <code>sapience</code> (in-cluster LLMaaS, default),
         * <code>openrouter</code> (external), or <code>claude</code> (Claude Code as the
         * workstation agent, Anthropic API). Omitted/empty falls back to <code>sapience</code>.
         *
         * @param inferenceProvider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceProvider(String inferenceProvider) {
            this.inferenceProvider = JsonField.ofNullable(inferenceProvider);
            return this;
        }

        /**
         * Managed external LLM providers the agent may reach (openrouter, anthropic, openai,
         * gemini). Defaults to [openrouter] when omitted.
         *
         * @param llmProviders the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder llmProviders(List<String> llmProviders) {
            this.llmProviders = JsonField.ofNullable(Utils.mutableList(llmProviders));
            return this;
        }

        /**
         * Adds an item to {@code llm_providers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLlmProvidersItem(String item) {
            List<String> items = this.llmProviders.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.llmProviders = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * OCI container runtime (Docker engine sidecar + Block-mode PVC store per ADR-0019,
         * amended; requires the Kata runtime class). When enabled, the operator provisions a
         * privileged dockerd sidecar whose privilege is confined to the workstation microVM.
         *
         * <p>Omitted takes the platform default, which is ON wherever workstations run under Kata
         * (ADR-0019 amendment 2) — pass <code>false</code> to opt this workstation out. A template
         * that declares it needs the runtime turns containers on regardless, since its image and
         * setup script assume an engine.
         *
         * @param ociEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ociEnabled(Boolean ociEnabled) {
            this.ociEnabled = JsonField.ofNullable(ociEnabled);
            return this;
        }

        /**
         * Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to "20Gi" when
         * oci_enabled is true and size is unset. Only used when enabled.
         *
         * @param ociStoreSize the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ociStoreSize(String ociStoreSize) {
            this.ociStoreSize = JsonField.ofNullable(ociStoreSize);
            return this;
        }

        /**
         * With <code>inference_provider: claude</code> and a key: the workstation's opencode (the
         * agent chat) also answers, through opencode's native <code>anthropic</code> provider, on
         * that key; <code>inference_model</code> is then an Anthropic model id. Refused with any
         * other provider or without a key. Omitted is off.
         *
         * @param opencodeAnthropic the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder opencodeAnthropic(Boolean opencodeAnthropic) {
            this.opencodeAnthropic = JsonField.ofNullable(opencodeAnthropic);
            return this;
        }

        /**
         * Id of a Passe Partout secret of type <code>plaintext</code> holding the external provider
         * API key (<code>sk-or-...</code> for OpenRouter, <code>sk-ant-...</code> for Claude).
         * Required when <code>inference_provider</code> is <code>openrouter</code>; optional for
         * <code>claude</code> (without it the user signs in interactively in the TUI).
         *
         * @param openrouterKeySecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder openrouterKeySecretId(UUID openrouterKeySecretId) {
            this.openrouterKeySecretId = JsonField.ofNullable(openrouterKeySecretId);
            return this;
        }

        /**
         * SCM provider: <code>github</code> (external, default), <code>gitlab</code> (external) or
         * <code>forgejo</code> (in-cluster forge). <code>gitlab</code> covers gitlab.com and a
         * self-managed instance alike; which one is decided by the instance URL on the <code>
         * scm_secret_id</code> credential, not here.
         *
         * @param repoProvider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repoProvider(String repoProvider) {
            this.repoProvider = JsonField.ofNullable(repoProvider);
            return this;
        }

        /**
         * The {@code repo_ref} property.
         *
         * @param repoRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repoRef(String repoRef) {
            this.repoRef = JsonField.ofNullable(repoRef);
            return this;
        }

        /**
         * The {@code repo_url} property.
         *
         * @param repoUrl the value
         * @return this builder
         */
        public Builder repoUrl(String repoUrl) {
            this.repoUrl = repoUrl;
            return this;
        }

        /**
         * A restore point (<code>GET /volume-backups</code>) of a workspace to start the new
         * workstation's <code>/workspace</code> volume from (ADR-0063 D9). The restore is started
         * before the workstation and holds the volume until it is done. The caller must own the
         * point, or hold <code>volume_backup:manage_workspaces</code> (audited), and hold <code>
         * volume_backup:restore</code>. <code>409</code> when the point is not complete.
         *
         * @param restoreWorkspaceFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restoreWorkspaceFrom(String restoreWorkspaceFrom) {
            this.restoreWorkspaceFrom = JsonField.ofNullable(restoreWorkspaceFrom);
            return this;
        }

        /**
         * Id of a Passe Partout secret of type <code>scm_credential</code> holding the git token.
         * Required for <code>github</code> and <code>gitlab</code>, where it also carries the
         * instance URL that identifies a self-managed GitLab; omit for an in-cluster <code>forgejo
         * </code> workstation — the operator mints a token from the owner's OIDC identity (ADR-0016
         * phase 2).
         *
         * @param scmSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmSecretId(UUID scmSecretId) {
            this.scmSecretId = JsonField.ofNullable(scmSecretId);
            return this;
        }

        /**
         * Id of a Hyperfluid Service-Account to authenticate hfctl with inside the workstation pod.
         * When set, the operator resolves the SA credentials and mounts them at
         * /run/secrets/hfctl/sa.json. Optional.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * Skill registries to attach (ADR-0039), by name + scope. Harbor-scoped entries must
         * already exist in this harbor; platform ones are the stock registries the chart installs.
         *
         * <p>Empty is the wire default. Attach-by-default (the wizard pre-checking the platform
         * essentials registry and any <code>auto_attach</code> harbor registry) is console policy
         * applied by the caller, never a default filled in here. Capped at <code>
         * MAX_SKILL_REGISTRIES_PER_WORKSTATION</code>.
         *
         * @param skillRegistries the value
         * @return this builder
         */
        public Builder skillRegistries(List<SkillRegistryRefDto> skillRegistries) {
            this.skillRegistries = Utils.mutableList(skillRegistries);
            return this;
        }

        /**
         * Adds an item to {@code skill_registries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkillRegistriesItem(SkillRegistryRefDto item) {
            if (this.skillRegistries == null) {
                this.skillRegistries = new ArrayList<>();
            }
            this.skillRegistries.add(item);
            return this;
        }

        /**
         * CRD name of a [<code>WorkstationTemplate</code>] to resolve as the workstation's
         * environment (ADR-0015). When set, the template is resolved at create time and the
         * resulting base image + setup script are embedded in the CR spec. When absent, the
         * workstation uses the platform default base, no extra setup.
         *
         * @param templateRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder templateRef(String templateRef) {
            this.templateRef = JsonField.ofNullable(templateRef);
            return this;
        }

        /**
         * Template version to pin. When set alongside <code>template_ref</code>, the resolve step
         * checks that the template's version matches this value. When absent, the current version
         * is used and recorded.
         *
         * @param templateVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder templateVersion(String templateVersion) {
            this.templateVersion = JsonField.ofNullable(templateVersion);
            return this;
        }

        /**
         * The {@code volume_backup} property.
         *
         * @param volumeBackup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackup(VolumeBackupInput volumeBackup) {
            this.volumeBackup = JsonField.ofNullable(volumeBackup);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code CreateDevWorkstationRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateDevWorkstationRequest build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(repoUrl, "repo_url");
            return new CreateDevWorkstationRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateDevWorkstationRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateDevWorkstationRequest fromJson(String json) {
        return Utils.parse(json, CreateDevWorkstationRequest.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
