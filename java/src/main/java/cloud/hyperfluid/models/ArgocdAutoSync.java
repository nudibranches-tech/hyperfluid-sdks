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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdAutoSync {
    @JsonProperty("paused")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdPauseInfo> paused = JsonField.missing();

    @JsonProperty("prune")
    private Boolean prune;

    @JsonProperty("self_heal")
    private Boolean selfHeal;

    @JsonProperty("state")
    private ArgocdAutoSyncState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdAutoSync() {}

    private ArgocdAutoSync(Builder builder) {
        this.paused = builder.paused;
        this.prune = builder.prune;
        this.selfHeal = builder.selfHeal;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdAutoSync}.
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
        builder.paused = paused;
        builder.prune = prune;
        builder.selfHeal = selfHeal;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code paused} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdPauseInfo> paused() {
        return paused.asOptional();
    }

    /**
     * The {@code prune} property.
     *
     * @return the value, never null
     */
    public Boolean prune() {
        return Utils.required(prune, "prune");
    }

    /**
     * The {@code self_heal} property.
     *
     * @return the value, never null
     */
    public Boolean selfHeal() {
        return Utils.required(selfHeal, "self_heal");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public ArgocdAutoSyncState state() {
        return Utils.required(state, "state");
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
        ArgocdAutoSync that = (ArgocdAutoSync) o;
        return Objects.equals(paused, that.paused)
                && Objects.equals(prune, that.prune)
                && Objects.equals(selfHeal, that.selfHeal)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(paused, prune, selfHeal, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdAutoSync{"
                + "paused="
                + paused
                + ", prune="
                + prune
                + ", selfHeal="
                + selfHeal
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdAutoSync}. */
    public static final class Builder {
        private JsonField<ArgocdPauseInfo> paused = JsonField.missing();
        private Boolean prune;
        private Boolean selfHeal;
        private ArgocdAutoSyncState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code paused} property.
         *
         * @param paused the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder paused(ArgocdPauseInfo paused) {
            this.paused = JsonField.ofNullable(paused);
            return this;
        }

        /**
         * The {@code prune} property.
         *
         * @param prune the value
         * @return this builder
         */
        public Builder prune(Boolean prune) {
            this.prune = prune;
            return this;
        }

        /**
         * The {@code self_heal} property.
         *
         * @param selfHeal the value
         * @return this builder
         */
        public Builder selfHeal(Boolean selfHeal) {
            this.selfHeal = selfHeal;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(ArgocdAutoSyncState state) {
            this.state = state;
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
         * The {@code ArgocdAutoSync}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdAutoSync build() {
            Utils.checkRequired(prune, "prune");
            Utils.checkRequired(selfHeal, "self_heal");
            Utils.checkRequired(state, "state");
            return new ArgocdAutoSync(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdAutoSync}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdAutoSync fromJson(String json) {
        return Utils.parse(json, ArgocdAutoSync.class);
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
