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
 * One keyset-paged slice of an audit read. No total: counting needs a second full scan, so a reader
 * pages forward by <code>next_cursor</code> until <code>has_more</code> is false.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AuditLogPageListAuditLogItem {
    @JsonProperty("data")
    private List<AuditLogPageListAuditLogItemDataItem> data;

    @JsonProperty("has_more")
    private Boolean hasMore;

    @JsonProperty("next_cursor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextCursor = JsonField.missing();

    @JsonProperty("window_start")
    private OffsetDateTime windowStart;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AuditLogPageListAuditLogItem() {}

    private AuditLogPageListAuditLogItem(Builder builder) {
        this.data = Utils.copyList(builder.data);
        this.hasMore = builder.hasMore;
        this.nextCursor = builder.nextCursor;
        this.windowStart = builder.windowStart;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AuditLogPageListAuditLogItem}.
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
        builder.data = Utils.mutableList(data);
        builder.hasMore = hasMore;
        builder.nextCursor = nextCursor;
        builder.windowStart = windowStart;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<AuditLogPageListAuditLogItemDataItem> data() {
        return Utils.required(data, "data");
    }

    /**
     * The {@code has_more} property.
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return Utils.required(hasMore, "has_more");
    }

    /**
     * Pass back as <code>cursor</code> for the next page; <code>None</code> on the last page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return nextCursor.asOptional();
    }

    /**
     * Earliest instant the read covered: the caller's <code>from</code>, or the default window's
     * start. Rows older than this were not searched.
     *
     * @return the value, never null
     */
    public OffsetDateTime windowStart() {
        return Utils.required(windowStart, "window_start");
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
        AuditLogPageListAuditLogItem that = (AuditLogPageListAuditLogItem) o;
        return Objects.equals(data, that.data)
                && Objects.equals(hasMore, that.hasMore)
                && Objects.equals(nextCursor, that.nextCursor)
                && Objects.equals(windowStart, that.windowStart)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, hasMore, nextCursor, windowStart, additionalProperties);
    }

    @Override
    public String toString() {
        return "AuditLogPageListAuditLogItem{"
                + "data="
                + data
                + ", hasMore="
                + hasMore
                + ", nextCursor="
                + nextCursor
                + ", windowStart="
                + windowStart
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AuditLogPageListAuditLogItem}. */
    public static final class Builder {
        private List<AuditLogPageListAuditLogItemDataItem> data;
        private Boolean hasMore;
        private JsonField<String> nextCursor = JsonField.missing();
        private OffsetDateTime windowStart;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data} property.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(List<AuditLogPageListAuditLogItemDataItem> data) {
            this.data = Utils.mutableList(data);
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(AuditLogPageListAuditLogItemDataItem item) {
            if (this.data == null) {
                this.data = new ArrayList<>();
            }
            this.data.add(item);
            return this;
        }

        /**
         * The {@code has_more} property.
         *
         * @param hasMore the value
         * @return this builder
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * Pass back as <code>cursor</code> for the next page; <code>None</code> on the last page.
         *
         * @param nextCursor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = JsonField.ofNullable(nextCursor);
            return this;
        }

        /**
         * Earliest instant the read covered: the caller's <code>from</code>, or the default
         * window's start. Rows older than this were not searched.
         *
         * @param windowStart the value
         * @return this builder
         */
        public Builder windowStart(OffsetDateTime windowStart) {
            this.windowStart = windowStart;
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
         * The {@code AuditLogPageListAuditLogItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AuditLogPageListAuditLogItem build() {
            Utils.checkRequired(data, "data");
            Utils.checkRequired(hasMore, "has_more");
            Utils.checkRequired(windowStart, "window_start");
            return new AuditLogPageListAuditLogItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code AuditLogPageListAuditLogItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuditLogPageListAuditLogItem fromJson(String json) {
        return Utils.parse(json, AuditLogPageListAuditLogItem.class);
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
