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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * One choice of "You are signing up as". Stored, offered publicly and read by the cockpit in this
 * one shape.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SignupRequesterKindOption {
    @JsonProperty("asks_org_name")
    private Boolean asksOrgName;

    @JsonProperty("key")
    private String key;

    @JsonProperty("label")
    private String label;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignupRequesterKindOption() {}

    private SignupRequesterKindOption(Builder builder) {
        this.asksOrgName = builder.asksOrgName;
        this.key = builder.key;
        this.label = builder.label;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignupRequesterKindOption}.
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
        builder.asksOrgName = asksOrgName;
        builder.key = key;
        builder.label = label;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether picking this option makes the organization name required.
     *
     * @return the value, never null
     */
    public Boolean asksOrgName() {
        return Utils.required(asksOrgName, "asks_org_name");
    }

    /**
     * Stored on the request as <code>requester_kind</code>; stable across renames.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * 1 to 60 characters.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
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
        SignupRequesterKindOption that = (SignupRequesterKindOption) o;
        return Objects.equals(asksOrgName, that.asksOrgName)
                && Objects.equals(key, that.key)
                && Objects.equals(label, that.label)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(asksOrgName, key, label, additionalProperties);
    }

    @Override
    public String toString() {
        return "SignupRequesterKindOption{"
                + "asksOrgName="
                + asksOrgName
                + ", key="
                + key
                + ", label="
                + label
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignupRequesterKindOption}. */
    public static final class Builder {
        private Boolean asksOrgName;
        private String key;
        private String label;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether picking this option makes the organization name required.
         *
         * @param asksOrgName the value
         * @return this builder
         */
        public Builder asksOrgName(Boolean asksOrgName) {
            this.asksOrgName = asksOrgName;
            return this;
        }

        /**
         * Stored on the request as <code>requester_kind</code>; stable across renames.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * 1 to 60 characters.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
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
         * The {@code SignupRequesterKindOption}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignupRequesterKindOption build() {
            Utils.checkRequired(asksOrgName, "asks_org_name");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(label, "label");
            return new SignupRequesterKindOption(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignupRequesterKindOption}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SignupRequesterKindOption fromJson(String json) {
        return Utils.parse(json, SignupRequesterKindOption.class);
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
