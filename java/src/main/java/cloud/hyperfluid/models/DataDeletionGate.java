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
import java.util.UUID;

/**
 * Who may delete the data of a decommissioned place, and what still stands in the way.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDeletionGate {
    @JsonProperty("blockers")
    private List<String> blockers;

    @JsonProperty("deleter_team")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> deleterTeam = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDeletionGate() {}

    private DataDeletionGate(Builder builder) {
        this.blockers = Utils.copyList(builder.blockers);
        this.deleterTeam = builder.deleterTeam;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDeletionGate}.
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
        builder.blockers = Utils.mutableList(blockers);
        builder.deleterTeam = deleterTeam;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>data_deleted</code>, <code>backup_not_completed: &lt;cluster&gt;</code>.
     *
     * @return the value, never null
     */
    public List<String> blockers() {
        return Utils.required(blockers, "blockers");
    }

    /**
     * The team that deletes: the owner team, alone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> deleterTeam() {
        return deleterTeam.asOptional();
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
        DataDeletionGate that = (DataDeletionGate) o;
        return Objects.equals(blockers, that.blockers)
                && Objects.equals(deleterTeam, that.deleterTeam)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(blockers, deleterTeam, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDeletionGate{"
                + "blockers="
                + blockers
                + ", deleterTeam="
                + deleterTeam
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDeletionGate}. */
    public static final class Builder {
        private List<String> blockers;
        private JsonField<UUID> deleterTeam = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>data_deleted</code>, <code>backup_not_completed: &lt;cluster&gt;</code>.
         *
         * @param blockers the value
         * @return this builder
         */
        public Builder blockers(List<String> blockers) {
            this.blockers = Utils.mutableList(blockers);
            return this;
        }

        /**
         * Adds an item to {@code blockers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBlockersItem(String item) {
            if (this.blockers == null) {
                this.blockers = new ArrayList<>();
            }
            this.blockers.add(item);
            return this;
        }

        /**
         * The team that deletes: the owner team, alone.
         *
         * @param deleterTeam the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deleterTeam(UUID deleterTeam) {
            this.deleterTeam = JsonField.ofNullable(deleterTeam);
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
         * The {@code DataDeletionGate}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDeletionGate build() {
            Utils.checkRequired(blockers, "blockers");
            return new DataDeletionGate(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDeletionGate}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDeletionGate fromJson(String json) {
        return Utils.parse(json, DataDeletionGate.class);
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
