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
public final class UserPoolClientView {
    @JsonProperty("name")
    private String name;

    @JsonProperty("owner_app")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ownerApp = JsonField.missing();

    @JsonProperty("spec")
    private UserPoolClientSpec spec;

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UserPoolClientStatus> status = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolClientView() {}

    private UserPoolClientView(Builder builder) {
        this.name = builder.name;
        this.ownerApp = builder.ownerApp;
        this.spec = builder.spec;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolClientView}.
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
        builder.name = name;
        builder.ownerApp = ownerApp;
        builder.spec = spec;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The container app this client was created for, if any.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ownerApp() {
        return ownerApp.asOptional();
    }

    /**
     * The {@code spec} property.
     *
     * @return the value, never null
     */
    public UserPoolClientSpec spec() {
        return Utils.required(spec, "spec");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UserPoolClientStatus> status() {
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
        UserPoolClientView that = (UserPoolClientView) o;
        return Objects.equals(name, that.name)
                && Objects.equals(ownerApp, that.ownerApp)
                && Objects.equals(spec, that.spec)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, ownerApp, spec, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolClientView{"
                + "name="
                + name
                + ", ownerApp="
                + ownerApp
                + ", spec="
                + spec
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolClientView}. */
    public static final class Builder {
        private String name;
        private JsonField<String> ownerApp = JsonField.missing();
        private UserPoolClientSpec spec;
        private JsonField<UserPoolClientStatus> status = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The container app this client was created for, if any.
         *
         * @param ownerApp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerApp(String ownerApp) {
            this.ownerApp = JsonField.ofNullable(ownerApp);
            return this;
        }

        /**
         * The {@code spec} property.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(UserPoolClientSpec spec) {
            this.spec = spec;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(UserPoolClientStatus status) {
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
         * The {@code UserPoolClientView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolClientView build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(spec, "spec");
            return new UserPoolClientView(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolClientView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolClientView fromJson(String json) {
        return Utils.parse(json, UserPoolClientView.class);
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
