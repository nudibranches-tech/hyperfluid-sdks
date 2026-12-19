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
public final class ApiErrorBody {
    @JsonProperty("code")
    private Object code;

    @JsonProperty("error")
    private Object error;

    @JsonProperty("errors")
    private Object errors;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationId = JsonField.missing();

    @JsonProperty("organization_wide")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> organizationWide = JsonField.missing();

    @JsonProperty("required_permission")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> requiredPermission = JsonField.missing();

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resource = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApiErrorBody() {}

    private ApiErrorBody(Builder builder) {
        this.code = builder.code;
        this.error = builder.error;
        this.errors = builder.errors;
        this.message = builder.message;
        this.organizationId = builder.organizationId;
        this.organizationWide = builder.organizationWide;
        this.requiredPermission = builder.requiredPermission;
        this.resource = builder.resource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApiErrorBody}.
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
        builder.code = code;
        builder.error = error;
        builder.errors = errors;
        builder.message = message;
        builder.organizationId = organizationId;
        builder.organizationWide = organizationWide;
        builder.requiredPermission = requiredPermission;
        builder.resource = resource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The refusal's stable code, usually a SCREAMING_SNAKE_CASE string
     *
     * @return the value, empty when unset
     */
    public Optional<Object> code() {
        return Optional.ofNullable(code);
    }

    /**
     * The reason, on a surface that answers <code>{"error":{"type","message"}}</code> or <code>
     * {"error":".."}</code>
     *
     * @return the value, empty when unset
     */
    public Optional<Object> error() {
        return Optional.ofNullable(error);
    }

    /**
     * Validation detail of a 422: a string or a map of field errors
     *
     * @return the value, empty when unset
     */
    public Optional<Object> errors() {
        return Optional.ofNullable(errors);
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * The {@code organization_wide} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> organizationWide() {
        return organizationWide.asOptional();
    }

    /**
     * The {@code required_permission} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> requiredPermission() {
        return requiredPermission.asOptional();
    }

    /**
     * The {@code resource} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resource() {
        return resource.asOptional();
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
        ApiErrorBody that = (ApiErrorBody) o;
        return Objects.equals(code, that.code)
                && Objects.equals(error, that.error)
                && Objects.equals(errors, that.errors)
                && Objects.equals(message, that.message)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(organizationWide, that.organizationWide)
                && Objects.equals(requiredPermission, that.requiredPermission)
                && Objects.equals(resource, that.resource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code,
                error,
                errors,
                message,
                organizationId,
                organizationWide,
                requiredPermission,
                resource,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ApiErrorBody{"
                + "code="
                + code
                + ", error="
                + error
                + ", errors="
                + errors
                + ", message="
                + message
                + ", organizationId="
                + organizationId
                + ", organizationWide="
                + organizationWide
                + ", requiredPermission="
                + requiredPermission
                + ", resource="
                + resource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApiErrorBody}. */
    public static final class Builder {
        private Object code;
        private Object error;
        private Object errors;
        private JsonField<String> message = JsonField.missing();
        private JsonField<String> organizationId = JsonField.missing();
        private JsonField<Boolean> organizationWide = JsonField.missing();
        private JsonField<String> requiredPermission = JsonField.missing();
        private JsonField<String> resource = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The refusal's stable code, usually a SCREAMING_SNAKE_CASE string
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(Object code) {
            this.code = code;
            return this;
        }

        /**
         * The reason, on a surface that answers <code>{"error":{"type","message"}}</code> or <code>
         * {"error":".."}</code>
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(Object error) {
            this.error = error;
            return this;
        }

        /**
         * Validation detail of a 422: a string or a map of field errors
         *
         * @param errors the value
         * @return this builder
         */
        public Builder errors(Object errors) {
            this.errors = errors;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(String organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * The {@code organization_wide} property.
         *
         * @param organizationWide the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationWide(Boolean organizationWide) {
            this.organizationWide = JsonField.ofNullable(organizationWide);
            return this;
        }

        /**
         * The {@code required_permission} property.
         *
         * @param requiredPermission the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requiredPermission(String requiredPermission) {
            this.requiredPermission = JsonField.ofNullable(requiredPermission);
            return this;
        }

        /**
         * The {@code resource} property.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(String resource) {
            this.resource = JsonField.ofNullable(resource);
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
         * The {@code ApiErrorBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApiErrorBody build() {
            return new ApiErrorBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApiErrorBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApiErrorBody fromJson(String json) {
        return Utils.parse(json, ApiErrorBody.class);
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
