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
public final class CreateOrganizationPolicyRequestBody {
    @JsonProperty("action")
    private String action;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("requirements")
    private List<Condition> requirements;

    @JsonProperty("resource_id")
    private String resourceId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateOrganizationPolicyRequestBody() {}

    private CreateOrganizationPolicyRequestBody(Builder builder) {
        this.action = builder.action;
        this.description = builder.description;
        this.requirements = Utils.copyList(builder.requirements);
        this.resourceId = builder.resourceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateOrganizationPolicyRequestBody}.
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
        builder.requirements = Utils.mutableList(requirements);
        builder.resourceId = resourceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Action pattern the guardrail governs: exact (<code>secret:read</code>) or <code>
     * &lt;type&gt;:*</code> wildcard (<code>secret:*</code>). The resource family is derived from
     * its prefix.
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
     * Conditions that must ALL hold for access; otherwise the guardrail denies. Keys include the
     * principal's <code>role</code>, RLS attributes, and request context.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Condition>> requirements() {
        return Optional.ofNullable(requirements);
    }

    /**
     * Resource id pattern within the family: exact, ancestor folder, or a <code>*</code>-suffixed
     * wildcard (e.g. <code>prod/asia/*</code>).
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
        CreateOrganizationPolicyRequestBody that = (CreateOrganizationPolicyRequestBody) o;
        return Objects.equals(action, that.action)
                && Objects.equals(description, that.description)
                && Objects.equals(requirements, that.requirements)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, description, requirements, resourceId, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateOrganizationPolicyRequestBody{"
                + "action="
                + action
                + ", description="
                + description
                + ", requirements="
                + requirements
                + ", resourceId="
                + resourceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateOrganizationPolicyRequestBody}. */
    public static final class Builder {
        private String action;
        private JsonField<String> description = JsonField.missing();
        private List<Condition> requirements;
        private String resourceId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Action pattern the guardrail governs: exact (<code>secret:read</code>) or <code>
         * &lt;type&gt;:*</code> wildcard (<code>secret:*</code>). The resource family is derived
         * from its prefix.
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
         * Conditions that must ALL hold for access; otherwise the guardrail denies. Keys include
         * the principal's <code>role</code>, RLS attributes, and request context.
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
         * Resource id pattern within the family: exact, ancestor folder, or a <code>*</code>
         * -suffixed wildcard (e.g. <code>prod/asia/*</code>).
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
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
         * The {@code CreateOrganizationPolicyRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateOrganizationPolicyRequestBody build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(resourceId, "resource_id");
            return new CreateOrganizationPolicyRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateOrganizationPolicyRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateOrganizationPolicyRequestBody fromJson(String json) {
        return Utils.parse(json, CreateOrganizationPolicyRequestBody.class);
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
