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
import java.util.UUID;

/**
 * Applying an approved request failed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestApplyFailedLog {
    @JsonProperty("attempts")
    private Integer attempts;

    @JsonProperty("error")
    private String error;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("request_id")
    private UUID requestId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestApplyFailedLog() {}

    private AccessRequestApplyFailedLog(Builder builder) {
        this.attempts = builder.attempts;
        this.error = builder.error;
        this.organizationId = builder.organizationId;
        this.requestId = builder.requestId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestApplyFailedLog}.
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
        builder.attempts = attempts;
        builder.error = error;
        builder.organizationId = organizationId;
        builder.requestId = requestId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attempts} property.
     *
     * @return the value, never null
     */
    public Integer attempts() {
        return Utils.required(attempts, "attempts");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, never null
     */
    public String error() {
        return Utils.required(error, "error");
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
     * The {@code request_id} property.
     *
     * @return the value, never null
     */
    public UUID requestId() {
        return Utils.required(requestId, "request_id");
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
        AccessRequestApplyFailedLog that = (AccessRequestApplyFailedLog) o;
        return Objects.equals(attempts, that.attempts)
                && Objects.equals(error, that.error)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attempts, error, organizationId, requestId, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestApplyFailedLog{"
                + "attempts="
                + attempts
                + ", error="
                + error
                + ", organizationId="
                + organizationId
                + ", requestId="
                + requestId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestApplyFailedLog}. */
    public static final class Builder {
        private Integer attempts;
        private String error;
        private UUID organizationId;
        private UUID requestId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attempts} property.
         *
         * @param attempts the value
         * @return this builder
         */
        public Builder attempts(Integer attempts) {
            this.attempts = attempts;
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(String error) {
            this.error = error;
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
         * The {@code request_id} property.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = requestId;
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
         * The {@code AccessRequestApplyFailedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestApplyFailedLog build() {
            Utils.checkRequired(attempts, "attempts");
            Utils.checkRequired(error, "error");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requestId, "request_id");
            return new AccessRequestApplyFailedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestApplyFailedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestApplyFailedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestApplyFailedLog.class);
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
