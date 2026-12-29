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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeProfileResponse {
    @JsonProperty("can_edit")
    private Boolean canEdit;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("docker")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> docker = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("idle_timeout_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> idleTimeoutMinutes = JsonField.missing();

    @JsonProperty("managed_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> managedBy = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("openrouter_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeSecretRefDto> openrouterKey = JsonField.missing();

    @JsonProperty("owner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeOwnerDto> owner = JsonField.missing();

    @JsonProperty("secrets")
    private List<CodeSecretVariableDto> secrets;

    @JsonProperty("service_account")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> serviceAccount = JsonField.missing();

    @JsonProperty("setup_script")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> setupScript = JsonField.missing();

    @JsonProperty("sharing")
    private CodeProfileSharingDto sharing;

    @JsonProperty("size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeSandboxSizeDto> size = JsonField.missing();

    @JsonProperty("skill_registries")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<SkillRegistryRefDto>> skillRegistries = JsonField.missing();

    @JsonProperty("variables")
    private List<CodeVariableDto> variables;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeProfileResponse() {}

    private CodeProfileResponse(Builder builder) {
        this.canEdit = builder.canEdit;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.docker = builder.docker;
        this.egress = builder.egress;
        this.idleTimeoutMinutes = builder.idleTimeoutMinutes;
        this.managedBy = builder.managedBy;
        this.name = builder.name;
        this.openrouterKey = builder.openrouterKey;
        this.owner = builder.owner;
        this.secrets = Utils.copyList(builder.secrets);
        this.serviceAccount = builder.serviceAccount;
        this.setupScript = builder.setupScript;
        this.sharing = builder.sharing;
        this.size = builder.size;
        this.skillRegistries = builder.skillRegistries.map(Utils::copyList);
        this.variables = Utils.copyList(builder.variables);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeProfileResponse}.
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
        builder.canEdit = canEdit;
        builder.description = description;
        builder.displayName = displayName;
        builder.docker = docker;
        builder.egress = egress;
        builder.idleTimeoutMinutes = idleTimeoutMinutes;
        builder.managedBy = managedBy;
        builder.name = name;
        builder.openrouterKey = openrouterKey;
        builder.owner = owner;
        builder.secrets = Utils.mutableList(secrets);
        builder.serviceAccount = serviceAccount;
        builder.setupScript = setupScript;
        builder.sharing = sharing;
        builder.size = size;
        builder.skillRegistries = skillRegistries.map(Utils::mutableList);
        builder.variables = Utils.mutableList(variables);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The caller may edit and delete it. Never for a managed profile.
     *
     * @return the value, never null
     */
    public Boolean canEdit() {
        return Utils.required(canEdit, "can_edit");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * The {@code docker} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> docker() {
        return docker.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code idle_timeout_minutes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> idleTimeoutMinutes() {
        return idleTimeoutMinutes.asOptional();
    }

    /**
     * The platform feature that keeps this profile in sync itself. It is listed only on request (
     * <code>include_managed</code>), and the update and delete routes refuse it (409 <code>
     * PROFILE_MANAGED</code>). Absent on every other profile.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> managedBy() {
        return managedBy.asOptional();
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
     * The {@code openrouter_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeSecretRefDto> openrouterKey() {
        return openrouterKey.asOptional();
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeOwnerDto> owner() {
        return owner.asOptional();
    }

    /**
     * The {@code secrets} property.
     *
     * @return the value, never null
     */
    public List<CodeSecretVariableDto> secrets() {
        return Utils.required(secrets, "secrets");
    }

    /**
     * The service account (by name) sessions run as; absent = one per session.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> serviceAccount() {
        return serviceAccount.asOptional();
    }

    /**
     * The {@code setup_script} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> setupScript() {
        return setupScript.asOptional();
    }

    /**
     * The {@code sharing} property.
     *
     * @return the value, never null
     */
    public CodeProfileSharingDto sharing() {
        return Utils.required(sharing, "sharing");
    }

    /**
     * The {@code size} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeSandboxSizeDto> size() {
        return size.asOptional();
    }

    /**
     * The registries the profile's sessions mount.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<SkillRegistryRefDto>> skillRegistries() {
        return skillRegistries.asOptional();
    }

    /**
     * The {@code variables} property.
     *
     * @return the value, never null
     */
    public List<CodeVariableDto> variables() {
        return Utils.required(variables, "variables");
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
        CodeProfileResponse that = (CodeProfileResponse) o;
        return Objects.equals(canEdit, that.canEdit)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(docker, that.docker)
                && Objects.equals(egress, that.egress)
                && Objects.equals(idleTimeoutMinutes, that.idleTimeoutMinutes)
                && Objects.equals(managedBy, that.managedBy)
                && Objects.equals(name, that.name)
                && Objects.equals(openrouterKey, that.openrouterKey)
                && Objects.equals(owner, that.owner)
                && Objects.equals(secrets, that.secrets)
                && Objects.equals(serviceAccount, that.serviceAccount)
                && Objects.equals(setupScript, that.setupScript)
                && Objects.equals(sharing, that.sharing)
                && Objects.equals(size, that.size)
                && Objects.equals(skillRegistries, that.skillRegistries)
                && Objects.equals(variables, that.variables)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                canEdit,
                description,
                displayName,
                docker,
                egress,
                idleTimeoutMinutes,
                managedBy,
                name,
                openrouterKey,
                owner,
                secrets,
                serviceAccount,
                setupScript,
                sharing,
                size,
                skillRegistries,
                variables,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeProfileResponse{"
                + "canEdit="
                + canEdit
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", docker="
                + docker
                + ", egress="
                + egress
                + ", idleTimeoutMinutes="
                + idleTimeoutMinutes
                + ", managedBy="
                + managedBy
                + ", name="
                + name
                + ", openrouterKey="
                + openrouterKey
                + ", owner="
                + owner
                + ", secrets="
                + secrets
                + ", serviceAccount="
                + serviceAccount
                + ", setupScript="
                + setupScript
                + ", sharing="
                + sharing
                + ", size="
                + size
                + ", skillRegistries="
                + skillRegistries
                + ", variables="
                + variables
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeProfileResponse}. */
    public static final class Builder {
        private Boolean canEdit;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private JsonField<Boolean> docker = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<Integer> idleTimeoutMinutes = JsonField.missing();
        private JsonField<String> managedBy = JsonField.missing();
        private String name;
        private JsonField<CodeSecretRefDto> openrouterKey = JsonField.missing();
        private JsonField<CodeOwnerDto> owner = JsonField.missing();
        private List<CodeSecretVariableDto> secrets;
        private JsonField<String> serviceAccount = JsonField.missing();
        private JsonField<String> setupScript = JsonField.missing();
        private CodeProfileSharingDto sharing;
        private JsonField<CodeSandboxSizeDto> size = JsonField.missing();
        private JsonField<List<SkillRegistryRefDto>> skillRegistries = JsonField.missing();
        private List<CodeVariableDto> variables;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The caller may edit and delete it. Never for a managed profile.
         *
         * @param canEdit the value
         * @return this builder
         */
        public Builder canEdit(Boolean canEdit) {
            this.canEdit = canEdit;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The {@code docker} property.
         *
         * @param docker the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder docker(Boolean docker) {
            this.docker = JsonField.ofNullable(docker);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code idle_timeout_minutes} property.
         *
         * @param idleTimeoutMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder idleTimeoutMinutes(Integer idleTimeoutMinutes) {
            this.idleTimeoutMinutes = JsonField.ofNullable(idleTimeoutMinutes);
            return this;
        }

        /**
         * The platform feature that keeps this profile in sync itself. It is listed only on request
         * (<code>include_managed</code>), and the update and delete routes refuse it (409 <code>
         * PROFILE_MANAGED</code>). Absent on every other profile.
         *
         * @param managedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedBy(String managedBy) {
            this.managedBy = JsonField.ofNullable(managedBy);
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
         * The {@code openrouter_key} property.
         *
         * @param openrouterKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder openrouterKey(CodeSecretRefDto openrouterKey) {
            this.openrouterKey = JsonField.ofNullable(openrouterKey);
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder owner(CodeOwnerDto owner) {
            this.owner = JsonField.ofNullable(owner);
            return this;
        }

        /**
         * The {@code secrets} property.
         *
         * @param secrets the value
         * @return this builder
         */
        public Builder secrets(List<CodeSecretVariableDto> secrets) {
            this.secrets = Utils.mutableList(secrets);
            return this;
        }

        /**
         * Adds an item to {@code secrets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSecretsItem(CodeSecretVariableDto item) {
            if (this.secrets == null) {
                this.secrets = new ArrayList<>();
            }
            this.secrets.add(item);
            return this;
        }

        /**
         * The service account (by name) sessions run as; absent = one per session.
         *
         * @param serviceAccount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccount(String serviceAccount) {
            this.serviceAccount = JsonField.ofNullable(serviceAccount);
            return this;
        }

        /**
         * The {@code setup_script} property.
         *
         * @param setupScript the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder setupScript(String setupScript) {
            this.setupScript = JsonField.ofNullable(setupScript);
            return this;
        }

        /**
         * The {@code sharing} property.
         *
         * @param sharing the value
         * @return this builder
         */
        public Builder sharing(CodeProfileSharingDto sharing) {
            this.sharing = sharing;
            return this;
        }

        /**
         * The {@code size} property.
         *
         * @param size the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder size(CodeSandboxSizeDto size) {
            this.size = JsonField.ofNullable(size);
            return this;
        }

        /**
         * The registries the profile's sessions mount.
         *
         * @param skillRegistries the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder skillRegistries(List<SkillRegistryRefDto> skillRegistries) {
            this.skillRegistries = JsonField.ofNullable(Utils.mutableList(skillRegistries));
            return this;
        }

        /**
         * Adds an item to {@code skill_registries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkillRegistriesItem(SkillRegistryRefDto item) {
            List<SkillRegistryRefDto> items = this.skillRegistries.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.skillRegistries = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code variables} property.
         *
         * @param variables the value
         * @return this builder
         */
        public Builder variables(List<CodeVariableDto> variables) {
            this.variables = Utils.mutableList(variables);
            return this;
        }

        /**
         * Adds an item to {@code variables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVariablesItem(CodeVariableDto item) {
            if (this.variables == null) {
                this.variables = new ArrayList<>();
            }
            this.variables.add(item);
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
         * The {@code CodeProfileResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeProfileResponse build() {
            Utils.checkRequired(canEdit, "can_edit");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(secrets, "secrets");
            Utils.checkRequired(sharing, "sharing");
            Utils.checkRequired(variables, "variables");
            return new CodeProfileResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeProfileResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeProfileResponse fromJson(String json) {
        return Utils.parse(json, CodeProfileResponse.class);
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
