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
 * The draft chore Change "Preview upgrade" opened, and the run of its one Task.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignUpgrade {
    @JsonProperty("change")
    private ChangeRef change;

    @JsonProperty("from")
    private String from;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("to")
    private String to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignUpgrade() {}

    private DesignUpgrade(Builder builder) {
        this.change = builder.change;
        this.from = builder.from;
        this.runId = builder.runId;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignUpgrade}.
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
        builder.change = change;
        builder.from = from;
        builder.runId = runId;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code change} property.
     *
     * @return the value, never null
     */
    public ChangeRef change() {
        return Utils.required(change, "change");
    }

    /**
     * The {@code from} property.
     *
     * @return the value, never null
     */
    public String from() {
        return Utils.required(from, "from");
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
     * The {@code to} property.
     *
     * @return the value, never null
     */
    public String to() {
        return Utils.required(to, "to");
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
        DesignUpgrade that = (DesignUpgrade) o;
        return Objects.equals(change, that.change)
                && Objects.equals(from, that.from)
                && Objects.equals(runId, that.runId)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(change, from, runId, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignUpgrade{"
                + "change="
                + change
                + ", from="
                + from
                + ", runId="
                + runId
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignUpgrade}. */
    public static final class Builder {
        private ChangeRef change;
        private String from;
        private UUID runId;
        private String to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code change} property.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(ChangeRef change) {
            this.change = change;
            return this;
        }

        /**
         * The {@code from} property.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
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
         * The {@code to} property.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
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
         * The {@code DesignUpgrade}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignUpgrade build() {
            Utils.checkRequired(change, "change");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(to, "to");
            return new DesignUpgrade(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignUpgrade}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignUpgrade fromJson(String json) {
        return Utils.parse(json, DesignUpgrade.class);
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
