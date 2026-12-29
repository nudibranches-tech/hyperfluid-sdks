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
 * Audit payload for the reveal of an object-storage owner key through the console. The actor is the
 * enclosing request's <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ObjectStorageOwnerKeyRevealedLog {
    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("secret_id")
    private UUID secretId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ObjectStorageOwnerKeyRevealedLog() {}

    private ObjectStorageOwnerKeyRevealedLog(Builder builder) {
        this.harborId = builder.harborId;
        this.secretId = builder.secretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ObjectStorageOwnerKeyRevealedLog}.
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
        builder.harborId = harborId;
        builder.secretId = secretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The environment the key belongs to. Absent when the key does not say: the reveal is still
     * recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * Secret-Manager id of the revealed entry.
     *
     * @return the value, never null
     */
    public UUID secretId() {
        return Utils.required(secretId, "secret_id");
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
        ObjectStorageOwnerKeyRevealedLog that = (ObjectStorageOwnerKeyRevealedLog) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(secretId, that.secretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harborId, secretId, additionalProperties);
    }

    @Override
    public String toString() {
        return "ObjectStorageOwnerKeyRevealedLog{"
                + "harborId="
                + harborId
                + ", secretId="
                + secretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ObjectStorageOwnerKeyRevealedLog}. */
    public static final class Builder {
        private JsonField<UUID> harborId = JsonField.missing();
        private UUID secretId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The environment the key belongs to. Absent when the key does not say: the reveal is still
         * recorded.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * Secret-Manager id of the revealed entry.
         *
         * @param secretId the value
         * @return this builder
         */
        public Builder secretId(UUID secretId) {
            this.secretId = secretId;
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
         * The {@code ObjectStorageOwnerKeyRevealedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ObjectStorageOwnerKeyRevealedLog build() {
            Utils.checkRequired(secretId, "secret_id");
            return new ObjectStorageOwnerKeyRevealedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ObjectStorageOwnerKeyRevealedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ObjectStorageOwnerKeyRevealedLog fromJson(String json) {
        return Utils.parse(json, ObjectStorageOwnerKeyRevealedLog.class);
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
