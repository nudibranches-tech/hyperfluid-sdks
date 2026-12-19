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
import java.util.Optional;

/**
 * One line of an invitation's summary: small, no ids.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SummaryRole {
    @JsonProperty("environment_count")
    private Integer environmentCount;

    @JsonProperty("environment_names")
    private List<String> environmentNames;

    @JsonProperty("implicit_default")
    private Boolean implicitDefault;

    @JsonProperty("role_name")
    private String roleName;

    @JsonProperty("scope")
    private ScopeKind scope;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SummaryRole() {}

    private SummaryRole(Builder builder) {
        this.environmentCount = builder.environmentCount;
        this.environmentNames = Utils.copyList(builder.environmentNames);
        this.implicitDefault = builder.implicitDefault;
        this.roleName = builder.roleName;
        this.scope = builder.scope;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SummaryRole}.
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
        builder.environmentCount = environmentCount;
        builder.environmentNames = Utils.mutableList(environmentNames);
        builder.implicitDefault = implicitDefault;
        builder.roleName = roleName;
        builder.scope = scope;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Environments the role applies to; 0 for the whole organization.
     *
     * @return the value, never null
     */
    public Integer environmentCount() {
        return Utils.required(environmentCount, "environment_count");
    }

    /**
     * The first three, by name. Empty on the public preview.
     *
     * @return the value, never null
     */
    public List<String> environmentNames() {
        return Utils.required(environmentNames, "environment_names");
    }

    /**
     * The role is the default one of a legacy invitation that named none.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> implicitDefault() {
        return Optional.ofNullable(implicitDefault);
    }

    /**
     * The {@code role_name} property.
     *
     * @return the value, never null
     */
    public String roleName() {
        return Utils.required(roleName, "role_name");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public ScopeKind scope() {
        return Utils.required(scope, "scope");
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
        SummaryRole that = (SummaryRole) o;
        return Objects.equals(environmentCount, that.environmentCount)
                && Objects.equals(environmentNames, that.environmentNames)
                && Objects.equals(implicitDefault, that.implicitDefault)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(scope, that.scope)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                environmentCount,
                environmentNames,
                implicitDefault,
                roleName,
                scope,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SummaryRole{"
                + "environmentCount="
                + environmentCount
                + ", environmentNames="
                + environmentNames
                + ", implicitDefault="
                + implicitDefault
                + ", roleName="
                + roleName
                + ", scope="
                + scope
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SummaryRole}. */
    public static final class Builder {
        private Integer environmentCount;
        private List<String> environmentNames;
        private Boolean implicitDefault;
        private String roleName;
        private ScopeKind scope;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Environments the role applies to; 0 for the whole organization.
         *
         * @param environmentCount the value
         * @return this builder
         */
        public Builder environmentCount(Integer environmentCount) {
            this.environmentCount = environmentCount;
            return this;
        }

        /**
         * The first three, by name. Empty on the public preview.
         *
         * @param environmentNames the value
         * @return this builder
         */
        public Builder environmentNames(List<String> environmentNames) {
            this.environmentNames = Utils.mutableList(environmentNames);
            return this;
        }

        /**
         * Adds an item to {@code environment_names}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEnvironmentNamesItem(String item) {
            if (this.environmentNames == null) {
                this.environmentNames = new ArrayList<>();
            }
            this.environmentNames.add(item);
            return this;
        }

        /**
         * The role is the default one of a legacy invitation that named none.
         *
         * @param implicitDefault the value
         * @return this builder
         */
        public Builder implicitDefault(Boolean implicitDefault) {
            this.implicitDefault = implicitDefault;
            return this;
        }

        /**
         * The {@code role_name} property.
         *
         * @param roleName the value
         * @return this builder
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(ScopeKind scope) {
            this.scope = scope;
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
         * The {@code SummaryRole}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SummaryRole build() {
            Utils.checkRequired(environmentCount, "environment_count");
            Utils.checkRequired(environmentNames, "environment_names");
            Utils.checkRequired(roleName, "role_name");
            Utils.checkRequired(scope, "scope");
            return new SummaryRole(this);
        }
    }

    /**
     * Parse {@code json} as {@code SummaryRole}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SummaryRole fromJson(String json) {
        return Utils.parse(json, SummaryRole.class);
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
