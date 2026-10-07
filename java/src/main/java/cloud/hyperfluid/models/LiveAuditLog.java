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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The live tail: raw, per-decision rows not yet compacted into the durable log.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LiveAuditLog {
    @JsonProperty("complete_as_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> completeAsOf = JsonField.missing();

    @JsonProperty("data")
    private List<ListAuditLogItem> data;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LiveAuditLog() {}

    private LiveAuditLog(Builder builder) {
        this.completeAsOf = builder.completeAsOf;
        this.data = Utils.copyList(builder.data);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LiveAuditLog}.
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
        builder.completeAsOf = completeAsOf;
        builder.data = Utils.mutableList(data);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The durable log's watermark; rows start one rollup overlap before it, so the newest few
     * minutes of the durable log also appear here. <code>None</code> when no rollup has run yet, in
     * which case the tail is bounded to the last hour instead.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> completeAsOf() {
        return completeAsOf.asOptional();
    }

    /**
     * Newest first, capped by the request <code>limit</code>.
     *
     * @return the value, never null
     */
    public List<ListAuditLogItem> data() {
        return Utils.required(data, "data");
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
        LiveAuditLog that = (LiveAuditLog) o;
        return Objects.equals(completeAsOf, that.completeAsOf)
                && Objects.equals(data, that.data)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(completeAsOf, data, additionalProperties);
    }

    @Override
    public String toString() {
        return "LiveAuditLog{"
                + "completeAsOf="
                + completeAsOf
                + ", data="
                + data
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LiveAuditLog}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> completeAsOf = JsonField.missing();
        private List<ListAuditLogItem> data;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The durable log's watermark; rows start one rollup overlap before it, so the newest few
         * minutes of the durable log also appear here. <code>None</code> when no rollup has run
         * yet, in which case the tail is bounded to the last hour instead.
         *
         * @param completeAsOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completeAsOf(OffsetDateTime completeAsOf) {
            this.completeAsOf = JsonField.ofNullable(completeAsOf);
            return this;
        }

        /**
         * Newest first, capped by the request <code>limit</code>.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(List<ListAuditLogItem> data) {
            this.data = Utils.mutableList(data);
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(ListAuditLogItem item) {
            if (this.data == null) {
                this.data = new ArrayList<>();
            }
            this.data.add(item);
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
         * The {@code LiveAuditLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LiveAuditLog build() {
            Utils.checkRequired(data, "data");
            return new LiveAuditLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code LiveAuditLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LiveAuditLog fromJson(String json) {
        return Utils.parse(json, LiveAuditLog.class);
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
