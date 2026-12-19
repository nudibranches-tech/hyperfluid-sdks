// This file is @generated
package cloud.hyperfluid.models;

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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AssignmentScopeView {
    @JsonProperty("environments")
    private List<InvitationEnvironmentRef> environments;

    @JsonProperty("type")
    private ScopeKind type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AssignmentScopeView() {}

    private AssignmentScopeView(Builder builder) {
        this.environments = Utils.copyList(builder.environments);
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AssignmentScopeView}.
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
        builder.environments = Utils.mutableList(environments);
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Every environment of the assignment; empty for the whole organization.
     *
     * @return the value, never null
     */
    public List<InvitationEnvironmentRef> environments() {
        return Utils.required(environments, "environments");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public ScopeKind type() {
        return Utils.required(type, "type");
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
        AssignmentScopeView that = (AssignmentScopeView) o;
        return Objects.equals(environments, that.environments)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(environments, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "AssignmentScopeView{"
                + "environments="
                + environments
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AssignmentScopeView}. */
    public static final class Builder {
        private List<InvitationEnvironmentRef> environments;
        private ScopeKind type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Every environment of the assignment; empty for the whole organization.
         *
         * @param environments the value
         * @return this builder
         */
        public Builder environments(List<InvitationEnvironmentRef> environments) {
            this.environments = Utils.mutableList(environments);
            return this;
        }

        /**
         * Adds an item to {@code environments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEnvironmentsItem(InvitationEnvironmentRef item) {
            if (this.environments == null) {
                this.environments = new ArrayList<>();
            }
            this.environments.add(item);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(ScopeKind type) {
            this.type = type;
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
         * The {@code AssignmentScopeView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AssignmentScopeView build() {
            Utils.checkRequired(environments, "environments");
            Utils.checkRequired(type, "type");
            return new AssignmentScopeView(this);
        }
    }

    /**
     * Parse {@code json} as {@code AssignmentScopeView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AssignmentScopeView fromJson(String json) {
        return Utils.parse(json, AssignmentScopeView.class);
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
