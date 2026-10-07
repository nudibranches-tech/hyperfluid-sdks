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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * What the runner needs back to do its job: which run it owns, and the snapshot each table was last
 * left optimized at (the <code>skip_unchanged</code> comparison basis).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegisterOptimizeRunResponse {
    @JsonProperty("previous_snapshots")
    private Map<String, String> previousSnapshots;

    @JsonProperty("run_id")
    private UUID runId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegisterOptimizeRunResponse() {}

    private RegisterOptimizeRunResponse(Builder builder) {
        this.previousSnapshots = Utils.copyMap(builder.previousSnapshots);
        this.runId = builder.runId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegisterOptimizeRunResponse}.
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
        builder.previousSnapshots = Utils.mutableMap(previousSnapshots);
        builder.runId = runId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Fully qualified table name (<code>catalog.schema.table</code>, exactly as the run reports it
     * in <code>table_results</code>) → the snapshot id the most recent run that finished that table
     * left it at. Empty when <code>skip_unchanged</code> is off, or when no run has finished a
     * table yet.
     *
     * @return the value, never null
     */
    public Map<String, String> previousSnapshots() {
        return Utils.required(previousSnapshots, "previous_snapshots");
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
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
        RegisterOptimizeRunResponse that = (RegisterOptimizeRunResponse) o;
        return Objects.equals(previousSnapshots, that.previousSnapshots)
                && Objects.equals(runId, that.runId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(previousSnapshots, runId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RegisterOptimizeRunResponse{"
                + "previousSnapshots="
                + previousSnapshots
                + ", runId="
                + runId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegisterOptimizeRunResponse}. */
    public static final class Builder {
        private Map<String, String> previousSnapshots;
        private UUID runId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Fully qualified table name (<code>catalog.schema.table</code>, exactly as the run reports
         * it in <code>table_results</code>) → the snapshot id the most recent run that finished
         * that table left it at. Empty when <code>skip_unchanged</code> is off, or when no run has
         * finished a table yet.
         *
         * @param previousSnapshots the value
         * @return this builder
         */
        public Builder previousSnapshots(Map<String, String> previousSnapshots) {
            this.previousSnapshots = Utils.mutableMap(previousSnapshots);
            return this;
        }

        /**
         * Puts an entry in {@code previous_snapshots}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putPreviousSnapshotsItem(String key, String item) {
            if (this.previousSnapshots == null) {
                this.previousSnapshots = new LinkedHashMap<>();
            }
            this.previousSnapshots.put(key, item);
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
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
         * The {@code RegisterOptimizeRunResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegisterOptimizeRunResponse build() {
            Utils.checkRequired(previousSnapshots, "previous_snapshots");
            Utils.checkRequired(runId, "run_id");
            return new RegisterOptimizeRunResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegisterOptimizeRunResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegisterOptimizeRunResponse fromJson(String json) {
        return Utils.parse(json, RegisterOptimizeRunResponse.class);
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
