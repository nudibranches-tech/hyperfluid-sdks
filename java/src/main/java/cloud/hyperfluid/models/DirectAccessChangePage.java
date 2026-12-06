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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One page of the direct changes, newest first.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DirectAccessChangePage {
    @JsonProperty("changes")
    private List<DirectAccessChangeResponse> changes;

    @JsonProperty("next_cursor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextCursor = JsonField.missing();

    @JsonProperty("unacknowledged")
    private Integer unacknowledged;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DirectAccessChangePage() {}

    private DirectAccessChangePage(Builder builder) {
        this.changes = Utils.copyList(builder.changes);
        this.nextCursor = builder.nextCursor;
        this.unacknowledged = builder.unacknowledged;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DirectAccessChangePage}.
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
        builder.changes = Utils.mutableList(changes);
        builder.nextCursor = nextCursor;
        builder.unacknowledged = unacknowledged;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code changes} property.
     *
     * @return the value, never null
     */
    public List<DirectAccessChangeResponse> changes() {
        return Utils.required(changes, "changes");
    }

    /**
     * The {@code next_cursor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return nextCursor.asOptional();
    }

    /**
     * Changes nobody acknowledged yet, over every page.
     *
     * @return the value, never null
     */
    public Integer unacknowledged() {
        return Utils.required(unacknowledged, "unacknowledged");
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
        DirectAccessChangePage that = (DirectAccessChangePage) o;
        return Objects.equals(changes, that.changes)
                && Objects.equals(nextCursor, that.nextCursor)
                && Objects.equals(unacknowledged, that.unacknowledged)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changes, nextCursor, unacknowledged, additionalProperties);
    }

    @Override
    public String toString() {
        return "DirectAccessChangePage{"
                + "changes="
                + changes
                + ", nextCursor="
                + nextCursor
                + ", unacknowledged="
                + unacknowledged
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DirectAccessChangePage}. */
    public static final class Builder {
        private List<DirectAccessChangeResponse> changes;
        private JsonField<String> nextCursor = JsonField.missing();
        private Integer unacknowledged;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code changes} property.
         *
         * @param changes the value
         * @return this builder
         */
        public Builder changes(List<DirectAccessChangeResponse> changes) {
            this.changes = Utils.mutableList(changes);
            return this;
        }

        /**
         * Adds an item to {@code changes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChangesItem(DirectAccessChangeResponse item) {
            if (this.changes == null) {
                this.changes = new ArrayList<>();
            }
            this.changes.add(item);
            return this;
        }

        /**
         * The {@code next_cursor} property.
         *
         * @param nextCursor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = JsonField.ofNullable(nextCursor);
            return this;
        }

        /**
         * Changes nobody acknowledged yet, over every page.
         *
         * @param unacknowledged the value
         * @return this builder
         */
        public Builder unacknowledged(Integer unacknowledged) {
            this.unacknowledged = unacknowledged;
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
         * The {@code DirectAccessChangePage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DirectAccessChangePage build() {
            Utils.checkRequired(changes, "changes");
            Utils.checkRequired(unacknowledged, "unacknowledged");
            return new DirectAccessChangePage(this);
        }
    }

    /**
     * Parse {@code json} as {@code DirectAccessChangePage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DirectAccessChangePage fromJson(String json) {
        return Utils.parse(json, DirectAccessChangePage.class);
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
