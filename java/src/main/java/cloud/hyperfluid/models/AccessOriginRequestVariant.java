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
import java.util.UUID;

/**
 * An approved access request.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessOriginRequestVariant {
    @JsonProperty("decided_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PrincipalRef> decidedBy = JsonField.missing();

    @JsonProperty("decided_by_platform")
    private Boolean decidedByPlatform;

    @JsonProperty("kind")
    private String kind = "request";

    @JsonProperty("request_id")
    private UUID requestId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessOriginRequestVariant() {}

    private AccessOriginRequestVariant(Builder builder) {
        this.decidedBy = builder.decidedBy;
        this.decidedByPlatform = builder.decidedByPlatform;
        this.kind = builder.kind;
        this.requestId = builder.requestId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessOriginRequestVariant}.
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
        builder.decidedBy = decidedBy;
        builder.decidedByPlatform = decidedByPlatform;
        builder.kind = kind;
        builder.requestId = requestId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code decided_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PrincipalRef> decidedBy() {
        return decidedBy.asOptional();
    }

    /**
     * The {@code decided_by_platform} property.
     *
     * @return the value, never null
     */
    public Boolean decidedByPlatform() {
        return Utils.required(decidedByPlatform, "decided_by_platform");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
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
        AccessOriginRequestVariant that = (AccessOriginRequestVariant) o;
        return Objects.equals(decidedBy, that.decidedBy)
                && Objects.equals(decidedByPlatform, that.decidedByPlatform)
                && Objects.equals(kind, that.kind)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(decidedBy, decidedByPlatform, kind, requestId, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessOriginRequestVariant{"
                + "decidedBy="
                + decidedBy
                + ", decidedByPlatform="
                + decidedByPlatform
                + ", kind="
                + kind
                + ", requestId="
                + requestId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessOriginRequestVariant}. */
    public static final class Builder {
        private JsonField<PrincipalRef> decidedBy = JsonField.missing();
        private Boolean decidedByPlatform;
        private String kind = "request";
        private UUID requestId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code decided_by} property.
         *
         * @param decidedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidedBy(PrincipalRef decidedBy) {
            this.decidedBy = JsonField.ofNullable(decidedBy);
            return this;
        }

        /**
         * The {@code decided_by_platform} property.
         *
         * @param decidedByPlatform the value
         * @return this builder
         */
        public Builder decidedByPlatform(Boolean decidedByPlatform) {
            this.decidedByPlatform = decidedByPlatform;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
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
         * The {@code AccessOriginRequestVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessOriginRequestVariant build() {
            Utils.checkRequired(decidedByPlatform, "decided_by_platform");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(requestId, "request_id");
            return new AccessOriginRequestVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessOriginRequestVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessOriginRequestVariant fromJson(String json) {
        return Utils.parse(json, AccessOriginRequestVariant.class);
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
