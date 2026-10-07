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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CountRefRequest {
    @JsonProperty("key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> key = JsonField.missing();

    @JsonProperty("locked")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> locked = JsonField.missing();

    @JsonProperty("pipeline_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> pipelineId = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RefStatus> status = JsonField.missing();

    @JsonProperty("updated_at_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAtAfter = JsonField.missing();

    @JsonProperty("updated_at_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAtBefore = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CountRefRequest() {}

    private CountRefRequest(Builder builder) {
        this.key = builder.key;
        this.locked = builder.locked;
        this.pipelineId = builder.pipelineId;
        this.status = builder.status;
        this.updatedAtAfter = builder.updatedAtAfter;
        this.updatedAtBefore = builder.updatedAtBefore;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CountRefRequest}.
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
        builder.key = key;
        builder.locked = locked;
        builder.pipelineId = pipelineId;
        builder.status = status;
        builder.updatedAtAfter = updatedAtAfter;
        builder.updatedAtBefore = updatedAtBefore;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> key() {
        return key.asOptional();
    }

    /**
     * The {@code locked} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> locked() {
        return locked.asOptional();
    }

    /**
     * The {@code pipeline_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> pipelineId() {
        return pipelineId.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RefStatus> status() {
        return status.asOptional();
    }

    /**
     * The {@code updated_at_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAtAfter() {
        return updatedAtAfter.asOptional();
    }

    /**
     * The {@code updated_at_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAtBefore() {
        return updatedAtBefore.asOptional();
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
        CountRefRequest that = (CountRefRequest) o;
        return Objects.equals(key, that.key)
                && Objects.equals(locked, that.locked)
                && Objects.equals(pipelineId, that.pipelineId)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAtAfter, that.updatedAtAfter)
                && Objects.equals(updatedAtBefore, that.updatedAtBefore)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                key,
                locked,
                pipelineId,
                status,
                updatedAtAfter,
                updatedAtBefore,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CountRefRequest{"
                + "key="
                + key
                + ", locked="
                + locked
                + ", pipelineId="
                + pipelineId
                + ", status="
                + status
                + ", updatedAtAfter="
                + updatedAtAfter
                + ", updatedAtBefore="
                + updatedAtBefore
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CountRefRequest}. */
    public static final class Builder {
        private JsonField<String> key = JsonField.missing();
        private JsonField<Boolean> locked = JsonField.missing();
        private JsonField<UUID> pipelineId = JsonField.missing();
        private JsonField<RefStatus> status = JsonField.missing();
        private JsonField<OffsetDateTime> updatedAtAfter = JsonField.missing();
        private JsonField<OffsetDateTime> updatedAtBefore = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code key} property.
         *
         * @param key the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder key(String key) {
            this.key = JsonField.ofNullable(key);
            return this;
        }

        /**
         * The {@code locked} property.
         *
         * @param locked the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder locked(Boolean locked) {
            this.locked = JsonField.ofNullable(locked);
            return this;
        }

        /**
         * The {@code pipeline_id} property.
         *
         * @param pipelineId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pipelineId(UUID pipelineId) {
            this.pipelineId = JsonField.ofNullable(pipelineId);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(RefStatus status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * The {@code updated_at_after} property.
         *
         * @param updatedAtAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAtAfter(OffsetDateTime updatedAtAfter) {
            this.updatedAtAfter = JsonField.ofNullable(updatedAtAfter);
            return this;
        }

        /**
         * The {@code updated_at_before} property.
         *
         * @param updatedAtBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAtBefore(OffsetDateTime updatedAtBefore) {
            this.updatedAtBefore = JsonField.ofNullable(updatedAtBefore);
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
         * The {@code CountRefRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CountRefRequest build() {
            return new CountRefRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CountRefRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CountRefRequest fromJson(String json) {
        return Utils.parse(json, CountRefRequest.class);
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
