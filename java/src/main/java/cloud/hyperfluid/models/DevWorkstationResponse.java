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

import java.time.OffsetDateTime;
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
public final class DevWorkstationResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("inference_provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> inferenceProvider = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("owner_user_id")
    private String ownerUserId;

    @JsonProperty("preview_ports")
    private List<Integer> previewPorts;

    @JsonProperty("repo_ref")
    private String repoRef;

    @JsonProperty("repo_url")
    private String repoUrl;

    @JsonProperty("repositories")
    private List<WorkstationRepositoryResponse> repositories;

    @JsonProperty("scm_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scmSecretId = JsonField.missing();

    @JsonProperty("status")
    private DevWorkstationStatusResponse status;

    @JsonProperty("volume_backup_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> volumeBackupEnabled = JsonField.missing();

    @JsonProperty("volume_backup_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackupTarget = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DevWorkstationResponse() {}

    private DevWorkstationResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.inferenceProvider = builder.inferenceProvider;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.ownerUserId = builder.ownerUserId;
        this.previewPorts = Utils.copyList(builder.previewPorts);
        this.repoRef = builder.repoRef;
        this.repoUrl = builder.repoUrl;
        this.repositories = Utils.copyList(builder.repositories);
        this.scmSecretId = builder.scmSecretId;
        this.status = builder.status;
        this.volumeBackupEnabled = builder.volumeBackupEnabled;
        this.volumeBackupTarget = builder.volumeBackupTarget;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DevWorkstationResponse}.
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
        builder.createdAt = createdAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.inferenceProvider = inferenceProvider;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.ownerUserId = ownerUserId;
        builder.previewPorts = Utils.mutableList(previewPorts);
        builder.repoRef = repoRef;
        builder.repoUrl = repoUrl;
        builder.repositories = Utils.mutableList(repositories);
        builder.scmSecretId = scmSecretId;
        builder.status = status;
        builder.volumeBackupEnabled = volumeBackupEnabled;
        builder.volumeBackupTarget = volumeBackupTarget;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Inference provider from the live CR (<code>sapience</code> | <code>openrouter</code> | <code>
     * claude</code>). Populated on the detail GET only (the CR read is per-resource); <code>null
     * </code> in list responses. Drives provider-dependent UI such as the Agents tab surface
     * (opencode chat vs Claude Code terminals).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> inferenceProvider() {
        return inferenceProvider.asOptional();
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code owner_user_id} property.
     *
     * @return the value, never null
     */
    public String ownerUserId() {
        return Utils.required(ownerUserId, "owner_user_id");
    }

    /**
     * Dev-server ports this workstation *declares* for preview (<code>spec.preview.ports</code>;
     * empty by default — nothing is declared unless a template pins it). It is the picker's
     * fallback while the live call is in flight, not the allowed set: the live set — declared plus
     * whatever is actually listening — comes from <code>GET /api/dev/workstations/{id}/ports</code>
     * .
     *
     * @return the value, never null
     */
    public List<Integer> previewPorts() {
        return Utils.required(previewPorts, "preview_ports");
    }

    /**
     * The {@code repo_ref} property.
     *
     * @return the value, never null
     */
    public String repoRef() {
        return Utils.required(repoRef, "repo_ref");
    }

    /**
     * Primary repository. Kept as a flat field for existing clients; it is always <code>
     * repositories[0]</code>.
     *
     * @return the value, never null
     */
    public String repoUrl() {
        return Utils.required(repoUrl, "repo_url");
    }

    /**
     * Every repository the workstation clones, primary first.
     *
     * @return the value, never null
     */
    public List<WorkstationRepositoryResponse> repositories() {
        return Utils.required(repositories, "repositories");
    }

    /**
     * Secret reference used to browse repositories with the workstation's SCM credential. The
     * credential value is never exposed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public DevWorkstationStatusResponse status() {
        return Utils.required(status, "status");
    }

    /**
     * Whether the workspace is backed up (ADR-0063 D2), from the live CR. Populated on the detail
     * GET and the PATCH only; <code>null</code> in list responses.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> volumeBackupEnabled() {
        return volumeBackupEnabled.asOptional();
    }

    /**
     * The backup target (its name) the workspace points go to, <code>null</code> for the platform's
     * placement. Populated like <code>volume_backup_enabled</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackupTarget() {
        return volumeBackupTarget.asOptional();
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
        DevWorkstationResponse that = (DevWorkstationResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(inferenceProvider, that.inferenceProvider)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ownerUserId, that.ownerUserId)
                && Objects.equals(previewPorts, that.previewPorts)
                && Objects.equals(repoRef, that.repoRef)
                && Objects.equals(repoUrl, that.repoUrl)
                && Objects.equals(repositories, that.repositories)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(status, that.status)
                && Objects.equals(volumeBackupEnabled, that.volumeBackupEnabled)
                && Objects.equals(volumeBackupTarget, that.volumeBackupTarget)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                harborId,
                id,
                inferenceProvider,
                name,
                organizationId,
                ownerUserId,
                previewPorts,
                repoRef,
                repoUrl,
                repositories,
                scmSecretId,
                status,
                volumeBackupEnabled,
                volumeBackupTarget,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DevWorkstationResponse{"
                + "createdAt="
                + createdAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", inferenceProvider="
                + inferenceProvider
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", ownerUserId="
                + ownerUserId
                + ", previewPorts="
                + previewPorts
                + ", repoRef="
                + repoRef
                + ", repoUrl="
                + repoUrl
                + ", repositories="
                + repositories
                + ", scmSecretId="
                + scmSecretId
                + ", status="
                + status
                + ", volumeBackupEnabled="
                + volumeBackupEnabled
                + ", volumeBackupTarget="
                + volumeBackupTarget
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DevWorkstationResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID harborId;
        private UUID id;
        private JsonField<String> inferenceProvider = JsonField.missing();
        private String name;
        private UUID organizationId;
        private String ownerUserId;
        private List<Integer> previewPorts;
        private String repoRef;
        private String repoUrl;
        private List<WorkstationRepositoryResponse> repositories;
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private DevWorkstationStatusResponse status;
        private JsonField<Boolean> volumeBackupEnabled = JsonField.missing();
        private JsonField<String> volumeBackupTarget = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Inference provider from the live CR (<code>sapience</code> | <code>openrouter</code> |
         * <code>claude</code>). Populated on the detail GET only (the CR read is per-resource);
         * <code>null</code> in list responses. Drives provider-dependent UI such as the Agents tab
         * surface (opencode chat vs Claude Code terminals).
         *
         * @param inferenceProvider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inferenceProvider(String inferenceProvider) {
            this.inferenceProvider = JsonField.ofNullable(inferenceProvider);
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
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code owner_user_id} property.
         *
         * @param ownerUserId the value
         * @return this builder
         */
        public Builder ownerUserId(String ownerUserId) {
            this.ownerUserId = ownerUserId;
            return this;
        }

        /**
         * Dev-server ports this workstation *declares* for preview (<code>spec.preview.ports</code>
         * ; empty by default — nothing is declared unless a template pins it). It is the picker's
         * fallback while the live call is in flight, not the allowed set: the live set — declared
         * plus whatever is actually listening — comes from <code>
         * GET /api/dev/workstations/{id}/ports</code>.
         *
         * @param previewPorts the value
         * @return this builder
         */
        public Builder previewPorts(List<Integer> previewPorts) {
            this.previewPorts = Utils.mutableList(previewPorts);
            return this;
        }

        /**
         * Adds an item to {@code preview_ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPreviewPortsItem(Integer item) {
            if (this.previewPorts == null) {
                this.previewPorts = new ArrayList<>();
            }
            this.previewPorts.add(item);
            return this;
        }

        /**
         * The {@code repo_ref} property.
         *
         * @param repoRef the value
         * @return this builder
         */
        public Builder repoRef(String repoRef) {
            this.repoRef = repoRef;
            return this;
        }

        /**
         * Primary repository. Kept as a flat field for existing clients; it is always <code>
         * repositories[0]</code>.
         *
         * @param repoUrl the value
         * @return this builder
         */
        public Builder repoUrl(String repoUrl) {
            this.repoUrl = repoUrl;
            return this;
        }

        /**
         * Every repository the workstation clones, primary first.
         *
         * @param repositories the value
         * @return this builder
         */
        public Builder repositories(List<WorkstationRepositoryResponse> repositories) {
            this.repositories = Utils.mutableList(repositories);
            return this;
        }

        /**
         * Adds an item to {@code repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRepositoriesItem(WorkstationRepositoryResponse item) {
            if (this.repositories == null) {
                this.repositories = new ArrayList<>();
            }
            this.repositories.add(item);
            return this;
        }

        /**
         * Secret reference used to browse repositories with the workstation's SCM credential. The
         * credential value is never exposed.
         *
         * @param scmSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmSecretId(UUID scmSecretId) {
            this.scmSecretId = JsonField.ofNullable(scmSecretId);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(DevWorkstationStatusResponse status) {
            this.status = status;
            return this;
        }

        /**
         * Whether the workspace is backed up (ADR-0063 D2), from the live CR. Populated on the
         * detail GET and the PATCH only; <code>null</code> in list responses.
         *
         * @param volumeBackupEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackupEnabled(Boolean volumeBackupEnabled) {
            this.volumeBackupEnabled = JsonField.ofNullable(volumeBackupEnabled);
            return this;
        }

        /**
         * The backup target (its name) the workspace points go to, <code>null</code> for the
         * platform's placement. Populated like <code>volume_backup_enabled</code>.
         *
         * @param volumeBackupTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackupTarget(String volumeBackupTarget) {
            this.volumeBackupTarget = JsonField.ofNullable(volumeBackupTarget);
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
         * The {@code DevWorkstationResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DevWorkstationResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(ownerUserId, "owner_user_id");
            Utils.checkRequired(previewPorts, "preview_ports");
            Utils.checkRequired(repoRef, "repo_ref");
            Utils.checkRequired(repoUrl, "repo_url");
            Utils.checkRequired(repositories, "repositories");
            Utils.checkRequired(status, "status");
            return new DevWorkstationResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DevWorkstationResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DevWorkstationResponse fromJson(String json) {
        return Utils.parse(json, DevWorkstationResponse.class);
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
