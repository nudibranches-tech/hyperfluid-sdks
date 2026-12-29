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

/**
 * A field absent keeps its value; <code>null</code> clears an optional one. The source, the target
 * and the name cannot change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateKafkaHfReplicationRequest {
    @JsonProperty("groups_pattern")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> groupsPattern = JsonField.missing();

    @JsonProperty("replication_factor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicationFactor = JsonField.missing();

    @JsonProperty("sync_group_offsets")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> syncGroupOffsets = JsonField.missing();

    @JsonProperty("topics_exclude_pattern")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> topicsExcludePattern = JsonField.missing();

    @JsonProperty("topics_pattern")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> topicsPattern = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateKafkaHfReplicationRequest() {}

    private UpdateKafkaHfReplicationRequest(Builder builder) {
        this.groupsPattern = builder.groupsPattern;
        this.replicationFactor = builder.replicationFactor;
        this.syncGroupOffsets = builder.syncGroupOffsets;
        this.topicsExcludePattern = builder.topicsExcludePattern;
        this.topicsPattern = builder.topicsPattern;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateKafkaHfReplicationRequest}.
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
        builder.groupsPattern = groupsPattern;
        builder.replicationFactor = replicationFactor;
        builder.syncGroupOffsets = syncGroupOffsets;
        builder.topicsExcludePattern = topicsExcludePattern;
        builder.topicsPattern = topicsPattern;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code groups_pattern} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> groupsPattern() {
        return groupsPattern.asOptional();
    }

    /**
     * The {@code replication_factor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicationFactor() {
        return replicationFactor.asOptional();
    }

    /**
     * The {@code sync_group_offsets} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> syncGroupOffsets() {
        return syncGroupOffsets.asOptional();
    }

    /**
     * The {@code topics_exclude_pattern} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> topicsExcludePattern() {
        return topicsExcludePattern.asOptional();
    }

    /**
     * The {@code topics_pattern} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> topicsPattern() {
        return topicsPattern.asOptional();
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
        UpdateKafkaHfReplicationRequest that = (UpdateKafkaHfReplicationRequest) o;
        return Objects.equals(groupsPattern, that.groupsPattern)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(syncGroupOffsets, that.syncGroupOffsets)
                && Objects.equals(topicsExcludePattern, that.topicsExcludePattern)
                && Objects.equals(topicsPattern, that.topicsPattern)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                groupsPattern,
                replicationFactor,
                syncGroupOffsets,
                topicsExcludePattern,
                topicsPattern,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateKafkaHfReplicationRequest{"
                + "groupsPattern="
                + groupsPattern
                + ", replicationFactor="
                + replicationFactor
                + ", syncGroupOffsets="
                + syncGroupOffsets
                + ", topicsExcludePattern="
                + topicsExcludePattern
                + ", topicsPattern="
                + topicsPattern
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateKafkaHfReplicationRequest}. */
    public static final class Builder {
        private JsonField<String> groupsPattern = JsonField.missing();
        private JsonField<Integer> replicationFactor = JsonField.missing();
        private JsonField<Boolean> syncGroupOffsets = JsonField.missing();
        private JsonField<String> topicsExcludePattern = JsonField.missing();
        private JsonField<String> topicsPattern = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code groups_pattern} property.
         *
         * @param groupsPattern the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupsPattern(String groupsPattern) {
            this.groupsPattern = JsonField.ofNullable(groupsPattern);
            return this;
        }

        /**
         * The {@code replication_factor} property.
         *
         * @param replicationFactor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicationFactor(Integer replicationFactor) {
            this.replicationFactor = JsonField.ofNullable(replicationFactor);
            return this;
        }

        /**
         * The {@code sync_group_offsets} property.
         *
         * @param syncGroupOffsets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncGroupOffsets(Boolean syncGroupOffsets) {
            this.syncGroupOffsets = JsonField.ofNullable(syncGroupOffsets);
            return this;
        }

        /**
         * The {@code topics_exclude_pattern} property.
         *
         * @param topicsExcludePattern the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder topicsExcludePattern(String topicsExcludePattern) {
            this.topicsExcludePattern = JsonField.ofNullable(topicsExcludePattern);
            return this;
        }

        /**
         * The {@code topics_pattern} property.
         *
         * @param topicsPattern the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder topicsPattern(String topicsPattern) {
            this.topicsPattern = JsonField.ofNullable(topicsPattern);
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
         * The {@code UpdateKafkaHfReplicationRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateKafkaHfReplicationRequest build() {
            return new UpdateKafkaHfReplicationRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateKafkaHfReplicationRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateKafkaHfReplicationRequest fromJson(String json) {
        return Utils.parse(json, UpdateKafkaHfReplicationRequest.class);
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
