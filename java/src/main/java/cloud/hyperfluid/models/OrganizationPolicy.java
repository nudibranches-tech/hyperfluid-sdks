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

/**
 * An org-global authorization guardrail (the restrictive counterpart to a per-principal [<code>
 * Grant</code>]). For any request matching <code>(action, resource)</code>, access is denied unless
 * every requirement holds — evaluated for *all* principals, ANDed into the decision after the
 * identity allow/deny pass.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrganizationPolicy {
    @JsonProperty("action")
    private String action;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("requirements")
    private List<Condition> requirements;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("resource_type")
    private String resourceType;

    @JsonProperty("resource_uuid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resourceUuid = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationPolicy() {}

    private OrganizationPolicy(Builder builder) {
        this.action = builder.action;
        this.description = builder.description;
        this.id = builder.id;
        this.organizationId = builder.organizationId;
        this.requirements = Utils.copyList(builder.requirements);
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.resourceUuid = builder.resourceUuid;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationPolicy}.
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
        builder.action = action;
        builder.description = description;
        builder.id = id;
        builder.organizationId = organizationId;
        builder.requirements = Utils.mutableList(requirements);
        builder.resourceId = resourceId;
        builder.resourceType = resourceType;
        builder.resourceUuid = resourceUuid;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Action pattern: exact (<code>secret:read</code>) or <code>&lt;type&gt;:*</code> wildcard (
     * <code>secret:*</code>).
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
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
     * All must hold for access; otherwise the guardrail denies.
     *
     * @return the value, never null
     */
    public List<Condition> requirements() {
        return Utils.required(requirements, "requirements");
    }

    /**
     * Resource id pattern within <code>resource_type</code> (exact / ancestor folder / <code>*
     * </code>-suffixed wildcard, e.g. <code>prod/asia/*</code>).
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public String resourceType() {
        return Utils.required(resourceType, "resource_type");
    }

    /**
     * Two-tier key — see <code>Grant::resource_uuid</code>. <code>Some</code> = attached (the
     * bucket-policy analogue, immune to slug-reuse snap-back); <code>None</code> = the org-global
     * SCP pattern.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resourceUuid() {
        return resourceUuid.asOptional();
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
        OrganizationPolicy that = (OrganizationPolicy) o;
        return Objects.equals(action, that.action)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(requirements, that.requirements)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(resourceUuid, that.resourceUuid)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                description,
                id,
                organizationId,
                requirements,
                resourceId,
                resourceType,
                resourceUuid,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationPolicy{"
                + "action="
                + action
                + ", description="
                + description
                + ", id="
                + id
                + ", organizationId="
                + organizationId
                + ", requirements="
                + requirements
                + ", resourceId="
                + resourceId
                + ", resourceType="
                + resourceType
                + ", resourceUuid="
                + resourceUuid
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationPolicy}. */
    public static final class Builder {
        private String action;
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private UUID organizationId;
        private List<Condition> requirements;
        private String resourceId;
        private String resourceType;
        private JsonField<UUID> resourceUuid = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Action pattern: exact (<code>secret:read</code>) or <code>&lt;type&gt;:*</code> wildcard
         * (<code>secret:*</code>).
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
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
         * All must hold for access; otherwise the guardrail denies.
         *
         * @param requirements the value
         * @return this builder
         */
        public Builder requirements(List<Condition> requirements) {
            this.requirements = Utils.mutableList(requirements);
            return this;
        }

        /**
         * Adds an item to {@code requirements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequirementsItem(Condition item) {
            if (this.requirements == null) {
                this.requirements = new ArrayList<>();
            }
            this.requirements.add(item);
            return this;
        }

        /**
         * Resource id pattern within <code>resource_type</code> (exact / ancestor folder / <code>*
         * </code>-suffixed wildcard, e.g. <code>prod/asia/*</code>).
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * Two-tier key — see <code>Grant::resource_uuid</code>. <code>Some</code> = attached (the
         * bucket-policy analogue, immune to slug-reuse snap-back); <code>None</code> = the
         * org-global SCP pattern.
         *
         * @param resourceUuid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceUuid(UUID resourceUuid) {
            this.resourceUuid = JsonField.ofNullable(resourceUuid);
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
         * The {@code OrganizationPolicy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationPolicy build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requirements, "requirements");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(resourceType, "resource_type");
            return new OrganizationPolicy(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationPolicy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationPolicy fromJson(String json) {
        return Utils.parse(json, OrganizationPolicy.class);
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
