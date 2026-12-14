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

import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class UserPoolView {
    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdAt = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("spec")
    private UserPoolSpec spec;

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UserPoolStatus> status = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolView() {}

    private UserPoolView(Builder builder) {
        this.createdAt = builder.createdAt;
        this.name = builder.name;
        this.spec = builder.spec;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolView}.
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
        builder.name = name;
        builder.spec = spec;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdAt() {
        return createdAt.asOptional();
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
     * The {@code spec} property.
     *
     * @return the value, never null
     */
    public UserPoolSpec spec() {
        return Utils.required(spec, "spec");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UserPoolStatus> status() {
        return status.asOptional();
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
        UserPoolView that = (UserPoolView) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(name, that.name)
                && Objects.equals(spec, that.spec)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(createdAt, name, spec, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolView{"
                + "createdAt="
                + createdAt
                + ", name="
                + name
                + ", spec="
                + spec
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolView}. */
    public static final class Builder {
        private JsonField<String> createdAt = JsonField.missing();
        private String name;
        private UserPoolSpec spec;
        private JsonField<UserPoolStatus> status = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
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
         * The {@code spec} property.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(UserPoolSpec spec) {
            this.spec = spec;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(UserPoolStatus status) {
            this.status = JsonField.ofNullable(status);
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
         * The {@code UserPoolView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolView build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(spec, "spec");
            return new UserPoolView(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolView fromJson(String json) {
        return Utils.parse(json, UserPoolView.class);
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
