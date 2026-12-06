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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * An access that ends soon, by a request of the caller.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EndingAccessRef {
    @JsonProperty("ends_at")
    private OffsetDateTime endsAt;

    @JsonProperty("label_key")
    private String labelKey;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("scope_path")
    private String scopePath;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EndingAccessRef() {}

    private EndingAccessRef(Builder builder) {
        this.endsAt = builder.endsAt;
        this.labelKey = builder.labelKey;
        this.requestId = builder.requestId;
        this.scopePath = builder.scopePath;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EndingAccessRef}.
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
        builder.endsAt = endsAt;
        builder.labelKey = labelKey;
        builder.requestId = requestId;
        builder.scopePath = scopePath;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ends_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime endsAt() {
        return Utils.required(endsAt, "ends_at");
    }

    /**
     * What the console labels the row with: the permission key, or <code>role:&lt;role id&gt;
     * </code> for a role.
     *
     * @return the value, never null
     */
    public String labelKey() {
        return Utils.required(labelKey, "label_key");
    }

    /**
     * The request that wrote the access.
     *
     * @return the value, never null
     */
    public UUID requestId() {
        return Utils.required(requestId, "request_id");
    }

    /**
     * The scope the access is limited to; <code>*</code> for the whole organization.
     *
     * @return the value, never null
     */
    public String scopePath() {
        return Utils.required(scopePath, "scope_path");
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
        EndingAccessRef that = (EndingAccessRef) o;
        return Objects.equals(endsAt, that.endsAt)
                && Objects.equals(labelKey, that.labelKey)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endsAt, labelKey, requestId, scopePath, additionalProperties);
    }

    @Override
    public String toString() {
        return "EndingAccessRef{"
                + "endsAt="
                + endsAt
                + ", labelKey="
                + labelKey
                + ", requestId="
                + requestId
                + ", scopePath="
                + scopePath
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EndingAccessRef}. */
    public static final class Builder {
        private OffsetDateTime endsAt;
        private String labelKey;
        private UUID requestId;
        private String scopePath;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ends_at} property.
         *
         * @param endsAt the value
         * @return this builder
         */
        public Builder endsAt(OffsetDateTime endsAt) {
            this.endsAt = endsAt;
            return this;
        }

        /**
         * What the console labels the row with: the permission key, or <code>role:&lt;role id&gt;
         * </code> for a role.
         *
         * @param labelKey the value
         * @return this builder
         */
        public Builder labelKey(String labelKey) {
            this.labelKey = labelKey;
            return this;
        }

        /**
         * The request that wrote the access.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * The scope the access is limited to; <code>*</code> for the whole organization.
         *
         * @param scopePath the value
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = scopePath;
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
         * The {@code EndingAccessRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EndingAccessRef build() {
            Utils.checkRequired(endsAt, "ends_at");
            Utils.checkRequired(labelKey, "label_key");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(scopePath, "scope_path");
            return new EndingAccessRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code EndingAccessRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EndingAccessRef fromJson(String json) {
        return Utils.parse(json, EndingAccessRef.class);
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
