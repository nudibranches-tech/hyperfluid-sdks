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
 * Recent calls of one server, newest first.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpServerCallsView {
    @JsonProperty("calls")
    private List<McpServerCall> calls;

    @JsonProperty("complete_through")
    private OffsetDateTime completeThrough;

    @JsonProperty("freshness")
    private McpUsageFreshness freshness;

    @JsonProperty("next_cursor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextCursor = JsonField.missing();

    @JsonProperty("since")
    private OffsetDateTime since;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerCallsView() {}

    private McpServerCallsView(Builder builder) {
        this.calls = Utils.copyList(builder.calls);
        this.completeThrough = builder.completeThrough;
        this.freshness = builder.freshness;
        this.nextCursor = builder.nextCursor;
        this.since = builder.since;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerCallsView}.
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
        builder.calls = Utils.mutableList(calls);
        builder.completeThrough = completeThrough;
        builder.freshness = freshness;
        builder.nextCursor = nextCursor;
        builder.since = since;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code calls} property.
     *
     * @return the value, never null
     */
    public List<McpServerCall> calls() {
        return Utils.required(calls, "calls");
    }

    /**
     * Calls made after may be missing.
     *
     * @return the value, never null
     */
    public OffsetDateTime completeThrough() {
        return Utils.required(completeThrough, "complete_through");
    }

    /**
     * The {@code freshness} property.
     *
     * @return the value, never null
     */
    public McpUsageFreshness freshness() {
        return Utils.required(freshness, "freshness");
    }

    /**
     * Give it as <code>cursor</code> for the next page. Absent on the last one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return nextCursor.asOptional();
    }

    /**
     * Calls made before are not listed.
     *
     * @return the value, never null
     */
    public OffsetDateTime since() {
        return Utils.required(since, "since");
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
        McpServerCallsView that = (McpServerCallsView) o;
        return Objects.equals(calls, that.calls)
                && Objects.equals(completeThrough, that.completeThrough)
                && Objects.equals(freshness, that.freshness)
                && Objects.equals(nextCursor, that.nextCursor)
                && Objects.equals(since, that.since)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                calls, completeThrough, freshness, nextCursor, since, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerCallsView{"
                + "calls="
                + calls
                + ", completeThrough="
                + completeThrough
                + ", freshness="
                + freshness
                + ", nextCursor="
                + nextCursor
                + ", since="
                + since
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerCallsView}. */
    public static final class Builder {
        private List<McpServerCall> calls;
        private OffsetDateTime completeThrough;
        private McpUsageFreshness freshness;
        private JsonField<String> nextCursor = JsonField.missing();
        private OffsetDateTime since;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code calls} property.
         *
         * @param calls the value
         * @return this builder
         */
        public Builder calls(List<McpServerCall> calls) {
            this.calls = Utils.mutableList(calls);
            return this;
        }

        /**
         * Adds an item to {@code calls}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCallsItem(McpServerCall item) {
            if (this.calls == null) {
                this.calls = new ArrayList<>();
            }
            this.calls.add(item);
            return this;
        }

        /**
         * Calls made after may be missing.
         *
         * @param completeThrough the value
         * @return this builder
         */
        public Builder completeThrough(OffsetDateTime completeThrough) {
            this.completeThrough = completeThrough;
            return this;
        }

        /**
         * The {@code freshness} property.
         *
         * @param freshness the value
         * @return this builder
         */
        public Builder freshness(McpUsageFreshness freshness) {
            this.freshness = freshness;
            return this;
        }

        /**
         * Give it as <code>cursor</code> for the next page. Absent on the last one.
         *
         * @param nextCursor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = JsonField.ofNullable(nextCursor);
            return this;
        }

        /**
         * Calls made before are not listed.
         *
         * @param since the value
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = since;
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
         * The {@code McpServerCallsView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerCallsView build() {
            Utils.checkRequired(calls, "calls");
            Utils.checkRequired(completeThrough, "complete_through");
            Utils.checkRequired(freshness, "freshness");
            Utils.checkRequired(since, "since");
            return new McpServerCallsView(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerCallsView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerCallsView fromJson(String json) {
        return Utils.parse(json, McpServerCallsView.class);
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
