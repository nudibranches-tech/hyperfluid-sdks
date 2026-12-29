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
public final class CreateEgressListRequest {
    @JsonProperty("accept")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> accept = JsonField.missing();

    @JsonProperty("created_with_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdWithKind = JsonField.missing();

    @JsonProperty("created_with_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdWithName = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("inherit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> inherit = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("rules")
    private List<EgressRuleDto> rules;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateEgressListRequest() {}

    private CreateEgressListRequest(Builder builder) {
        this.accept = builder.accept;
        this.createdWithKind = builder.createdWithKind;
        this.createdWithName = builder.createdWithName;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.inherit = builder.inherit;
        this.name = builder.name;
        this.rules = Utils.copyList(builder.rules);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateEgressListRequest}.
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
        builder.accept = accept;
        builder.createdWithKind = createdWithKind;
        builder.createdWithName = createdWithName;
        builder.description = description;
        builder.displayName = displayName;
        builder.inherit = inherit;
        builder.name = name;
        builder.rules = Utils.mutableList(rules);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Accept, in the same call, every item the platform offers (needs <code>
     * organization_egress:review</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> accept() {
        return accept.asOptional();
    }

    /**
     * The kind of the resource the list is created with: the list is deleted with it unless
     * something else attaches it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdWithKind() {
        return createdWithKind.asOptional();
    }

    /**
     * The {@code created_with_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdWithName() {
        return createdWithName.asOptional();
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
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * Absent = off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> inherit() {
        return inherit.asOptional();
    }

    /**
     * A DNS-1123 label of at most 50 characters; derived from <code>display_name</code> when
     * absent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code rules} property.
     *
     * @return the value, never null
     */
    public List<EgressRuleDto> rules() {
        return Utils.required(rules, "rules");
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
        CreateEgressListRequest that = (CreateEgressListRequest) o;
        return Objects.equals(accept, that.accept)
                && Objects.equals(createdWithKind, that.createdWithKind)
                && Objects.equals(createdWithName, that.createdWithName)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(inherit, that.inherit)
                && Objects.equals(name, that.name)
                && Objects.equals(rules, that.rules)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accept,
                createdWithKind,
                createdWithName,
                description,
                displayName,
                inherit,
                name,
                rules,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateEgressListRequest{"
                + "accept="
                + accept
                + ", createdWithKind="
                + createdWithKind
                + ", createdWithName="
                + createdWithName
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", inherit="
                + inherit
                + ", name="
                + name
                + ", rules="
                + rules
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateEgressListRequest}. */
    public static final class Builder {
        private JsonField<Boolean> accept = JsonField.missing();
        private JsonField<String> createdWithKind = JsonField.missing();
        private JsonField<String> createdWithName = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<Boolean> inherit = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private List<EgressRuleDto> rules;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Accept, in the same call, every item the platform offers (needs <code>
         * organization_egress:review</code>).
         *
         * @param accept the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accept(Boolean accept) {
            this.accept = JsonField.ofNullable(accept);
            return this;
        }

        /**
         * The kind of the resource the list is created with: the list is deleted with it unless
         * something else attaches it.
         *
         * @param createdWithKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdWithKind(String createdWithKind) {
            this.createdWithKind = JsonField.ofNullable(createdWithKind);
            return this;
        }

        /**
         * The {@code created_with_name} property.
         *
         * @param createdWithName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdWithName(String createdWithName) {
            this.createdWithName = JsonField.ofNullable(createdWithName);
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
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * Absent = off.
         *
         * @param inherit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inherit(Boolean inherit) {
            this.inherit = JsonField.ofNullable(inherit);
            return this;
        }

        /**
         * A DNS-1123 label of at most 50 characters; derived from <code>display_name</code> when
         * absent.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code rules} property.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<EgressRuleDto> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(EgressRuleDto item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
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
         * The {@code CreateEgressListRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateEgressListRequest build() {
            Utils.checkRequired(rules, "rules");
            return new CreateEgressListRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateEgressListRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateEgressListRequest fromJson(String json) {
        return Utils.parse(json, CreateEgressListRequest.class);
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
