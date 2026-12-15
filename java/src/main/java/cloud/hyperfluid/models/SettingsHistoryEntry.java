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
import java.util.UUID;

/**
 * A line of the settings history: who, when, from → to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SettingsHistoryEntry {
    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> by = JsonField.missing();

    @JsonProperty("changes")
    private List<SettingsChange> changes;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("recovered")
    private Boolean recovered;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SettingsHistoryEntry() {}

    private SettingsHistoryEntry(Builder builder) {
        this.at = builder.at;
        this.by = builder.by;
        this.changes = Utils.copyList(builder.changes);
        this.id = builder.id;
        this.recovered = builder.recovered;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SettingsHistoryEntry}.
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
        builder.at = at;
        builder.by = by;
        builder.changes = Utils.mutableList(changes);
        builder.id = id;
        builder.recovered = recovered;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * Absent on a recovered line that did not name the person.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> by() {
        return by.asOptional();
    }

    /**
     * The {@code changes} property.
     *
     * @return the value, never null
     */
    public List<SettingsChange> changes() {
        return Utils.required(changes, "changes");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code recovered} property.
     *
     * @return the value, never null
     */
    public Boolean recovered() {
        return Utils.required(recovered, "recovered");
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
        SettingsHistoryEntry that = (SettingsHistoryEntry) o;
        return Objects.equals(at, that.at)
                && Objects.equals(by, that.by)
                && Objects.equals(changes, that.changes)
                && Objects.equals(id, that.id)
                && Objects.equals(recovered, that.recovered)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, by, changes, id, recovered, additionalProperties);
    }

    @Override
    public String toString() {
        return "SettingsHistoryEntry{"
                + "at="
                + at
                + ", by="
                + by
                + ", changes="
                + changes
                + ", id="
                + id
                + ", recovered="
                + recovered
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SettingsHistoryEntry}. */
    public static final class Builder {
        private OffsetDateTime at;
        private JsonField<UUID> by = JsonField.missing();
        private List<SettingsChange> changes;
        private UUID id;
        private Boolean recovered;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * Absent on a recovered line that did not name the person.
         *
         * @param by the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = JsonField.ofNullable(by);
            return this;
        }

        /**
         * The {@code changes} property.
         *
         * @param changes the value
         * @return this builder
         */
        public Builder changes(List<SettingsChange> changes) {
            this.changes = Utils.mutableList(changes);
            return this;
        }

        /**
         * Adds an item to {@code changes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChangesItem(SettingsChange item) {
            if (this.changes == null) {
                this.changes = new ArrayList<>();
            }
            this.changes.add(item);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code recovered} property.
         *
         * @param recovered the value
         * @return this builder
         */
        public Builder recovered(Boolean recovered) {
            this.recovered = recovered;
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
         * The {@code SettingsHistoryEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SettingsHistoryEntry build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(changes, "changes");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(recovered, "recovered");
            return new SettingsHistoryEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code SettingsHistoryEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SettingsHistoryEntry fromJson(String json) {
        return Utils.parse(json, SettingsHistoryEntry.class);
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
